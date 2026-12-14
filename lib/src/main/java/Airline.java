import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Airline {
  public int schedule(String[] messages) {
    Flight[] flights =
        Arrays.stream(messages)
            .map(message -> {
              String[] fields = message.split(" ");
              String airport1 = fields[0];
              String airport2 = fields[1];
              int cost = Integer.parseInt(fields[2]);

              return new Flight(airport1, airport2, cost);
            })
            .sorted(Comparator.comparing(Flight::cost))
            .toArray(Flight[]::new);

    String[] airports =
        Arrays.stream(flights)
            .flatMap(flight -> Stream.of(flight.airport1, flight.airport2))
            .distinct()
            .toArray(String[]::new);

    Map<String, Integer> airportToIndex =
        IntStream.range(0, airports.length)
            .boxed()
            .collect(Collectors.toMap(i -> airports[i], i -> i));

    int result = 0;
    Dsu dsu = new Dsu(airports.length);
    for (Flight flight : flights) {
      int leader1 = dsu.find(airportToIndex.get(flight.airport1));
      int leader2 = dsu.find(airportToIndex.get(flight.airport2));
      if (leader1 != leader2) {
        dsu.union(leader1, leader2);
        result += flight.cost;
      }
    }

    return result;
  }

  record Flight(String airport1, String airport2, int cost) {}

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
