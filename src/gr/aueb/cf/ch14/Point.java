package gr.aueb.cf.ch14;

/**
 * Represents a point in a 1D space.
 */
public class Point {
    private double x;

    public Point() {

    }

    public Point(double x) {
        this.x = x;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void movePlusOne() {
        x += 1;
    }

    protected void movePlus10() {
        x += 10;
    }

    private void reset() {
        x = 0;
    }

    @Override
    public String toString() {
        return String.format("(%.2f)", getX());
    }
}
