# Subscriptions with useage based pricing

## Requirements
- [.NET 10 SDK](https://dotnet.microsoft.com/download)
- [Configured .env file](../../../README.md#env-config)


## How to run

1. Run the application
```
dotnet run
```

2. Go to `http://localhost:4242` in your browser to see the demo

To report a measured interval, export the [meter and customer settings](../../README.md), then run:

```sh
dotnet run --project ReportUsage/ReportUsage.csproj
```
