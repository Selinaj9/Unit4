import java.util.ArrayList;
import java.util.regex.Matcher;

public class Main {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle(20, 10, new Point(10,15));

        ArrayList<Point> points = rect.findPoints();

        int count = 0;
        boolean b = false;
        for (int i = 0; i < 50; i++) {
            int x = (int) (Math.random() * 51);
            int y = (int) (Math.random() * 51);
            int length = (int) (Math.random() * 41 + 10);
            int width = (int) (Math.random() * 6 + 5);
            Rectangle rect1 = new Rectangle(length, width, new Point(x, y));
            ArrayList<Point> rect1Points = rect1.findPoints();
            for (Point point : rect1Points) {
                for (Point value : points) {
                    if (point.toString().equals(value.toString())) {
                        count++;
                        b = true;
                    }
                }
                if (b) {
                    b = false;
                    break;
                }
            }
        }
        System.out.println(count);
    }
}