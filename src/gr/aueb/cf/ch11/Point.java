package gr.aueb.cf.ch11;

/**
 * 2D Point.
 */
public class Point {
    private static int pointCount;
    private int x;
    private int y;

    static {
        pointCount = 0;
    }

    public Point() {
        pointCount++;
    }

    public Point(int x, int y) {
        pointCount++;
        this.x = x;
        this.y = y;
    }

    public static int getPointCount() {
        return pointCount;
    }

    public static void setPointCount(int pointCount) {
        Point.pointCount = pointCount;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}
