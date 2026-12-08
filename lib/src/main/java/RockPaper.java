import static java.util.Map.entry;

import java.util.Map;
import java.util.stream.IntStream;

public class RockPaper {
  static final Map<Character, Character> MOVE_TO_BEATEN =
      Map.ofEntries(entry('R', 'S'), entry('P', 'R'), entry('S', 'P'));

  public int maxWins(String moves) {
    return IntStream.range(0, moves.length() / 3)
        .map(i -> computeMaxWinNum(moves.substring(i * 3, (i + 1) * 3)))
        .sum();
  }

  int computeMaxWinNum(String s) {
    return MOVE_TO_BEATEN.keySet().stream()
        .mapToInt(move -> (int) s.chars().filter(c -> c == MOVE_TO_BEATEN.get(move)).count())
        .max()
        .getAsInt();
  }
}
