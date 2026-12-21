public class SumPairs {
  public int howMany(int[] values, int result) {
    int count = 0;
    for (int i = 0; i < values.length; ++i) {
      for (int j = i + 1; j < values.length; ++j) {
        if (values[i] + values[j] == result) {
          ++count;
        }
      }
    }

    return count;
  }
}
