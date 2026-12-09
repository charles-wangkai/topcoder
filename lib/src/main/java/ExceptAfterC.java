import java.util.stream.IntStream;

public class ExceptAfterC {
  public int violations(String word) {
    return (int)
        IntStream.range(0, word.length())
            .filter(i ->
                word.startsWith("CIE", i)
                    || (word.startsWith("EI", i) && (i == 0 || word.charAt(i - 1) != 'C')))
            .count();
  }
}
