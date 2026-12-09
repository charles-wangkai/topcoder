import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Circles {
  public String visit(int start, int finish, int[] points) {
    Map<Integer, Character> ANGLE_TO_NAME =
        IntStream.range(0, points.length)
            .boxed()
            .collect(Collectors.toMap(i -> normalize(points[i]), i -> (char) (i + 'A')));

    StringBuilder result = new StringBuilder();
    int current = normalize(start);
    while (current != normalize(finish)) {
      if (ANGLE_TO_NAME.containsKey(current)) {
        result.append(ANGLE_TO_NAME.get(current));
      }

      current = normalize(current + 1);
    }

    return result.toString();
  }

  int normalize(int degree) {
    return Math.floorMod(degree, 360);
  }
}
