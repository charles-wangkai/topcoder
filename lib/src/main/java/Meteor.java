import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.stream.IntStream;

public class Meteor {
  public int numHits(int[] xCoor, int[] yCoor, int radius) {
    int n = xCoor.length;

    int[] transitions = buildTransitions(xCoor, yCoor, radius);

    Map<Integer, Integer> stateToDistance = new HashMap<>();
    stateToDistance.put(0, 0);

    Queue<Integer> queue = new ArrayDeque<>();
    queue.offer(0);

    int targetState = encode(IntStream.range(0, n).map(i -> 2).toArray());

    while (true) {
      int head = queue.poll();
      int[] counts = decode(n, head);

      for (int transition : transitions) {
        int nextState = encode(transit(counts, transition));
        int nextDistance = stateToDistance.get(head) + 1;

        if (nextState == targetState) {
          return nextDistance;
        }
        if (!stateToDistance.containsKey(nextState)) {
          stateToDistance.put(nextState, nextDistance);
          queue.offer(nextState);
        }
      }
    }
  }

  int[] decode(int n, int state) {
    int[] counts = new int[n];
    for (int i = counts.length - 1; i >= 0; --i) {
      counts[i] = state % 3;
      state /= 3;
    }

    return counts;
  }

  int encode(int[] counts) {
    int state = 0;
    for (int count : counts) {
      state = state * 3 + count;
    }

    return state;
  }

  int[] transit(int[] counts, int transition) {
    int[] result = new int[counts.length];
    for (int i = 0; i < result.length; ++i) {
      result[i] = Math.min(2, counts[i] + ((transition >> i) & 1));
    }

    return result;
  }

  int[] buildTransitions(int[] xCoor, int[] yCoor, int radius) {
    int n = xCoor.length;

    int minX = Arrays.stream(xCoor).min().getAsInt();
    int maxX = Arrays.stream(xCoor).max().getAsInt();
    int minY = Arrays.stream(yCoor).min().getAsInt();
    int maxY = Arrays.stream(yCoor).max().getAsInt();

    Set<Integer> transitions = new HashSet<>();
    for (int x = minX; x <= maxX; ++x) {
      for (int y = minY; y <= maxY; ++y) {
        int x_ = x;
        int y_ = y;
        transitions.add(
            IntStream.range(0, n)
                .filter(i -> isWithin(radius, x_, y_, xCoor[i], yCoor[i]))
                .map(i -> 1 << i)
                .sum());
      }
    }

    return transitions.stream()
        .filter(transition ->
            !transitions.stream().anyMatch(t -> t != transition && (transition & t) == transition))
        .mapToInt(Integer::intValue)
        .toArray();
  }

  boolean isWithin(int distance, int x1, int y1, int x2, int y2) {
    return square(x1 - x2) + square(y1 - y2) <= square(distance);
  }

  int square(int a) {
    return a * a;
  }
}
