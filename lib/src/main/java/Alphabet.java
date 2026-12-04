import java.util.HashMap;
import java.util.Map;

public class Alphabet {
  public int choices(String decree) {
    Map<State, Integer> dp = Map.of(new State(0, 0), 1);
    for (char c : decree.toCharArray()) {
      Map<State, Integer> nextDp = new HashMap<>();
      for (State state : dp.keySet()) {
        if (c == 'A') {
          for (int i = 0; i < state.leftNum + 1; ++i) {
            State nextState = new State(i, state.leftNum + state.rightNum + 1 - i);
            nextDp.put(nextState, add(nextDp.getOrDefault(nextState, 0), dp.get(state)));
          }
        } else {
          for (int i = 0; i < state.rightNum + 1; ++i) {
            State nextState = new State(state.leftNum + state.rightNum + 1 - i, i);
            nextDp.put(nextState, add(nextDp.getOrDefault(nextState, 0), dp.get(state)));
          }
        }
      }

      dp = nextDp;
    }

    int result = dp.values().stream().mapToInt(Integer::intValue).reduce(0, this::add);

    return (result > 1_000_000_000) ? -1 : result;
  }

  int add(int x, int y) {
    return (int) Math.min(Integer.MAX_VALUE, (long) x + y);
  }

  record State(int leftNum, int rightNum) {}
}
