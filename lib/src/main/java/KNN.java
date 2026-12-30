import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

public class KNN {
  public String knn(String[] known, int[] unknown, int[] weights, int K) {
    String[] classifications =
        Arrays.stream(known)
            .map(s -> {
              String[] fields = s.split(" ");
              int[] values =
                  IntStream.range(0, fields.length - 1)
                      .map(i -> Integer.parseInt(fields[i]))
                      .toArray();
              String classification = fields[fields.length - 1];

              return new Element(computeSquaredDistance(weights, unknown, values), classification);
            })
            .sorted(Comparator.comparing(Element::squaredDistance))
            .limit(K)
            .map(Element::classification)
            .toArray(String[]::new);

    Map<String, Integer> classificationToCount = new HashMap<>();
    for (String classification : classifications) {
      classificationToCount.put(
          classification, classificationToCount.getOrDefault(classification, 0) + 1);
    }

    int maxCount =
        classificationToCount.values().stream().mapToInt(Integer::intValue).max().getAsInt();

    return classificationToCount.keySet().stream()
        .filter(classification -> classificationToCount.get(classification) == maxCount)
        .findAny()
        .get();
  }

  int computeSquaredDistance(int[] weights, int[] values1, int[] values2) {
    return IntStream.range(0, weights.length)
        .map(i -> weights[i] * (values1[i] - values2[i]) * (values1[i] - values2[i]))
        .sum();
  }

  record Element(int squaredDistance, String classification) {}
}
