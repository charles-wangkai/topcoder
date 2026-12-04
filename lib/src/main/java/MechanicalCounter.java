import java.util.stream.IntStream;

public class MechanicalCounter {
  public int amountWear(int start, int finish) {
    return IntStream.rangeClosed(start + 1, finish)
        .map(x -> Integer.numberOfTrailingZeros(x) + 1)
        .sum();
  }
}
