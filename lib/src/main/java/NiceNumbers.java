import java.util.stream.IntStream;

public class NiceNumbers {
  public int howMany(int n) {
    int result = 0;
    while (!isNice(n)) {
      ++n;
      ++result;
    }

    return result;
  }

  boolean isNice(int x) {
    String s = String.valueOf(x);

    return s.chars().distinct().count() <= 2
        || new StringBuilder(s).reverse().toString().equals(s)
        || IntStream.range(0, s.length() - 1)
            .allMatch(i -> Math.abs(s.charAt(i) - s.charAt(i + 1)) == 1);
  }
}
