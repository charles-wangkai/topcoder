import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Color_Test {
  record Input(int N, int[] sequence) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(10, new int[] {1}), new Output(2)),
            Arguments.of(new Input(10, new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9}), new Output(10)),
            Arguments.of(new Input(10, new int[] {3, 1}), new Output(2)),
            Arguments.of(new Input(8, new int[] {1, 2}), new Output(3)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Color().min(input.N, input.sequence));
        });
  }
}