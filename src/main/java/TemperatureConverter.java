public class TemperatureConverter {

    /**
     * Converts temperature from Fahrenheit to Celsius
     * Formula: Celsius = (Fahrenheit - 32) * 5 / 9
     *
     * @param fahrenheit temperature in Fahrenheit
     * @return temperature in Celsius
     */
    public double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    /**
     * Converts temperature from Celsius to Fahrenheit
     * Formula: Fahrenheit = (Celsius * 9 / 5) + 32
     *
     * @param celsius temperature in Celsius
     * @return temperature in Fahrenheit
     */
    public double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    /**
     * Converts temperature from Kelvin to Celsius
     * Formula: Celsius = Kelvin - 273.15
     *
     * @param kelvin temperature in Kelvin
     * @return temperature in Celsius
     */
    public double kelvinToCelsius(double kelvin) {
        return kelvin - 273.15;
    }

    /**
     * Checks if the given Celsius temperature is extreme
     * Extreme temperatures are below -40°C or above 50°C
     *
     * @param celsius temperature in Celsius
     * @return true if temperature is extreme, false otherwise
     */
    public boolean isExtremeTemperature(double celsius) {
        return celsius < -40 || celsius > 50;
    }
}
