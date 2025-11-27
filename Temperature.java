class TempData {
    private double celsius;
    private double fahrenheit;
    private double kelvin;

    public TempData(double celsius) {
        this.celsius = celsius;
        this.fahrenheit = (celsius * 9/5) + 32;
        this.kelvin = celsius + 273.15;
    }

    public double getCelsius() {
        return celsius;
    }

    public double getFahrenheit() {
        return fahrenheit;
    }

    public double getKelvin() {
        return kelvin;
    }
}

public class Temperature {
    public static void main(String[] args) {
        TempData t = new TempData(25);

        System.out.println("Celsius: " + t.getCelsius());
        System.out.println("Fahrenheit: " + t.getFahrenheit());
        System.out.println("Kelvin: " + t.getKelvin());
    }
}
