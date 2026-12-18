import java.util.regex.Pattern;

public class StringChecker {
  public String isNumber(String num) {
    if (num.chars().anyMatch(c -> "0123456789eE.+-".indexOf(c) == -1)) {
      return "INVALID CHARACTERS";
    }
    if (num.chars().filter(c -> c == '.').count() > 1) {
      return "MULTIPLE DECIMAL POINTS";
    }
    if (num.chars().filter(c -> c == 'e' || c == 'E').count() > 1) {
      return "INVALID EXPONENT";
    }
    if (Pattern.compile("(?<![eE])\\+").matcher(num).find()
        || Pattern.compile("[^eE]-").matcher(num).find()) {
      return "INVALID SIGN";
    }

    return num.matches("(-?\\d+\\.?\\d*|-?\\d*\\.?\\d+)([eE][+-]?\\d+)?") ? "" : "INVALID";
  }
}
