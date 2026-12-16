//go:build ignore

// Run this standalone reporter with go run report_usage.go.
package main

import (
	"context"
	"log"
	"os"

	"github.com/joho/godotenv"
	"github.com/stripe/stripe-go/v87"
)

func requiredEnv(name string) string {
	value := os.Getenv(name)
	if value == "" {
		log.Fatalf("Set %s before reporting usage", name)
	}
	return value
}

func main() {
	_ = godotenv.Load()
	client := stripe.NewClient(requiredEnv("STRIPE_SECRET_KEY"))
	// Use this interval's measured usage and reuse its identifier when retrying.
	identifier := requiredEnv("USAGE_EVENT_ID")
	params := &stripe.BillingMeterEventCreateParams{
		EventName:  stripe.String(requiredEnv("METER_EVENT_NAME")),
		Identifier: stripe.String(identifier),
		Payload: map[string]string{
			"stripe_customer_id": requiredEnv("STRIPE_CUSTOMER_ID"),
			"value":              "100",
		},
	}
	params.SetIdempotencyKey(identifier)
	_, err := client.V1BillingMeterEvents.Create(context.Background(), params)
	if err != nil {
		log.Fatal(err)
	}
}
