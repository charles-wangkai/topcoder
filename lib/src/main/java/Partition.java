import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Partition {
  public int mincut(String[] busses, int capacity, int boards) {
    Bus[] busArray =
        Arrays.stream(busses)
            .map(b -> {
              String[] fields = b.split(" ");
              int size = Integer.parseInt(fields[0]);
              String[] connectedComponents =
                  IntStream.range(1, fields.length).mapToObj(i -> fields[i]).toArray(String[]::new);

              return new Bus(size, connectedComponents);
            })
            .toArray(Bus[]::new);

    String[] components =
        Arrays.stream(busArray)
            .flatMap(bus -> Arrays.stream(bus.connectedComponents))
            .distinct()
            .toArray(String[]::new);

    Map<String, Integer> componentToIndex =
        IntStream.range(0, components.length)
            .boxed()
            .collect(Collectors.toMap(i -> components[i], i -> i));

    return search(
        capacity, boards, busArray, components, componentToIndex, new int[components.length], 0);
  }

  int search(
      int capacity,
      int boards,
      Bus[] busArray,
      String[] components,
      Map<String, Integer> componentToIndex,
      int[] placed,
      int index) {
    if (index == placed.length) {
      return checkCapacity(capacity, placed)
          ? Arrays.stream(busArray)
              .filter(bus ->
                  Arrays.stream(bus.connectedComponents)
                          .mapToInt(component -> placed[componentToIndex.get(component)])
                          .distinct()
                          .count()
                      > 1)
              .mapToInt(Bus::size)
              .sum()
          : Integer.MAX_VALUE;
    }

    int result = Integer.MAX_VALUE;
    for (int i = 0; i < boards; ++i) {
      placed[index] = i;
      result =
          Math.min(
              result,
              search(capacity, boards, busArray, components, componentToIndex, placed, index + 1));
    }

    return result;
  }

  boolean checkCapacity(int capacity, int[] placed) {
    Map<Integer, Integer> boardToCount = new HashMap<>();
    for (int board : placed) {
      boardToCount.put(board, boardToCount.getOrDefault(board, 0) + 1);
    }

    return boardToCount.values().stream().allMatch(count -> count <= capacity);
  }

  record Bus(int size, String[] connectedComponents) {}
}
