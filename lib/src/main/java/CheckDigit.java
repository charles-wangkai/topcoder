import java.util.stream.IntStream;

public class CheckDigit {
  public int getCheckDigit(String s) {
    return IntStream.range(0, s.length()).map(i -> (i + 1) * (s.charAt(i) - 'A' + 1)).sum() % 10;
  }
}
