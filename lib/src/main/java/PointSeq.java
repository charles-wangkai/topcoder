import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

public class PointSeq {
  public String[] makeSeq(int[] xs, int[] ys) {
    int[] sortedIndices =
        IntStream.range(0, xs.length)
            .boxed()
            .sorted(Comparator.comparing(i -> xs[i]))
            .mapToInt(Integer::intValue)
            .toArray();

    List<Integer> indices = new ArrayList<>();
    indices.add(sortedIndices[0]);
    indices.add(sortedIndices[1]);

    for (int i = 2; i < sortedIndices.length; ++i) {
      indices.add(sortedIndices[i]);

      while (indices.size() >= 3
          && !isRightTurn(
              xs,
              ys,
              indices.get(indices.size() - 3),
              indices.get(indices.size() - 2),
              indices.get(indices.size() - 1))) {
        indices.remove(indices.size() - 2);
      }
    }

    return indices.stream()
        .map(index -> "%d,%d".formatted(xs[index], ys[index]))
        .toArray(String[]::new);
  }

  boolean isRightTurn(int[] xs, int[] ys, int index1, int index2, int index3) {
    int ax = xs[index2] - xs[index1];
    int ay = ys[index2] - ys[index1];

    int bx = xs[index3] - xs[index2];
    int by = ys[index3] - ys[index2];

    return (long) ax * by - (long) ay * bx < 0;
  }
}
