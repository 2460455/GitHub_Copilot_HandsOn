
using Microsoft.AspNetCore.Builder;
using Microsoft.Extensions.Hosting;
var builder = WebApplication.CreateBuilder(args);
var app = builder.Build();

app.MapGet("/api/temperature/convert", (double value, string from, string to) => {
    string f = from.ToUpperInvariant();
    string t = to.ToUpperInvariant();
    double celsius = f switch {
        "C" => value,
        "F" => (value - 32) * 5.0/9.0,
        "K" => value - 273.15,
        _ => throw new ArgumentException($"Unsupported from: {from}")
    };
    double result = t switch {
        "C" => celsius,
        "F" => celsius * 9.0/5.0 + 32,
        "K" => celsius + 273.15,
        _ => throw new ArgumentException($"Unsupported to: {to}")
    };
    return Results.Json(new { input = value, from = f, to = t, output = result });
});

app.Run();
