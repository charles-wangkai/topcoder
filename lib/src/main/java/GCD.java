public class GCD {
  public int gcd(int a, int b) {
    return (b == 0) ? Math.abs(a) : gcd(b, a % b);
  }
}
