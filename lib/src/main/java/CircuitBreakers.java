import java.util.stream.IntStream;

public class CircuitBreakers {
  public int optimalAmperage(int[] outlets, int[] equipment) {
    int minPotential = search(outlets, equipment, new int[equipment.length], 0);

    return (minPotential == Integer.MAX_VALUE) ? -1 : minPotential;
  }

  int search(int[] outlets, int[] equipment, int[] outletIndices, int depth) {
    if (depth == outletIndices.length) {
      int[] sums = new int[outlets.length];
      for (int i = 0; i < equipment.length; ++i) {
        sums[outletIndices[i]] += equipment[i];
      }

      return IntStream.range(0, sums.length).allMatch(i -> sums[i] <= outlets[i])
          ? IntStream.range(0, sums.length).filter(i -> sums[i] != 0).map(i -> outlets[i]).sum()
          : Integer.MAX_VALUE;
    }

    int result = Integer.MAX_VALUE;
    for (int i = 0; i < outlets.length; ++i) {
      outletIndices[depth] = i;
      result = Math.min(result, search(outlets, equipment, outletIndices, depth + 1));
    }

    return result;
  }
}
