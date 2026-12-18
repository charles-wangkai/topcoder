import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class AmbiguousDates_Test {
  record Input(int[] date) {}

  record Output(int[] result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new int[] {3, 8, 5}), new Output(new int[] {5, 8, 3})),
            Arguments.of(new Input(new int[] {6, 4, 31}), new Output(new int[] {4, 6, 31})),
            Arguments.of(new Input(new int[] {12, 31, 99}), new Output(new int[] {12, 31, 99})),
            Arguments.of(new Input(new int[] {29, 56, 2}), new Output(new int[] {2, 29, 56})));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertArrayEquals(output.result, new AmbiguousDates().earliestDate(input.date));
        });
  }
}