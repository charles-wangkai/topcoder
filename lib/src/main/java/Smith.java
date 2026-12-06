import java.util.ArrayList;
import java.util.List;

public class Smith {
  public int count(int num) {
    int[] minPrimeFactors = buildMinPrimeFactors(num);

    int result = 0;
    for (int i = 2; i < num; ++i) {
      int digitTotal = 0;
      List<Integer> primeFactors = buildPrimeFactors(minPrimeFactors, i);
      for (int primeFactor : primeFactors) {
        digitTotal += computeDigitSum(primeFactor);
      }

      if (primeFactors.size() != 1 && digitTotal == computeDigitSum(i)) {
        ++result;
      }
    }

    return result;
  }

  int computeDigitSum(int x) {
    int result = 0;
    while (x != 0) {
      result += x % 10;
      x /= 10;
    }

    return result;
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
