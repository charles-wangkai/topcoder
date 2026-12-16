import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

public class LANConnectivity {
  public int numConnects(String[] connects) {
    int n = connects.length;

    Edge[] edges =
        IntStream.range(0, connects.length)
            .boxed()
            .flatMap(i ->
                Arrays.stream(connects[i].split(" "))
                    .mapToInt(Integer::parseInt)
                    .mapToObj(j -> new Edge(Math.min(i, j), Math.max(i, j))))
            .distinct()
            .toArray(Edge[]::new);

    return (int)
        IntStream.range(0, 1 << edges.length)
            .filter(mask -> Integer.bitCount(mask) == n - 1)
            .filter(mask -> {
              Edge[] chosen =
                  IntStream.range(0, edges.length)
                      .filter(i -> ((mask >> i) & 1) == 1)
                      .mapToObj(i -> edges[i])
                      .toArray(Edge[]::new);

              Dsu dsu = new Dsu(n);
              for (Edge edge : chosen) {
                int leader1 = dsu.find(edge.node1);
                int leader2 = dsu.find(edge.node2);
                if (leader1 == leader2) {
                  return false;
                }

                dsu.union(leader1, leader2);
              }

              return true;
            })
            .count();
  }

  record Edge(int node1, int node2) {}

  class Dsu {
    int[] parentOrSizes;

    Dsu(int n) {
      parentOrSizes = new int[n];
      Arrays.fill(parentOrSizes, -1);
    }

    int find(int a) {
      if (parentOrSizes[a] < 0) {
        return a;
      }

      parentOrSizes[a] = find(parentOrSizes[a]);

      return parentOrSizes[a];
    }

    void union(int a, int b) {
      int aLeader = find(a);
      int bLeader = find(b);
      if (aLeader != bLeader) {
        parentOrSizes[aLeader] += parentOrSizes[bLeader];
        parentOrSizes[bLeader] = aLeader;
      }
    }

    int getSize(int a) {
      return -parentOrSizes[find(a)];
    }

    Map<Integer, List<Integer>> buildLeaderToGroup() {
      Map<Integer, List<Integer>> leaderToGroup = new HashMap<>();
      for (int i = 0; i < parentOrSizes.length; ++i) {
        int leader = find(i);
        leaderToGroup.putIfAbsent(leader, new ArrayList<>());
        leaderToGroup.get(leader).add(i);
      }

      return leaderToGroup;
    }
  }
}