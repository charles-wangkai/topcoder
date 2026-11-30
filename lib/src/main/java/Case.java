public class Case {
  public String recover(String text) {
    char[] result = text.toCharArray();
    for (int i = 0; i < result.length; ++i) {
      result[i] =
          (i != text.length() - 1 && isShifted(text.charAt(i + 1)))
              ? shift(text.charAt(i))
              : unshift(text.charAt(i));
    }
    for (int i = 0; i < result.length; ++i) {
      if (result[i] == ';') {
        result[i] = ' ';
      }
    }

    return String.valueOf(result);
  }

  boolean isShifted(char c) {
    return (c >= 'A' && c <= 'Z') || c == ':' || c == '<' || c == '>';
  }

  char shift(char c) {
    if (c == ',') {
      return '<';
    }
    if (c == '.') {
      return '>';
    }
    if (c == ';') {
      return ';';
    }

    return Character.toUpperCase(c);
  }

  char unshift(char c) {
    if (!isShifted(c)) {
      return c;
    }

    if (c == '<') {
      return ',';
    }
    if (c == '>') {
      return '.';
    }
    if (c == ':') {
      return ';';
    }

    return Character.toLowerCase(c);
  }
}
