import java.util.stream.IntStream;

public class Booksearch {
  public int search(int[] prices, int[] rates) {
    return IntStream.range(0, prices.length).map(i -> prices[i] / rates[i]).min().getAsInt();
  }
}
