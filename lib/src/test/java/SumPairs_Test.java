import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class SumPairs_Test {
  record Input(int[] values, int result) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new int[] {2, 3}, 5), new Output(1)),
            Arguments.of(new Input(new int[] {2, 3}, 10), new Output(0)),
            Arguments.of(new Input(new int[] {2, 4, 5, 1}, 6), new Output(2)),
            Arguments.of(new Input(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 11), new Output(5)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new SumPairs().howMany(input.values, input.result));
        });
  }
}