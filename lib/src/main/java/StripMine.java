import java.util.HashMap;
import java.util.Map;

public class StripMine {
  static final int MAX_HEIGHT_DIFF = 3;

  public int maxProfit(int limit, String[] report) {
    int row = report.length;
    int col = report[0].length();

    Map<State, Integer> dp = Map.of(new State(limit, 0), 0);
    for (int c = 0; c < col; ++c) {
      Map<State, Integer> nextDp = new HashMap<>();

      int[] profits = new int[row + 1];
      for (int i = 1; i < profits.length; ++i) {
        profits[i] = profits[i - 1] + (report[i - 1].charAt(c) - 'A' - 3);
      }

      for (State state : dp.keySet()) {
        for (int d = -MAX_HEIGHT_DIFF; d <= MAX_HEIGHT_DIFF; ++d) {
          int nextHeight = state.height + d;
          int nextRest = state.rest - nextHeight;
          if (nextRest >= 0 && nextHeight >= 0 && nextHeight <= row) {
            State nextState = new State(nextRest, nextHeight);
            nextDp.put(
                nextState,
                Math.max(
                    nextDp.getOrDefault(nextState, Integer.MIN_VALUE),
                    dp.get(state) + profits[nextHeight]));
          }
        }
      }

      dp = nextDp;
    }

    return dp.keySet().stream()
        .filter(state -> state.height <= MAX_HEIGHT_DIFF)
        .mapToInt(dp::get)
        .max()
        .getAsInt();
  }

  record State(int rest, int height) {}
}
