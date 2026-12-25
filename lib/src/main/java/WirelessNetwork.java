import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class WirelessNetwork {
  public int[] findPath(String[] connections, int start, int end) {
    int n = connections.length;

    Integer[] nexts = new Integer[n];
    nexts[end] = -1;

    List<Integer> nodes = List.of(end);
    while (!nodes.isEmpty()) {
      List<Integer> prevNodes = new ArrayList<>();
      for (int node : nodes) {
        for (int i = 0; i < n; ++i) {
          if (connections[i].charAt(node) == '1' && nexts[i] == null) {
            nexts[i] = node;
            prevNodes.add(i);
          }
        }
      }
      Collections.sort(prevNodes);

      nodes = prevNodes;
    }

    if (nexts[start] == null) {
      return new int[0];
    }

    List<Integer> path = new ArrayList<>();
    int curr = start;
    while (curr != -1) {
      path.add(curr);
      curr = nexts[curr];
    }

    return path.stream().mapToInt(Integer::intValue).toArray();
  }
}
