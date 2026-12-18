import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Serializer_Test {
  record Input(String[] array) {}

  record Output(String result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new String[] {"task=order", "pid=33"}),
                new Output("{\"task=order\",\"pid=33\"}")),
            Arguments.of(
                new Input(new String[] {"single quotes (') are allowed", "double quotes are not"}),
                new Output("{\"single quotes (') are allowed\",\"double quotes are not\"}")),
            Arguments.of(
                new Input(new String[] {"45A", "43B", "C41", "EE", "F41", "2520", "9D8"}),
                new Output("{\"45A\",\"43B\",\"C41\",\"EE\",\"F41\",\"2520\",\"9D8\"}")));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Serializer().serializeStringArray(input.array));
        });
  }
}