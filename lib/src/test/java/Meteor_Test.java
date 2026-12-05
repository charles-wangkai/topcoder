import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Meteor_Test {
  record Input(int[] xCoor, int[] yCoor, int radius) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(
                    new int[] {1, 26, 2, 25, 3, 24, 4, 23, 5, 22, 6, 21, 7, 20, 8, 19, 9, 18},
                    new int[] {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
                    2),
                new Output(8)),
            Arguments.of(
                new Input(new int[] {0, 0, 2, 2}, new int[] {0, 2, 0, 2}, 2), new Output(2)),
            Arguments.of(
                new Input(new int[] {0, 0, 0, 0}, new int[] {0, 0, 0, 0}, 3), new Output(2)),
            Arguments.of(
                new Input(
                    new int[] {0, 1, 2, 3, 0, 1, 2, 3, 0, 1, 2, 3, 0, 1, 2, 3, 0, 1},
                    new int[] {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4},
                    1),
                new Output(10)),
            Arguments.of(
                new Input(
                    new int[] {
                      89, 86, 50, 50, 21, 31, 98, 44, 2, 55, 39, 76, 15, 42, 18, 1, 91, 69
                    },
                    new int[] {
                      64, 75, 33, 20, 93, 37, 49, 100, 62, 40, 60, 1, 93, 52, 3, 47, 20, 94
                    },
                    25),
                new Output(11)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Meteor().numHits(input.xCoor, input.yCoor, input.radius));
        });
  }
}