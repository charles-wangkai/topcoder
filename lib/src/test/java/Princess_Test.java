import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Princess_Test {
  record Input(int[] suitors, int skip) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new int[] {1}, 0), new Output(1)),
            Arguments.of(new Input(new int[] {1, 2, 3, 4, 5}, 2), new Output(3)),
            Arguments.of(new Input(new int[] {6, 5, 4, 3, 2, 1}, 2), new Output(6)),
            Arguments.of(new Input(new int[] {1, 5, 4, 3, 2, 7, 1, 2, 0}, 3), new Output(6)),
            Arguments.of(new Input(new int[] {1, 5, 4, 3, 2, 7, 1, 2, 0}, 5), new Output(6)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Princess().husband(input.suitors, input.skip));
        });
  }
}