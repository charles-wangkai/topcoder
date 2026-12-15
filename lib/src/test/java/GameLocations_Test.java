import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class GameLocations_Test {
  record Input(int[] machinePotential, int[] locationVisibility) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new int[] {10, 20, 30}, new int[] {100}), new Output(30)),
            Arguments.of(
                new Input(new int[] {100, 80, 100, 80}, new int[] {100, 50, 25}), new Output(170)),
            Arguments.of(new Input(new int[] {100, 200}, new int[] {50, 10, 5}), new Output(110)),
            Arguments.of(
                new Input(new int[] {800, 500, 200, 300, 400}, new int[] {57, 34, 92, 86}),
                new Output(1496)),
            Arguments.of(new Input(new int[] {1000, 1000, 1000}, new int[] {0}), new Output(0)));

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
              new GameLocations()
                  .maximizeProfits(input.machinePotential, input.locationVisibility));
        });
  }
}