import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Sequences_Test {
  record Input(int[] sequence) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new int[] {100, 3, 2, 4, 1}), new Output(4)),
            Arguments.of(new Input(new int[] {25, 10, 1, 5}), new Output(3)),
            Arguments.of(new Input(new int[] {1, 1, 1, 1, 2}), new Output(4)),
            Arguments.of(new Input(new int[] {-1, -1, -1, 1, 1, 1, 1}), new Output(7)),
            Arguments.of(new Input(new int[] {1, 1, 1, -1, 1, 1}), new Output(6)),
            Arguments.of(new Input(new int[] {-3, 9, 81, 6561}), new Output(4)),
            Arguments.of(new Input(new int[] {0, 1, 1, 1, 1}), new Output(4)),
            Arguments.of(
                new Input(new int[] {900000000, 1000000000, 810000000, 729000000}), new Output(4)),
            Arguments.of(new Input(new int[] {0, 0, 0, 0, 0}), new Output(5)),
            Arguments.of(new Input(new int[] {1, 500000000, -371654656}), new Output(2)),
            Arguments.of(new Input(new int[] {9, 6, 4}), new Output(3)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Sequences().size(input.sequence));
        });
  }
}