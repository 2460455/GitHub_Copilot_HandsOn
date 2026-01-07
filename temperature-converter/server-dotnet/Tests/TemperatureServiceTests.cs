
using NUnit.Framework;

namespace TemperatureConverter.Tests;

public class TemperatureTests {
    [Test]
    public void CtoF() {
        double celsius = 0;
        double fahrenheit = celsius * 9.0/5.0 + 32;
        Assert.That(fahrenheit, Is.EqualTo(32).Within(1e-9));
    }
}
