import java.util.Arrays;
import java.util.stream.IntStream;

public class Task {
  public int fastest(int[] task1, int[] task2) {
    int[] tasks = IntStream.concat(Arrays.stream(task1), Arrays.stream(task2)).toArray();

    return IntStream.range(0, 1 << tasks.length)
        .map(mask -> {
          int[] times = new int[2];
          for (int i = 0; i < tasks.length; ++i) {
            times[(mask >> i) & 1] += tasks[i];
          }

          return Math.max(times[0], times[1]);
        })
        .min()
        .getAsInt();
  }
}
