import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

public class VertHorizInter {
  public String[] howMany(String[] lines) {
    Segment[] segments =
        Arrays.stream(lines)
            .map(line -> {
              int[] fields = Arrays.stream(line.split(" ")).mapToInt(Integer::parseInt).toArray();
              int x1 = fields[0];
              int y1 = fields[1];
              int x2 = fields[2];
              int y2 = fields[3];

              return new Segment(new Point(x1, y1), new Point(x2, y2));
            })
            .toArray(Segment[]::new);

    Set<Point> intersections = new HashSet<>();
    for (int i = 0; i < segments.length; ++i) {
      for (int j = i + 1; j < segments.length; ++j) {
        Point intersection = computeIntersection(segments[i], segments[j]);
        if (intersection != null) {
          intersections.add(intersection);
        }
      }
    }

    return intersections.stream()
        .sorted(Comparator.comparing(Point::x).thenComparing(Point::y))
        .map(point -> "%d %d".formatted(point.x, point.y))
        .toArray(String[]::new);
  }

  Point computeIntersection(Segment s1, Segment s2) {
    int xMin1 = Math.min(s1.p1.x, s1.p2.x);
    int xMax1 = Math.max(s1.p1.x, s1.p2.x);
    int yMin1 = Math.min(s1.p1.y, s1.p2.y);
    int yMax1 = Math.max(s1.p1.y, s1.p2.y);

    int xMin2 = Math.min(s2.p1.x, s2.p2.x);
    int xMax2 = Math.max(s2.p1.x, s2.p2.x);
    int yMin2 = Math.min(s2.p1.y, s2.p2.y);
    int yMax2 = Math.max(s2.p1.y, s2.p2.y);

    int xMin = Math.max(xMin1, xMin2);
    int xMax = Math.min(xMax1, xMax2);

    int yMin = Math.max(yMin1, yMin2);
    int yMax = Math.min(yMax1, yMax2);

    return (xMin == xMax && yMin == yMax) ? new Point(xMin, yMin) : null;
  }

  record Point(int x, int y) {}

  record Segment(Point p1, Point p2) {}
}
