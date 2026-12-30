import java.math.BigInteger;
import java.util.Arrays;
import java.util.Comparator;

public class UnNestable {
  public int maxCount(int a, int p, int n) {
    ValueGenerator valueGenerator = new ValueGenerator(a, p);

    Dimension[] dimensions = new Dimension[n];
    for (int i = 0; i < dimensions.length; ++i) {
      int value1 = valueGenerator.generateNext();
      int value2 = valueGenerator.generateNext();

      dimensions[i] = new Dimension(Math.min(value1, value2), Math.max(value1, value2));
    }

    Arrays.sort(dimensions, Comparator.comparing(Dimension::x));

    int[] dp = new int[n];
    for (int i = 0; i < dp.length; ++i) {
      dp[i] = 1;
      for (int j = 0; j < i; ++j) {
        if (!(dimensions[i].x > dimensions[j].x && dimensions[i].y > dimensions[j].y)) {
          dp[i] = Math.max(dp[i], dp[j] + 1);
        }
      }
    }

    return Arrays.stream(dp).max().getAsInt();
  }

  record Dimension(int x, int y) {}

  class ValueGenerator {
    int a;
    ModInt modInt;
    int value = 1;

    ValueGenerator(int a, int p) {
      this.a = a;
      modInt = new ModInt(p);
    }

    int generateNext() {
      value = modInt.multiplyMod(value, a);

      return value;
    }
  }

  class ModInt {
    int modulus;

    ModInt(int modulus) {
      this.modulus = modulus;
    }

    int mod(long x) {
      return Math.floorMod(x, modulus);
    }

    int modInv(int x) {
      return BigInteger.valueOf(x).modInverse(BigInteger.valueOf(modulus)).intValue();
    }

    int addMod(int x, int y) {
      return mod(x + y);
    }

    int multiplyMod(int x, int y) {
      return mod((long) x * y);
    }

    int divideMod(int x, int y) {
      return multiplyMod(x, modInv(y));
    }

    int powMod(int base, long exponent) {
      if (exponent == 0) {
        return 1;
      }

      return multiplyMod(
          (exponent % 2 == 0) ? 1 : base, powMod(multiplyMod(base, base), exponent / 2));
    }
  }
}
