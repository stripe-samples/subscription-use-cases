# Subscriptions with metered usage

A [Go](https://golang.org) implementation

## Requirements

- Go 1.24 or later
- [Configured .env file](../../../README.md#env-config)


## How to run

1. Run the application

```
go run server.go
```

2. Go to `localhost:4242` to see the demo

To report a measured interval, export the [meter and customer settings](../../README.md), then run:

```sh
go run report_usage.go
```
