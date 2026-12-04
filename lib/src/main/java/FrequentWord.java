import java.util.HashMap;
import java.util.Map;

public class FrequentWord {
  public int howMany(String[] wordlist) {
    Map<String, Integer> keyToCount = new HashMap<>();
    for (String words : wordlist) {
      for (String word : words.split(" ")) {
        String key = word.toLowerCase();
        keyToCount.put(key, keyToCount.getOrDefault(key, 0) + 1);
      }
    }

    return keyToCount.values().stream().mapToInt(Integer::intValue).max().getAsInt();
  }
}
