public class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(Point centerPoint, double width, double height) {
        super("Hình chữ nhất", centerPoint);
        this.width = width;
        this.height = height;
    }


    @Override
    public String toString() {
        return name + "(w=" + width + ", h=" + height + ") có tâm tại " + centerPoint;
    }
}
