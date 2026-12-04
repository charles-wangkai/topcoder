import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class ManyPaths {
  static final char[] ALL_PATHS = {'A', 'B', 'C'};

  public int numWin(String[] map, int len) {
    Map<Character, List<Edge>> pathToEdges = new HashMap<>();
    for (String s : map) {
      String[] fields = s.split(" ");
      String from = fields[0];
      char path = fields[1].charAt(0);
      String to = fields[2];

      pathToEdges.putIfAbsent(path, new ArrayList<>());
      pathToEdges.get(path).add(new Edge(from, to));
    }

    return search(pathToEdges, new char[len], 0);
  }

  int search(Map<Character, List<Edge>> pathToEdges, char[] paths, int index) {
    if (index == paths.length) {
      return isWinnable(pathToEdges, paths) ? 1 : 0;
    }

    int result = 0;
    for (char path : ALL_PATHS) {
      paths[index] = path;
      result += search(pathToEdges, paths, index + 1);
    }

    return result;
  }

  boolean isWinnable(Map<Character, List<Edge>> pathToEdges, char[] paths) {
    Set<String> locations = Set.of("START");
    for (char path : paths) {
      Set<String> locations_ = locations;
      locations =
          pathToEdges.getOrDefault(path, List.of()).stream()
              .filter(edge -> locations_.contains(edge.from))
              .map(Edge::to)
              .collect(Collectors.toSet());
    }

    return locations.contains("SACRED");
  }

  record Edge(String from, String to) {}
}
