import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class MovinAround_Test {
  record Input(String[] moves, int xinit, int yinit) {}

  record Output(double result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new String[] {"Move Forward"}, 0, 0), new Output(1.0)),
            Arguments.of(
                new Input(new String[] {"Move Forward", "Turn Right", "Move Forward"}, 0, 0),
                new Output(1.4142135623730951)),
            Arguments.of(
                new Input(
                    new String[] {"Move Forward", "Turn Right", "Turn Right", "Move Forward"},
                    10,
                    10),
                new Output(1.0)),
            Arguments.of(
                new Input(
                    new String[] {
                      "Move Forward",
                      "Turn Right",
                      "Move Forward",
                      "Move Forward",
                      "Turn Right",
                      "Move Forward",
                      "Move Forward",
                      "Move Forward",
                      "Move Forward",
                      "Turn Right"
                    },
                    99,
                    44),
                new Output(3.605551275463989)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(
              output.result, new MovinAround().distance(input.moves, input.xinit, input.yinit));
        });
  }
}