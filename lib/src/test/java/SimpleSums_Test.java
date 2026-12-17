import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class SimpleSums_Test {
  record Input(int n) {}

  record Output(int[] result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(3), new Output(new int[] {6, 14, 36})),
            Arguments.of(new Input(1), new Output(new int[] {1, 1, 1})),
            Arguments.of(new Input(100), new Output(new int[] {5050, 338350, 25502500})),
            Arguments.of(new Input(10), new Output(new int[] {55, 385, 3025})));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertArrayEquals(output.result, new SimpleSums().compute(input.n));
        });
  }
}