// https://www.geeksforgeeks.org/dsa/eulerian-path-and-circuit/
// Book "挑战程序设计竞赛 (第 2 版)", Page 157

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalInt;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Dominoes2 {
  static final int MAX_VALUE = 6;

  public int fewestNeeded(String[] bones) {
    Set<Domino> given =
        Arrays.stream(bones)
            .map(bone -> {
              int dotIndex = bone.indexOf(',');
              int x = Integer.parseInt(bone.substring(1, dotIndex));
              int y = Integer.parseInt(bone.substring(dotIndex + 1, bone.length() - 1));

              return new Domino(Math.min(x, y), Math.max(x, y));
            })
            .collect(Collectors.toSet());

    List<Domino> extras = new ArrayList<>();
    for (int value1 = 0; value1 <= MAX_VALUE; ++value1) {
      for (int value2 = value1; value2 <= MAX_VALUE; ++value2) {
        Domino domino = new Domino(value1, value2);
        if (!given.contains(domino)) {
          extras.add(domino);
        }
      }
    }

    for (int k = 0; ; ++k) {
      int comb = (1 << k) - 1;
      while (comb < 1 << extras.size()) {
        int comb_ = comb;
        Domino[] dominos =
            Stream.concat(
                    given.stream(),
                    IntStream.range(0, extras.size())
                        .filter(i -> ((comb_ >> i) & 1) == 1)
                        .mapToObj(extras::get))
                .toArray(Domino[]::new);
        if (isEulerPath(dominos)) {
          return k;
        }

        if (k == 0) {
          break;
        }

        int x = comb & -comb;
        int y = comb + x;
        comb = (((comb & ~y) / x) >> 1) | y;
      }
    }
  }

  boolean isEulerPath(Domino[] dominos) {
    @SuppressWarnings("unchecked")
    List<Integer>[] adjLists = new List[MAX_VALUE + 1];
    for (int i = 0; i < adjLists.length; ++i) {
      adjLists[i] = new ArrayList<>();
    }
    for (Domino domino : dominos) {
      adjLists[domino.value1].add(domino.value2);
      adjLists[domino.value2].add(domino.value1);
    }

    return isConnected(adjLists)
        && Arrays.stream(adjLists).filter(adjList -> adjList.size() % 2 == 1).count() <= 2;
  }

  boolean isConnected(List<Integer>[] adjLists) {
    int n = adjLists.length;

    OptionalInt startNode = IntStream.range(0, n).filter(i -> !adjLists[i].isEmpty()).findAny();
    if (startNode.isEmpty()) {
      return true;
    }

    boolean[] visited = new boolean[n];
    search(visited, adjLists, startNode.getAsInt());

    return IntStream.range(0, n).allMatch(i -> adjLists[i].isEmpty() || visited[i]);
  }

  void search(boolean[] visited, List<Integer>[] adjLists, int node) {
    visited[node] = true;

    for (int adj : adjLists[node]) {
      if (!visited[adj]) {
        search(visited, adjLists, adj);
      }
    }
  }

  record Domino(int value1, int value2) {}
}
