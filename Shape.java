public class Shape {
    protected Point centerPoint;
    protected String name;
    protected static int count = 0;

    public Shape(String name, Point centerPoint) {
        this.name = name;
        this.centerPoint = centerPoint;
        count++;
    }

    public static int getCount() {
        return count;
    }

    public Point getCenterPoint() {
        return centerPoint;
    }

    public String toString() {
        return  name + "có tâm tại " + centerPoint;
    }
}
