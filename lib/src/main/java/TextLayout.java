import java.util.ArrayList;
import java.util.List;

public class TextLayout {
  public String[] layout(String[] words, int space, int width) {
    List<String> result = new ArrayList<>();
    for (String word : words) {
      if (result.isEmpty() || result.getLast().length() + space + word.length() > width) {
        result.add(word);
      } else {
        result.set(
            result.size() - 1, "%s%s%s".formatted(result.getLast(), " ".repeat(space), word));
      }
    }

    return result.stream().toArray(String[]::new);
  }
}
