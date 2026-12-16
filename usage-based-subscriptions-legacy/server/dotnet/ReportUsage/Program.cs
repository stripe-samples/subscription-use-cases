using System;
using System.Collections.Generic;
using Stripe;
using Stripe.Billing;

static string RequiredEnv(string key) =>
    !string.IsNullOrEmpty(Environment.GetEnvironmentVariable(key))
        ? Environment.GetEnvironmentVariable(key)
        : throw new ArgumentException($"Set {key} before reporting usage");

var client = new StripeClient(RequiredEnv("STRIPE_SECRET_KEY"));
// Use this interval's measured usage and reuse its identifier when retrying.
string identifier = RequiredEnv("USAGE_EVENT_ID");
client.V1.Billing.MeterEvents.Create(new MeterEventCreateOptions
{
    EventName = RequiredEnv("METER_EVENT_NAME"),
    Identifier = identifier,
    Payload = new Dictionary<string, string>
    {
        { "stripe_customer_id", RequiredEnv("STRIPE_CUSTOMER_ID") },
        { "value", "100" },
    },
}, new RequestOptions { IdempotencyKey = identifier });
