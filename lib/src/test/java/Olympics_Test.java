import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Olympics_Test {
  record Input(int[] scores) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new int[] {3, 2, 4, 5, 9, 8, 6}), new Output(26)),
            Arguments.of(new Input(new int[] {1, 1, 1, 1, 10, 10, 10, 10}), new Output(33)),
            Arguments.of(
                new Input(new int[] {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 10}),
                new Output(0)),
            Arguments.of(
                new Input(new int[] {1, 4, 1, 9, 3, 3, 9, 7, 9, 3, 8, 4, 9, 5, 8, 9, 1, 1, 3, 2}),
                new Output(89)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Olympics().getScore(input.scores));
        });
  }
}