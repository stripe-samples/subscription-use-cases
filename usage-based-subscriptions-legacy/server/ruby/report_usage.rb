# frozen_string_literal: true

require 'stripe'
require 'dotenv/load'

client = Stripe::StripeClient.new(ENV.fetch('STRIPE_SECRET_KEY'), stripe_version: '2026-11-18.endive')

# Report the units consumed during one measured interval. Reuse the same
# identifier if you retry this event so the customer isn't billed twice.
event_id = ENV.fetch('USAGE_EVENT_ID')
client.v1.billing.meter_events.create({
  event_name: ENV.fetch('METER_EVENT_NAME'),
  identifier: event_id,
  payload: {
    stripe_customer_id: ENV.fetch('STRIPE_CUSTOMER_ID'),
    value: '100',
  },
}, {idempotency_key: event_id})
