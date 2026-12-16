# Subscriptions with metered usage

Create a subscription for an online service with metered usage options, and work with Stripe Elements to host a payment form on your servers.
This sample shows how to create a customer, set up a card for recurring use, and subscribe them to a subscription plan with
[Stripe Billing](https://stripe.com/billing).


**Demo**

See a hosted version of the [sample](https://l2sny.sse.codesandbox.io/) in test mode or [fork on codesandbox.io](https://codesandbox.io/s/stripe-sample-usage-based-subscriptions-l2sny)

The hosted demo is running in test mode -- use `4242424242424242` as a test card number with any CVC + future expiration date.

Use the `4000002500003155` test card number to trigger a 3D Secure challenge flow.

Read more about test cards on Stripe at https://stripe.com/docs/testing.

<img src="subscription-with-metered-usage.png" alt="Preview of recipe" style="max-width:25%;">

### Features:

- 💳Securely collect card details
- 🔒Save the payment method details to a customer
- 🚫Handle payment failures
- 💰Subscribe the customer to a subscription plan
- ➕Upgrade and downgrade on plans

## How to run locally

This sample includes [5 server implementations](server/) in our most popular languages. Follow the steps below to run one of the servers locally.

**1. Clone and configure the sample**

The Stripe CLI is the fastest way to clone and configure a sample to run locally.

**Using the Stripe CLI**

If you haven't already installed the CLI, follow the [installation steps](https://github.com/stripe/stripe-cli#installation) in the project README. The CLI is useful for cloning samples and locally testing webhooks and Stripe integrations.

In your terminal shell, run the Stripe CLI command to clone the sample:

```
stripe samples create subscription-use-cases
```

The CLI will walk you through picking your integration type, server and client languages, and configuring your `.env` config file with your Stripe API keys.

**Installing and cloning manually**

```
git clone git@github.com:stripe-samples/subscription-use-cases.git
```

Change into this directory to start configuring the sample:

```
cd subscription-use-cases/usage-based-subscriptions-legacy
```

Copy the `.env.example` file into a file named `.env` in the folder of the server you want to use. For example:

```
cp ../.env.example server/node/.env
```

You will need a Stripe account in order to run the demo. Once you set up your account, go to the Stripe [developer dashboard](https://stripe.com/docs/development/quickstart#api-keys) to find your API keys.

```
STRIPE_PUBLISHABLE_KEY=<replace-with-your-publishable-key>
STRIPE_SECRET_KEY=<replace-with-your-secret-key>
```

`STATIC_DIR` tells the server where the client files are located and should be set to `../../client` for the servers in this example.

**2. Create a meter and prices on Stripe**

This older sample keeps its original signup flow but reports usage through [Billing meter events](https://docs.stripe.com/billing/subscriptions/usage-based/recording-usage). The legacy usage-records API was removed in Basil.

In your Stripe sandbox, [create a billing meter](https://docs.stripe.com/billing/subscriptions/usage-based/meters/configure) with **sum** aggregation and the default payload fields (`stripe_customer_id` and `value`). Create two monthly metered prices that use that meter. Set `BASIC` and `PREMIUM` in the server's `.env` to those price IDs. Existing legacy prices must be [migrated to meters](https://docs.stripe.com/billing/subscriptions/usage-based-legacy/migration-guide); changing an API version does not migrate them.

After subscribing a test customer, configure the standalone usage reporter with these values:

```dotenv
STRIPE_CUSTOMER_ID=cus_...
METER_EVENT_NAME=your_meter_event_name
USAGE_EVENT_ID=your_unique_measurement_id
```

Run the reporter for your server language (for example, `python report_usage.py` from `server/python`). The example reports 100 units. For a sum meter, report the usage **during** each interval, rather than a cumulative counter. Reuse the interval’s identifier on retry. Stripe [enforces identifier uniqueness](https://docs.stripe.com/api/billing/meter-event/create) for at least 24 hours; persist completed measurements to prevent sending them again after that window. Stripe aggregates meter events asynchronously.

**3. Follow the server instructions on how to run:**

Pick the server language you want and follow the instructions in the server folder README on how to run.

```
cd server/node # there's a README in this folder with instructions
npm install
npm start
```

**4. [Optional] Run a webhook locally:**

You can use the Stripe CLI to forward webhook events to your server running locally.

If you haven't already, [install the CLI](https://stripe.com/docs/stripe-cli) and [link your Stripe account](https://stripe.com/docs/stripe-cli#link-account).

```
stripe listen --forward-to localhost:4242/webhook
```

The CLI will print a webhook secret key to the console. Set `STRIPE_WEBHOOK_SECRET` to this value in your .env file.

You should see events logged in the console where the CLI is running.

When you are ready to create a live webhook endpoint, follow our guide in the docs on [configuring a webhook endpoint in the dashboard](https://stripe.com/docs/webhooks/setup#configure-webhook-settings).

## FAQ

Q: Why did you pick these frameworks?

A: We chose the most minimal framework to convey the key Stripe calls and concepts you need to understand. These demos are meant as an educational tool that helps you roadmap how to integrate Stripe within your own system independent of the framework.

## Get support
If you found a bug or want to suggest a new [feature/use case/sample], please [file an issue](../../../issues).

If you have questions, comments, or need help with code, we're here to help:
- on [Discord](https://stripe.com/go/developer-chat)
- on Twitter at [@StripeDev](https://twitter.com/StripeDev)
- on Stack Overflow at the [stripe-payments](https://stackoverflow.com/tags/stripe-payments/info) tag
- by [email](mailto:support+github@stripe.com)


## Author(s)

- [@ctrudeau-stripe](https://twitter.com/trudeaucj)
- [@suz-stripe](https://twitter.com/noopkat)
