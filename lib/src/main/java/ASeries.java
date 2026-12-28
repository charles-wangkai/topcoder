import java.util.HashMap;
import java.util.Map;

public class ASeries {
  public int longest(int[] values) {
    Map<Integer, Integer> valueToCount = new HashMap<>();
    for (int value : values) {
      valueToCount.put(value, valueToCount.getOrDefault(value, 0) + 1);
    }

    int result = valueToCount.values().stream().mapToInt(Integer::intValue).max().getAsInt();
    for (int first : valueToCount.keySet()) {
      for (int second : valueToCount.keySet()) {
        if (second != first) {
          result = Math.max(result, computeLength(valueToCount, first, second));
        }
      }
    }

    return result;
  }

  int computeLength(Map<Integer, Integer> valueToCount, int first, int second) {
    int result = 0;
    for (int i = first; valueToCount.containsKey(i); i += second - first) {
      ++result;
    }

    return result;
  }
}
