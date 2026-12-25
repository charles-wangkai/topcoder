import java.util.stream.IntStream;

public class BitFlips {
  public int howMany(int low, int high) {
    return IntStream.rangeClosed(low + 1, high)
        .map(x -> Integer.numberOfTrailingZeros(x) + 1)
        .sum();
  }
}
