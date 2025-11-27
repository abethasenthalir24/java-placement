public class Circle {
    private double radius;
    private double diameter;
    private double circumference;
    private double area;

    public Circle(double radius) {
        this.radius = radius;
        this.diameter = 2 * radius;
        this.circumference = 2 * Math.PI * radius;
        this.area = Math.PI * radius * radius;
    }

    public double getRadius() {
        return radius;
    }

    public double getDiameter() {
        return diameter;
    }

    public double getCircumference() {
        return circumference;
    }

    public double getArea() {
        return area;
    }

    public static void main(String[] args) {
        Circle c = new Circle(5);

        System.out.println("Radius: " + c.getRadius());
        System.out.println("Diameter: " + c.getDiameter());
        System.out.println("Circumference: " + c.getCircumference());
        System.out.println("Area: " + c.getArea());
    }
}

