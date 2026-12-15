import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Boats_Test {
  record Input(String[] enemies, int[] weights, int maxWeight) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new String[] {"1 3", "0 2", "1 3", "0 2"}, new int[] {1, 1, 1, 1}, 10),
                new Output(5)),
            Arguments.of(
                new Input(
                    new String[] {"1 3", "4 2", "", "0 1 4", "3"}, new int[] {20, 4, 12, 8, 9}, 30),
                new Output(9)),
            Arguments.of(
                new Input(
                    new String[] {"1 3", "4 2", "", "0 1 4", "3"}, new int[] {20, 4, 12, 8, 9}, 50),
                new Output(7)),
            Arguments.of(
                new Input(
                    new String[] {"", "", "", "", "", "", "", "", "", "", "", "", "", "", "", ""},
                    new int[] {10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10},
                    70),
                new Output(5)),
            Arguments.of(
                new Input(new String[] {"", "", "", ""}, new int[] {1, 1, 1, 10}, 9),
                new Output(-1)));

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
              new Boats().minCrossings(input.enemies, input.weights, input.maxWeight));
        });
  }
}