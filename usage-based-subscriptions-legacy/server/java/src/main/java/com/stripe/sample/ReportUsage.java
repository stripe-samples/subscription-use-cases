package com.stripe.sample;

import com.stripe.StripeClient;
import com.stripe.exception.StripeException;
import com.stripe.net.RequestOptions;
import com.stripe.param.billing.MeterEventCreateParams;
import io.github.cdimascio.dotenv.Dotenv;

public class ReportUsage {
  private static String requiredEnv(Dotenv env, String key) {
    String value = env.get(key);
    if (value == null || value.isEmpty()) {
      throw new IllegalArgumentException("Set " + key + " before reporting usage");
    }
    return value;
  }

  public static void main(String[] args) throws StripeException {
    Dotenv env = Dotenv.configure().ignoreIfMissing().load();
    StripeClient client = new StripeClient(requiredEnv(env, "STRIPE_SECRET_KEY"));
    // Use this interval's measured usage and reuse its identifier when retrying.
    String identifier = requiredEnv(env, "USAGE_EVENT_ID");
    MeterEventCreateParams params = MeterEventCreateParams.builder()
      .setEventName(requiredEnv(env, "METER_EVENT_NAME"))
      .setIdentifier(identifier)
      .putPayload("stripe_customer_id", requiredEnv(env, "STRIPE_CUSTOMER_ID"))
      .putPayload("value", "100")
      .build();
    RequestOptions options = RequestOptions.builder().setIdempotencyKey(identifier).build();
    client.v1().billing().meterEvents().create(params, options);
  }
}
