<?php
// Report 100 units recorded for one customer and measurement interval.
require __DIR__ . '/vendor/autoload.php';

$dotenv = Dotenv\Dotenv::createUnsafeImmutable(__DIR__);
$dotenv->safeLoad();
$dotenv->required(['STRIPE_SECRET_KEY', 'METER_EVENT_NAME', 'STRIPE_CUSTOMER_ID', 'USAGE_EVENT_ID'])->notEmpty();

$stripe = new \Stripe\StripeClient([
    'api_key' => getenv('STRIPE_SECRET_KEY'),
    'stripe_version' => '2026-11-18.endive',
]);

$eventId = getenv('USAGE_EVENT_ID');
$stripe->billing->meterEvents->create([
    'event_name' => getenv('METER_EVENT_NAME'),
    // Reuse the identifier for retries of the same measurement.
    'identifier' => $eventId,
    'payload' => [
        'stripe_customer_id' => getenv('STRIPE_CUSTOMER_ID'),
        'value' => '100',
    ],
], ['idempotency_key' => $eventId]);
