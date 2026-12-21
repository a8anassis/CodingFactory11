package gr.aueb.cf.ch11;

public class PointMain {

    public static void main(String[] args) {
        Point p1 = new Point(5, 7);
        Point p2 = new Point(10, 15);
        Point p3 = new Point(20, 30);

        System.out.println("Point count: " + Point.getPointCount());
    }
}
