import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class LeanTo_Test {
  record Input(int extHt, int livingWidth, int storageRoof) {}

  record Output(String result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(36, 10, 13), new Output("12.0000")),
            Arguments.of(new Input(30000, 1, 30000), new Output("29975.3480")),
            Arguments.of(new Input(1, 30000, 1), new Output(".0000")),
            Arguments.of(new Input(1000, 747, 5), new Output("4.0000")),
            Arguments.of(new Input(6675, 18091, 18310), new Output("3329.5234")));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(
              output.result,
              new LeanTo().height(input.extHt, input.livingWidth, input.storageRoof));
        });
  }
}