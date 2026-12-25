import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Morph_Test {
  record Input(int[] x, int[] y, int[] newx, int[] newy, int px, int py) {}

  record Output(double result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(
                    new int[] {0, 0, 4},
                    new int[] {0, 3, 0},
                    new int[] {3, 3, 7},
                    new int[] {1, 4, 1},
                    2,
                    0),
                new Output(6.0)),
            Arguments.of(
                new Input(
                    new int[] {0, 0, 4},
                    new int[] {0, 3, 0},
                    new int[] {3, 7, 3},
                    new int[] {1, 1, 4},
                    2,
                    0),
                new Output(5.5)),
            Arguments.of(
                new Input(
                    new int[] {0, 0, 4},
                    new int[] {0, 3, 0},
                    new int[] {3, 7, 3},
                    new int[] {1, 1, 4},
                    4,
                    0),
                new Output(7.0)));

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
              new Morph().coordSum(input.x, input.y, input.newx, input.newy, input.px, input.py),
              Math.max(1, Math.abs(output.result)) * 1e-9);
        });
  }
}