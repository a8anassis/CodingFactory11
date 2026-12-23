package gr.aueb.cf.ch14;

public class Main {

    public static void main(String[] args) {
        Point p1 = new Point(15.5);
        Point p2 = new Point2D(1.0, 2.0);
        Point p3 = new Point3D(20.1, 7.4, 3.0);

//        Point2D p2 = new Point2D(1.0, 2.0);
//        Point3D p3 = new Point3D(10.1, 7.4, 3.0);

        p1.movePlusOne();
        p2.movePlusOne();
        p3.movePlusOne();

        doMovePlusOne(p1);
        doMovePlusOne(p2);
        doMovePlusOne(p3);

//        System.out.println("p1: " + p1.getX());
//        System.out.println("p2: " + p2.getX() + ", " + ((Point2D) p2).getY());
//        System.out.println("p3: " + p3.getX() + ", " + ((Point2D) p3).getY() + ", " + ((Point3D) p3).getZ());

//        System.out.println(p1);
//        System.out.println(p2);
//        System.out.println(p3);

        doPrint(p1);
        doPrint(p2);
        doPrint(p3);
    }

    public static void doMovePlusOne(Point point) {
        point.movePlusOne();
    }

    public static void doPrint(Point point) {
        System.out.println(point.toString());
    }

}
