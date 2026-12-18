public class IntRange {
  public int largest(int n, String type) {
    return (1 << (n - (type.equals("signed") ? 1 : 0))) - 1;
  }
}
