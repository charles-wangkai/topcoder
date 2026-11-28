import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class TwentyOne_Test {
  record Input(int lastNumber, int[] skillLevels) {}

  record Output(int[] result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(17, new int[] {1, 0, 0}), new Output(new int[] {18, 19})),
            Arguments.of(new Input(16, new int[] {1, 0, 1}), new Output(new int[] {17, 18, 19})),
            Arguments.of(new Input(1, new int[] {1, 1, 0, 0, 1}), new Output(new int[] {2})),
            Arguments.of(new Input(18, new int[] {1, 0}), new Output(new int[] {19, 20})),
            Arguments.of(
                new Input(3, new int[] {1, 1, 1, 1, 1, 1, 1, 1, 1, 0}), new Output(new int[] {4})),
            Arguments.of(
                new Input(2, new int[] {1, 0, 0, 1, 1, 1}), new Output(new int[] {3, 4, 5})),
            Arguments.of(new Input(15, new int[] {1, 0, 1, 0, 0}), new Output(new int[] {16, 17})));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertArrayEquals(
              output.result, new TwentyOne().getBestOption(input.lastNumber, input.skillLevels));
        });
  }
}