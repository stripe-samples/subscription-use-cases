# Subscriptions with metered usage

## Requirements

- Maven
- Java
- [Configured .env file](../../../README.md#env-config)


1. Build the package

```
mvn package
```

2. Run the application

```
java -cp target/sample-jar-with-dependencies.jar com.stripe.sample.Server
```

3. Go to `localhost:4242` in your browser to see the demo

To report a measured interval, export the [meter and customer settings](../../README.md), then run:

```sh
java -cp target/sample-jar-with-dependencies.jar com.stripe.sample.ReportUsage
```
