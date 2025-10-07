public class MainProgram {
    public static void main(String[] args) {
        Shape r1 = new Rectangle(new Point(1, 2), 4, 5);
        Shape s1 = new Square(new Point(0, 0), 3);
        Shape c1 = new Circle(new Point(-2, 3), 2.5);

        System.out.println("Số lượng hình đã khởi tạo: " + Shape.getCount());
        System.out.println();

        System.out.println("Danh sách chi tiết các hình:");
        System.out.println(r1);
        System.out.println(s1);
        System.out.println(c1);
        System.out.println();

        System.out.println("Danh sách tâm điểm:");
        System.out.println(r1.getCenterPoint());
        System.out.println(s1.getCenterPoint());
        System.out.println(c1.getCenterPoint());
    }
}