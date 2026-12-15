import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Boats {
  public int minCrossings(String[] enemies, int[] weights, int maxWeight) {
    int n = enemies.length;

    Set<Integer> carries = buildCarries(enemies, weights, maxWeight);

    State initial = new State(0, false);

    Map<State, Integer> stateToDistance = new HashMap<>();
    stateToDistance.put(initial, 0);

    Queue<State> queue = new ArrayDeque<>();
    queue.offer(initial);

    while (!queue.isEmpty()) {
      State head = queue.poll();
      if (head.mask == (1 << n) - 1) {
        return stateToDistance.get(head);
      }

      if (head.boatOnOtherSide) {
        int sup = head.mask;
        int sub = sup;
        do {
          if (carries.contains(sub)) {
            State nextState = new State(head.mask - sub, false);
            if (!stateToDistance.containsKey(nextState)) {
              stateToDistance.put(nextState, stateToDistance.get(head) + 1);
              queue.offer(nextState);
            }
          }

          sub = (sub - 1) & sup;
        } while (sub != sup);
      } else {
        int sup = (1 << n) - 1 - head.mask;
        int sub = sup;
        do {
          if (carries.contains(sub)) {
            State nextState = new State(head.mask + sub, true);
            if (!stateToDistance.containsKey(nextState)) {
              stateToDistance.put(nextState, stateToDistance.get(head) + 1);
              queue.offer(nextState);
            }
          }

          sub = (sub - 1) & sup;
        } while (sub != sup);
      }
    }

    return -1;
  }

  Set<Integer> buildCarries(String[] enemies, int[] weights, int maxWeight) {
    int n = enemies.length;

    boolean[][] troubles = new boolean[n][n];
    for (int i = 0; i < enemies.length; ++i) {
      int[] indices =
          Arrays.stream(enemies[i].split(" "))
              .filter(s -> !s.isEmpty())
              .mapToInt(Integer::parseInt)
              .toArray();
      for (int index : indices) {
        troubles[i][index] = true;
        troubles[index][i] = true;
      }
    }

    return IntStream.range(1, 1 << n)
        .filter(carry -> {
          int[] indices = IntStream.range(0, n).filter(i -> ((carry >> i) & 1) == 1).toArray();

          for (int index1 : indices) {
            for (int index2 : indices) {
              if (troubles[index1][index2]) {
                return false;
              }
            }
          }

          return Arrays.stream(indices).map(index -> weights[index]).sum() <= maxWeight;
        })
        .boxed()
        .collect(Collectors.toSet());
  }

  record State(int mask, boolean boatOnOtherSide) {}
}
