import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class CircuitBreakers_Test {
  record Input(int[] outlets, int[] equipment) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new int[] {10, 10, 10, 10, 10}, new int[] {5, 5, 5, 5, 5, 5, 5, 5, 5, 5}),
                new Output(50)),
            Arguments.of(
                new Input(new int[] {10, 10, 10, 10, 10}, new int[] {5, 5, 5, 5, 5, 5, 5, 5, 5, 6}),
                new Output(-1)),
            Arguments.of(
                new Input(new int[] {10, 9, 8, 7, 6}, new int[] {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}),
                new Output(10)),
            Arguments.of(
                new Input(
                    new int[] {26, 24, 30, 10, 46},
                    new int[] {13, 17, 13, 12, 12, 23, 23, 6, 6, 1}),
                new Output(126)),
            Arguments.of(
                new Input(new int[] {50, 40, 30, 20, 5}, new int[] {10, 9, 8, 7, 6, 5, 4, 3, 2, 1}),
                new Output(55)),
            Arguments.of(
                new Input(new int[] {5, 5, 5, 5, 5}, new int[] {1, 1, 1, 1, 1, 1, 1, 1, 1, 6}),
                new Output(-1)),
            Arguments.of(
                new Input(new int[] {5, 5, 5, 5, 5}, new int[] {3, 4, 3, 4, 3, 4, 1, 1, 1, 1}),
                new Output(-1)),
            Arguments.of(
                new Input(new int[] {5, 5, 5, 5, 6}, new int[] {3, 4, 3, 4, 3, 4, 2, 1, 1, 1}),
                new Output(26)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(
              output.result, new CircuitBreakers().optimalAmperage(input.outlets, input.equipment));
        });
  }
}