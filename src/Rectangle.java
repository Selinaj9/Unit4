import java.util.ArrayList;

public class Rectangle {
    private int length;
    private int width;
    private int topLeftX;
    private int topLeftY;
    private int topRightX;
    private int topRightY;
    private int bottomLeftX;
    private int bottomLeftY;
    private Point position;

    public Rectangle (int l, int w, Point point) {
        length = l;
        width = w;
        topLeftX = point.getX();
        topLeftY = point.getY();
        position = point;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public Point getPosition() {
        return position;
    }

    public void setPosition(Point position) {
        this.position = position;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getTopLeftX() {
        return topLeftX;
    }

    public void setTopLeftX(int topLeftX) {
        this.topLeftX = topLeftX;
    }

    public int getTopLeftY() {
        return topLeftY;
    }

    public void setTopLeftY(int topLeftY) {
        this.topLeftY = topLeftY;
    }

    public ArrayList<Point> findPoints() {
        ArrayList<Point> points = new ArrayList<Point>();
        for (int i = topLeftY; i >= topLeftY - width ; i--) {
            for (int j = topLeftX; j <= topLeftX + length; j++) {
                Point temp = new Point(j, i);
                points.add(temp);
            }
        }
        return points;
    }


}