import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Exponents {
  int minMultiplyCount;

  public int fastest(int power) {
    if (power == 1) {
      return 0;
    }

    minMultiplyCount = Integer.MAX_VALUE;

    List<Integer> exponents = new ArrayList<>();
    exponents.add(1);

    search(power, exponents);

    return minMultiplyCount;
  }

  void search(int power, List<Integer> exponents) {
    if (exponents.getLast() == power) {
      minMultiplyCount = exponents.size() - 1;

      return;
    }
    if (exponents.size() - 1 == minMultiplyCount) {
      return;
    }

    Set<Integer> seen = new HashSet<>();
    for (int i = exponents.size() - 1; i >= 0; --i) {
      for (int j = i; j >= 0; --j) {
        int nextExponent = exponents.get(i) + exponents.get(j);
        if (nextExponent <= power
            && nextExponent > exponents.getLast()
            && !seen.contains(nextExponent)) {
          seen.add(nextExponent);

          exponents.add(nextExponent);
          search(power, exponents);
          exponents.removeLast();

          if (exponents.size() - 1 >= minMultiplyCount) {
            return;
          }
        }
      }
    }
  }
}
