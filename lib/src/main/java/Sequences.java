import java.util.HashMap;
import java.util.Map;

public class Sequences {
  public int size(int[] sequence) {
    int result = -1;
    for (int i = 0; i < sequence.length; ++i) {
      for (int j = 0; j < sequence.length; ++j) {
        if (j != i) {
          for (Pattern pattern :
              new Pattern[] {
                Pattern1.create(sequence[i], sequence[j]),
                Pattern2.create(sequence[i], sequence[j]),
                Pattern3.create(sequence[i], sequence[j])
              }) {
            if (pattern != null) {
              result = Math.max(result, computeMaxSize(sequence, sequence[i], pattern));
            }
          }
        }
      }
    }

    return result;
  }

  int computeMaxSize(int[] sequence, int first, Pattern pattern) {
    Map<Integer, Integer> valueToRest = new HashMap<>();
    for (int value : sequence) {
      valueToRest.put(value, valueToRest.getOrDefault(value, 0) + 1);
    }

    int result = 0;
    Integer value = first;
    while (value != null && valueToRest.getOrDefault(value, 0) != 0) {
      ++result;
      valueToRest.put(value, valueToRest.get(value) - 1);

      value = pattern.getNext(value);
    }

    return result;
  }

  abstract static class Pattern {
    abstract Integer getNext(int current);

    boolean isInIntRange(long x) {
      return x >= Integer.MIN_VALUE && x <= Integer.MAX_VALUE;
    }
  }

  static class Pattern1 extends Pattern {
    int numer;
    int denom;

    Pattern1(int numer, int denom) {
      this.numer = numer;
      this.denom = denom;
    }

    static Pattern1 create(int value1, int value2) {
      if (value1 == 0) {
        return new Pattern1(1, 1);
      }
      if (value2 == 0) {
        return null;
      }

      int g = gcd(value1, value2);

      return new Pattern1(value2 / g, value1 / g);
    }

    @Override
    Integer getNext(int current) {
      long product = (long) current * numer;
      if (product % denom != 0) {
        return null;
      }

      long next = product / denom;

      return isInIntRange(next) ? (int) next : null;
    }

    static int gcd(int x, int y) {
      return (y == 0) ? x : gcd(y, x % y);
    }
  }

  static class Pattern2 extends Pattern {
    int k;

    Pattern2(int k) {
      this.k = k;
    }

    static Pattern2 create(int value1, int value2) {
      int k = value2 - value1;
      if (k == 0) {
        return null;
      }

      return new Pattern2(k);
    }

    @Override
    Integer getNext(int current) {
      long next = (long) current + k;

      return isInIntRange(next) ? (int) next : null;
    }
  }

  static class Pattern3 extends Pattern {
    int k;

    Pattern3(int k) {
      this.k = k;
    }

    static Pattern3 create(int value1, int value2) {
      if (value1 == value2) {
        return new Pattern3(1);
      }
      if (value1 == 0 || value1 == 1) {
        return null;
      }
      if (value1 == -1) {
        if (value2 == 1) {
          return new Pattern3(2);
        }

        return null;
      }

      int k = 0;
      long power = 1;
      while (Math.abs(power) <= Math.abs(value2)) {
        if (power == value2) {
          if (k == 0) {
            return null;
          }

          return new Pattern3(k);
        }

        power *= value1;
        ++k;
      }

      return null;
    }

    @Override
    Integer getNext(int current) {
      long next = 1;
      for (int i = 0; i < k; ++i) {
        next *= current;
        if (!isInIntRange(next)) {
          return null;
        }
      }

      return (int) next;
    }
  }
}
