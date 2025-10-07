public class Circle extends Shape {
    private double radius;

    public Circle(Point centerPoint, double radius) {
        super("Hình tròn", centerPoint);
        this.radius = radius;
    }

    @Override
    public String toString() {
        return name + "(r=" + radius + ") có tâm tại " + centerPoint;
    }
}
