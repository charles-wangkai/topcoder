import java.util.HashMap;
import java.util.Map;

public class Messages {
  public int keyPresses(String word, String[] keys) {
    Map<Character, Integer> keyToPressNum = new HashMap<>();
    for (String s : keys) {
      for (int i = 0; i < s.length(); ++i) {
        keyToPressNum.put(s.charAt(i), i + 1);
      }
    }

    return word.chars().map(c -> keyToPressNum.get((char) c)).sum();
  }
}
