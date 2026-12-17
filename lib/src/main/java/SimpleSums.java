import java.util.stream.IntStream;

public class SimpleSums {
  public int[] compute(int n) {
    return new int[] {
      IntStream.rangeClosed(1, n).sum(),
      IntStream.rangeClosed(1, n).map(x -> x * x).sum(),
      IntStream.rangeClosed(1, n).map(x -> x * x * x).sum()
    };
  }
}
