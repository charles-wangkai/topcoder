public class Zeroless {
  public String convert(int n) {
    StringBuilder sb = new StringBuilder();
    while (n != 0) {
      int digit = (n % 2 == 1) ? 1 : 2;
      sb.append(digit);
      n = (n - digit) / 2;
    }

    return sb.reverse().toString();
  }
}
