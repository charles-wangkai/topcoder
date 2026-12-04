import static java.util.Map.entry;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.Optional;

public class Nestings {
  static final Map<String, String> RIGHT_TO_LEFT =
      Map.ofEntries(
          entry(">", "<"), entry(")", "("), entry("]", "["), entry("}", "{"), entry("*/", "/*"));

  public int howDeep(String nested) {
    int maxDepth = 0;
    Deque<String> stack = new ArrayDeque<>();
    int index = 0;
    while (index != nested.length()) {
      int index_ = index;
      Optional<String> left =
          RIGHT_TO_LEFT.values().stream().filter(l -> nested.startsWith(l, index_)).findAny();
      if (left.isPresent()) {
        stack.push(left.get());
        index += left.get().length();
      } else {
        Optional<String> right =
            RIGHT_TO_LEFT.keySet().stream().filter(r -> nested.startsWith(r, index_)).findAny();
        if (right.isPresent()) {
          if (stack.isEmpty() || !stack.peek().equals(RIGHT_TO_LEFT.get(right.get()))) {
            return -1;
          }

          stack.pop();
          index += right.get().length();
        } else if (Character.isLetter(nested.charAt(index))) {
          ++index;
        } else {
          return -1;
        }
      }

      maxDepth = Math.max(maxDepth, stack.size());
    }

    return stack.isEmpty() ? maxDepth : -1;
  }
}
