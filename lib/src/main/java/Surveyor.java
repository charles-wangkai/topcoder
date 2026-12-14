// https://www.mathwords.com/s/shoelace_formula.htm

import java.util.stream.IntStream;

public class Surveyor {
  public int area(String direction, int[] length) {
    Point[] points = new Point[direction.length()];
    points[0] = new Point(0, 0);
    for (int i = 1; i < points.length; ++i) {
      int x = points[i - 1].x;
      int y = points[i - 1].y;
      if (direction.charAt(i - 1) == 'N') {
        y += length[i - 1];
      } else if (direction.charAt(i - 1) == 'E') {
        x += length[i - 1];
      } else if (direction.charAt(i - 1) == 'S') {
        y -= length[i - 1];
      } else {
        x -= length[i - 1];
      }

      points[i] = new Point(x, y);
    }

    return Math.abs(
            IntStream.range(0, points.length)
                .map(i -> {
                  Point p1 = points[i];
                  Point p2 = points[(i + 1) % points.length];

                  return p1.x * p2.y - p2.x * p1.y;
                })
                .sum())
        / 2;
  }

  record Point(int x, int y) {}
}
