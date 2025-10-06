import java.util.*;

public class ConvexHull {

    static class Point implements Comparable<Point> {
        long x, y;
        Point(long x, long y) { this.x = x; this.y = y; }

        public int compareTo(Point o) {
            if (x != o.x) return Long.compare(x, o.x);
            return Long.compare(y, o.y);
        }

        public String toString() { return x + " " + y; }
    }

    static long cross(Point a, Point b, Point c) {
        return (b.x - a.x) * (c.y - a.y) - (b.y - a.y) * (c.x - a.x);
    }

    static List<Point> convexHull(List<Point> pts) {
        Collections.sort(pts);
        if (pts.size() <= 1) return pts;

        List<Point> lower = new ArrayList<>();
        List<Point> upper = new ArrayList<>();

        for (Point p : pts) {
            while (lower.size() >= 2 &&
                   cross(lower.get(lower.size() - 2), lower.get(lower.size() - 1), p) <= 0)
                lower.remove(lower.size() - 1);
            lower.add(p);
        }

        Collections.reverse(pts);
        for (Point p : pts) {
            while (upper.size() >= 2 &&
                   cross(upper.get(upper.size() - 2), upper.get(upper.size() - 1), p) <= 0)
                upper.remove(upper.size() - 1);
            upper.add(p);
        }

        lower.remove(lower.size() - 1);
        upper.remove(upper.size() - 1);
        lower.addAll(upper);
        return lower;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Point> points = new ArrayList<>();

        System.out.println("Enter number of points:");
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            System.out.println("Enter coordinates (x y):");
            for (int i = 0; i < n; i++) {
                points.add(new Point(sc.nextLong(), sc.nextLong()));
            }
        } else {
            // default test set
            points.add(new Point(0,0));
            points.add(new Point(1,1));
            points.add(new Point(2,2));
            points.add(new Point(2,0));
            points.add(new Point(2,1));
            points.add(new Point(0,2));
            points.add(new Point(1,2));
        }

        List<Point> hull = convexHull(points);
        System.out.println("\nConvex Hull points:");
        for (Point p : hull) System.out.println(p);
    }
}
