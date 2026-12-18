import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class SetFunctions_Test {
  record Input(int[] set1, int[] set2, String op) {}

  record Output(int[] result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new int[] {1, 2, 3, 4, 5}, new int[] {3, 4, 5, 6, 7}, "UNION"),
                new Output(new int[] {1, 2, 3, 4, 5, 6, 7})),
            Arguments.of(
                new Input(new int[] {1, 2, 3, 4, 5}, new int[] {3, 4, 5, 6, 7}, "SYMDIFF"),
                new Output(new int[] {1, 2, 6, 7})),
            Arguments.of(
                new Input(new int[] {1, 2, 3, 4, 5}, new int[] {3, 4, 5, 6, 7}, "INTERSECTION"),
                new Output(new int[] {3, 4, 5})),
            Arguments.of(
                new Input(new int[] {1, 2, 3, 4, 5}, new int[] {3, 4, 5, 6, 7}, "MINUS"),
                new Output(new int[] {1, 2})),
            Arguments.of(
                new Input(new int[] {}, new int[] {1, 2, 3}, "UNION"),
                new Output(new int[] {1, 2, 3})),
            Arguments.of(
                new Input(new int[] {1, 2, 3}, new int[] {4, 5, 6}, "INTERSECTION"),
                new Output(new int[] {})),
            Arguments.of(
                new Input(new int[] {1, 2, 3}, new int[] {1, 2, 3}, "SYMDIFF"),
                new Output(new int[] {})));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertArrayEquals(
              output.result, new SetFunctions().operate(input.set1, input.set2, input.op));
        });
  }
}