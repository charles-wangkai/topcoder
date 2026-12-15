import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.IntStream;

public class GameLocations {
  public int maximizeProfits(int[] machinePotential, int[] locationVisibility) {
    int[] sortedPotentials =
        Arrays.stream(machinePotential)
            .boxed()
            .sorted(Comparator.reverseOrder())
            .mapToInt(Integer::intValue)
            .toArray();

    int[] sortedVisibilities =
        Arrays.stream(locationVisibility)
            .boxed()
            .sorted(Comparator.reverseOrder())
            .mapToInt(Integer::intValue)
            .toArray();

    return IntStream.range(0, Math.min(sortedPotentials.length, sortedVisibilities.length))
            .map(i -> sortedPotentials[i] * sortedVisibilities[i])
            .sum()
        / 100;
  }
}
