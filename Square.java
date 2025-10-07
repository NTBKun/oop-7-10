public class Square extends Shape {
    private double side;

    public Square(Point centerPoint, double side) {
        super("Hình vuông", centerPoint);
        this.side= side;
    }

    @Override
    public String toString() {
        return name + "(a=" + side + ") có tâm tại " + centerPoint;
    }

}
