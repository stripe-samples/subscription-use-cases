#!/usr/bin/env python3
"""Report 100 units recorded for one customer and measurement interval."""

import os
import stripe
from dotenv import load_dotenv, find_dotenv


def report_usage():
    load_dotenv(find_dotenv())
    client = stripe.StripeClient(
        os.environ['STRIPE_SECRET_KEY'], stripe_version='2026-11-18.endive'
    )
    # Reuse the identifier for retries of the same measurement.
    event_id = os.environ['USAGE_EVENT_ID']
    client.v1.billing.meter_events.create({
        'event_name': os.environ['METER_EVENT_NAME'],
        'identifier': event_id,
        'payload': {
            'stripe_customer_id': os.environ['STRIPE_CUSTOMER_ID'],
            'value': '100',
        },
    }, options={'idempotency_key': event_id})


if __name__ == '__main__':
    report_usage()
