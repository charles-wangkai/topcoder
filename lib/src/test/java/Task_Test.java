import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Task_Test {
  record Input(int[] task1, int[] task2) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new int[] {5, 2, 9}, new int[] {1, 1}), new Output(9)),
            Arguments.of(new Input(new int[] {5, 2, 3}, new int[] {5, 2}), new Output(9)),
            Arguments.of(new Input(new int[] {10, 20, 40}, new int[] {1}), new Output(40)),
            Arguments.of(new Input(new int[] {5, 2}, new int[] {5, 2}), new Output(7)),
            Arguments.of(new Input(new int[] {5, 5}, new int[] {2, 2}), new Output(7)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Task().fastest(input.task1, input.task2));
        });
  }
}