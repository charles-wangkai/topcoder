// https://oeis.org/A000272

public class STcount {
  public long stCount(int size) {
    long result = 1;
    for (int i = 0; i < size - 2; ++i) {
      result *= size;
    }

    return result;
  }
}
