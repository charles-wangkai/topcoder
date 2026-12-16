import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Exchange_Test {
  record Input(int[] johnCoins, int[] maryCoins, int debt) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new int[] {1, 1, 1, 10, 10, 50}, new int[] {1, 1, 25}, 23),
                new Output(4)),
            Arguments.of(
                new Input(new int[] {1, 5, 10, 25, 50}, new int[] {1, 5, 10, 25, 50}, 8),
                new Output(-1)),
            Arguments.of(
                new Input(
                    new int[] {1, 5, 1, 10, 25, 25, 10, 50, 25, 25},
                    new int[] {50, 25, 5, 5, 1, 1, 1, 50, 25},
                    138),
                new Output(8)),
            Arguments.of(
                new Input(
                    new int[] {
                      50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50,
                      50, 50, 50, 50, 50
                    },
                    new int[] {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
                    1188),
                new Output(36)),
            Arguments.of(
                new Input(
                    new int[] {
                      5, 5, 5, 5, 5, 5, 5, 10, 10, 10, 10, 10, 10, 10, 10, 25, 25, 25, 25, 50, 50,
                      50, 50, 50, 50, 50
                    },
                    new int[] {
                      1, 1, 1, 1, 1, 1, 5, 5, 5, 10, 10, 10, 10, 10, 25, 25, 25, 25, 50, 50, 50, 50
                    },
                    482),
                new Output(18)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(
              output.result, new Exchange().min(input.johnCoins, input.maryCoins, input.debt));
        });
  }
}