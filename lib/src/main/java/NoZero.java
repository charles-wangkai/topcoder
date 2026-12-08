import java.util.stream.IntStream;

public class NoZero {
  static final int VALUE_LIMIT = 999_999_999;
  static final int K_LIMIT = 800_000_000;

  public int subtract(int big, int small) {
    assert valueAt(K_LIMIT) >= VALUE_LIMIT;

    return valueAt(findK(big) - findK(small));
  }

  int valueAt(int k) {
    int length = 1;
    while (k > pow(9, length)) {
      k -= pow(9, length);
      ++length;
    }

    int result = 0;
    int rest = k - 1;
    int factor = 1;
    for (int i = 0; i < length; ++i) {
      result += factor * (rest % 9 + 1);
      rest /= 9;
      factor *= 10;
    }

    return result;
  }

  int findK(int value) {
    int result = -1;
    int lower = 1;
    int upper = K_LIMIT;
    while (lower <= upper) {
      int middle = (lower + upper) / 2;
      if (valueAt(middle) >= value) {
        result = middle;
        upper = middle - 1;
      } else {
        lower = middle + 1;
      }
    }

    return result;
  }

  int pow(int base, int exponent) {
    return IntStream.range(0, exponent).reduce(1, (acc, x) -> acc * base);
  }
}
