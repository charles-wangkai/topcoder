import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

public class Multiplier {
  public int spending(int amount, int[] percent) {
    return search(
        new HashMap<>(),
        new int[][] {{percent[0], percent[1]}, {percent[2], percent[3]}},
        0,
        amount);
  }

  int search(Map<State, Integer> cache, int[][] percents, int sector, int expenditure) {
    if (expenditure == 0) {
      return 0;
    }

    State state = new State(sector, expenditure);
    if (!cache.containsKey(state)) {
      cache.put(
          state,
          IntStream.range(0, 2)
              .map(i -> {
                int additional = expenditure * percents[sector][i] / 100;

                return additional + search(cache, percents, i, additional);
              })
              .sum());
    }

    return cache.get(state);
  }

  record State(int sector, int expenditure) {}
}
