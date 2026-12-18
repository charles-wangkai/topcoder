import java.util.Arrays;
import java.util.stream.Collectors;

public class Serializer {
  public String serializeStringArray(String[] array) {
    return "{%s}"
        .formatted(
            Arrays.stream(array).map(s -> "\"%s\"".formatted(s)).collect(Collectors.joining(",")));
  }
}
