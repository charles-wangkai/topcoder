import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

public class Exchange {
  public int min(int[] johnCoins, int[] maryCoins, int debt) {
    int[] coins =
        IntStream.concat(
                Arrays.stream(johnCoins), Arrays.stream(maryCoins).map(maryCoin -> -maryCoin))
            .toArray();

    Map<Integer, Integer> dp = Map.of(0, 0);
    for (int coin : coins) {
      Map<Integer, Integer> nextDp = new HashMap<>(dp);
      for (int prev : dp.keySet()) {
        int next = prev + coin;
        nextDp.put(next, Math.min(nextDp.getOrDefault(next, Integer.MAX_VALUE), dp.get(prev) + 1));
      }

      dp = nextDp;
    }

    return dp.getOrDefault(debt, -1);
  }
}
