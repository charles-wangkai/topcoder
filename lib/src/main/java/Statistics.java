import java.util.Arrays;

public class Statistics {
  public int getRange(int[] numbers) {
    return Arrays.stream(numbers).max().getAsInt() - Arrays.stream(numbers).min().getAsInt();
  }
}
