import java.util.Arrays;

public class Register {
  public int compute(String input) {
    String[] amounts =
        Arrays.stream(input.split("[=+]")).filter(s -> !s.isEmpty()).toArray(String[]::new);
    if (amounts.length == 0 || !"%s=".formatted(String.join("+", amounts)).equals(input)) {
      return -1;
    }

    return Arrays.stream(amounts).mapToInt(Integer::parseInt).sum();
  }
}
