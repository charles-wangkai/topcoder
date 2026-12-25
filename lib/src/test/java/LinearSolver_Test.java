import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class LinearSolver_Test {
  record Input(String[] equations) {}

  record Output(String[] result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new String[] {"1x+1y=1"}), new Output(new String[] {"0 1", "1 0"})),
            Arguments.of(
                new Input(new String[] {"3x+0y=9", "0x+3y=9", "1x+1y=6"}),
                new Output(new String[] {"3 3"})),
            Arguments.of(
                new Input(new String[] {"1x+1y=6", "2x+2y=12", "3x+3y=18", "1x+2y=7"}),
                new Output(new String[] {"5 1"})),
            Arguments.of(
                new Input(new String[] {"1x+1y=6", "2x+2y=12", "3x+3y=18"}),
                new Output(new String[] {"0 6", "1 5", "2 4", "3 3", "4 2", "5 1", "6 0"})),
            Arguments.of(new Input(new String[] {"251x+0y=1000"}), new Output(new String[] {})),
            Arguments.of(new Input(new String[] {"1x+1y=101"}), new Output(new String[] {})));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertArrayEquals(output.result, new LinearSolver().solve(input.equations));
        });
  }
}