import java.util.stream.IntStream;

public class StringFind {
  public int howMany(String text, String part) {
    return (int) IntStream.range(0, text.length()).filter(i -> text.startsWith(part, i)).count();
  }
}
