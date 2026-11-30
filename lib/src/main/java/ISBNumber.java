import java.util.stream.IntStream;

public class ISBNumber {
  public char checkDigit(String num) {
    int[] digits = num.replace("-", "").chars().map(c -> c - '0').toArray();

    int checkDigit =
        Math.floorMod(-IntStream.range(0, digits.length).map(i -> (10 - i) * digits[i]).sum(), 11);

    return (checkDigit == 10) ? 'X' : ((char) (checkDigit + '0'));
  }
}
