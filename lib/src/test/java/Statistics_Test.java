import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Statistics_Test {
  record Input(int[] numbers) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new int[] {1, 5, 7, 8, 3}), new Output(7)),
            Arguments.of(new Input(new int[] {1, 2, 3, 2, 1}), new Output(2)),
            Arguments.of(new Input(new int[] {1000, -1000, 0}), new Output(2000)),
            Arguments.of(new Input(new int[] {-1000000, 1000000}), new Output(2000000)),
            Arguments.of(new Input(new int[] {45, 45, 45, 45, 45}), new Output(0)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Statistics().getRange(input.numbers));
        });
  }
}