public class CircuitBreakers {
  public int optimalAmperage(int[] outlets, int[] equipment) {
    int minPotential = search(outlets, equipment, new int[outlets.length], 0, 0);

    return (minPotential == Integer.MAX_VALUE) ? -1 : minPotential;
  }

  int search(int[] outlets, int[] equipment, int[] sums, int potential, int depth) {
    if (depth == equipment.length) {
      return potential;
    }

    int result = Integer.MAX_VALUE;
    for (int i = 0; i < outlets.length; ++i) {
      int nextPotential = potential + ((sums[i] == 0) ? outlets[i] : 0);
      sums[i] += equipment[depth];

      if (sums[i] <= outlets[i]) {
        result = Math.min(result, search(outlets, equipment, sums, nextPotential, depth + 1));
      }

      sums[i] -= equipment[depth];
    }

    return result;
  }
}
