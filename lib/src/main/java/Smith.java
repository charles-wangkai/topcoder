import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class Smith {
  public int count(int num) {
    int[] minPrimeFactors = buildMinPrimeFactors(num);

    return (int)
        IntStream.range(2, num)
            .filter(x ->
                minPrimeFactors[x] != x
                    && buildPrimeFactors(minPrimeFactors, x).stream()
                            .mapToInt(this::computeDigitNum)
                            .sum()
                        == computeDigitNum(x))
            .count();
  }

  int computeDigitNum(int x) {
    return String.valueOf(x).chars().map(c -> c - '0').sum();
  }

  int[] buildMinPrimeFactors(int limit) {
    int[] minPrimeFactors = new int[limit];
    for (int i = 2; i < minPrimeFactors.length; ++i) {
      if (minPrimeFactors[i] == 0) {
        for (int j = i; j < minPrimeFactors.length; j += i) {
          if (minPrimeFactors[j] == 0) {
            minPrimeFactors[j] = i;
          }
        }
      }
    }

    return minPrimeFactors;
  }

  List<Integer> buildPrimeFactors(int[] minPrimeFactors, int x) {
    List<Integer> result = new ArrayList<>();
    while (x != 1) {
      result.add(minPrimeFactors[x]);
      x /= minPrimeFactors[x];
    }

    return result;
  }
}
