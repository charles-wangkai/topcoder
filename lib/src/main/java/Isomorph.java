import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Isomorph {
  public int[] minMaxCode(int numVertices, String[] graph) {
    Set<Edge> edges =
        Arrays.stream(graph)
            .flatMap(s -> {
              int[] fields = Arrays.stream(s.split(" ")).mapToInt(Integer::parseInt).toArray();

              return Stream.of(new Edge(fields[0], fields[1]), new Edge(fields[1], fields[0]));
            })
            .collect(Collectors.toSet());

    Outcome outcome = search(edges, IntStream.range(0, numVertices).toArray(), 0);

    return new int[] {outcome.minCode, outcome.maxCode};
  }

  Outcome search(Set<Edge> edges, int[] nodes, int index) {
    if (index == nodes.length) {
      int code = buildCode(edges, nodes);

      return new Outcome(code, code);
    }

    Outcome result = new Outcome(Integer.MAX_VALUE, Integer.MIN_VALUE);
    for (int i = index; i < nodes.length; ++i) {
      swap(nodes, i, index);
      result = Outcome.merge(result, search(edges, nodes, index + 1));
      swap(nodes, i, index);
    }

    return result;
  }

  int buildCode(Set<Edge> edges, int[] nodes) {
    int numVertices = nodes.length;

    int result = 0;
    for (int i = numVertices - 1; i >= 0; --i) {
      for (int j = numVertices - 1; j > i; --j) {
        result = result * 2 + (edges.contains(new Edge(nodes[i], nodes[j])) ? 1 : 0);
      }
    }

    return result;
  }

  void swap(int[] a, int index1, int index2) {
    int temp = a[index1];
    a[index1] = a[index2];
    a[index2] = temp;
  }

  record Edge(int node1, int node2) {}

  record Outcome(int minCode, int maxCode) {
    static Outcome merge(Outcome o1, Outcome o2) {
      return new Outcome(Math.min(o1.minCode, o2.minCode), Math.max(o1.maxCode, o2.maxCode));
    }
  }
}
