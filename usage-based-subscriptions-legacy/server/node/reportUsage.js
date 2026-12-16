// Report one measured interval for a customer subscribed to a meter-backed price.
require('dotenv').config({ path: './.env' });
const stripe = require('stripe')(process.env.STRIPE_SECRET_KEY, {
  apiVersion: '2026-11-18.endive',
});

async function reportUsage() {
  const { STRIPE_CUSTOMER_ID, METER_EVENT_NAME, USAGE_EVENT_ID } = process.env;
  if (!STRIPE_CUSTOMER_ID || !METER_EVENT_NAME || !USAGE_EVENT_ID) {
    throw new Error('Set STRIPE_CUSTOMER_ID, METER_EVENT_NAME and USAGE_EVENT_ID.');
  }

  // Use the same stored event ID and value when retrying this interval.
  await stripe.billing.meterEvents.create({
    event_name: METER_EVENT_NAME,
    identifier: USAGE_EVENT_ID,
    payload: { stripe_customer_id: STRIPE_CUSTOMER_ID, value: '100' },
  }, { idempotencyKey: USAGE_EVENT_ID });
}

reportUsage().catch((error) => {
  console.error(error.message);
  process.exitCode = 1;
});
