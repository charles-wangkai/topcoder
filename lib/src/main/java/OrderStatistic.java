import java.util.Arrays;
import java.util.Comparator;

public class OrderStatistic {
  public int getStat(int[] numbers, int i) {
    return Arrays.stream(numbers)
        .boxed()
        .sorted(Comparator.reverseOrder())
        .skip(i - 1)
        .findFirst()
        .get();
  }
}
