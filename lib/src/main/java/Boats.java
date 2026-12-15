import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Boats {
  public int minCrossings(String[] enemies, int[] weights, int maxWeight) {
    int n = enemies.length;

    Set<Integer> carries = buildCarries(enemies, weights, maxWeight);

    int initialCode = encode(new State(0, false));

    Integer[] distances = new Integer[(1 << n) * 2];
    distances[initialCode] = 0;

    Queue<Integer> queue = new ArrayDeque<>();
    queue.offer(initialCode);

    while (!queue.isEmpty()) {
      int code = queue.poll();
      State state = decode(code);

      if (state.mask == (1 << n) - 1) {
        return distances[code];
      }

      if (state.boatOnOtherSide) {
        int sup = state.mask;
        int sub = sup;
        do {
          if (carries.contains(sub)) {
            int nextCode = encode(new State(state.mask - sub, false));
            if (distances[nextCode] == null) {
              distances[nextCode] = distances[code] + 1;
              queue.offer(nextCode);
            }
          }

          sub = (sub - 1) & sup;
        } while (sub != sup);
      } else {
        int sup = (1 << n) - 1 - state.mask;
        int sub = sup;
        do {
          if (carries.contains(sub)) {
            int nextCode = encode(new State(state.mask + sub, true));
            if (distances[nextCode] == null) {
              distances[nextCode] = distances[code] + 1;
              queue.offer(nextCode);
            }
          }

          sub = (sub - 1) & sup;
        } while (sub != sup);
      }
    }

    return -1;
  }

  int encode(State state) {
    return state.mask * 2 + (state.boatOnOtherSide ? 1 : 0);
  }

  State decode(int code) {
    return new State(code / 2, code % 2 == 1);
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
