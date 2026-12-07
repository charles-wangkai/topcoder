import java.util.Arrays;
import java.util.stream.IntStream;

public class HatGame {
  static final int LIMIT = 12;

  public int numGroups(int[] nums) {
    int result = 0;
    for (int a = 1; a <= LIMIT; ++a) {
      for (int b = a + 1; b <= LIMIT; ++b) {
        int[] values = IntStream.concat(Arrays.stream(nums), IntStream.of(a, b)).toArray();
        if (Arrays.stream(values).distinct().count() == 6
            && Arrays.stream(values).sum() * 2 > IntStream.rangeClosed(1, LIMIT).sum()) {
          ++result;
        }
      }
    }

    return result;
  }
}
