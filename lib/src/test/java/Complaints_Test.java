import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Complaints_Test {
  record Input(int[] line) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new int[] {1000, 800, 900, 1400}), new Output(4)),
            Arguments.of(new Input(new int[] {1, 2, 3, 4, 5}), new Output(10)),
            Arguments.of(new Input(new int[] {10, 9, 8, 7, 6, 5}), new Output(0)),
            Arguments.of(new Input(new int[] {0, 0, 0, 0, 4000, 4000, 4000, 4000}), new Output(16)),
            Arguments.of(new Input(new int[] {1000, 0, 4000, 2000}), new Output(4)),
            Arguments.of(new Input(new int[] {0}), new Output(0)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Complaints().howMany(input.line));
        });
  }
}