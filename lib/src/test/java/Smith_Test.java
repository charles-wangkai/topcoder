import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Smith_Test {
  record Input(int num) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(4), new Output(0)),
            Arguments.of(new Input(23), new Output(2)),
            Arguments.of(new Input(100), new Output(6)));

    List<Arguments> performances = List.of(Arguments.of(new Input(5000000), null));

    return Stream.of(examples, performances).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          int actual = new Smith().count(input.num);

          if (output != null) {
            assertEquals(output.result, actual);
          }
        });
  }
}