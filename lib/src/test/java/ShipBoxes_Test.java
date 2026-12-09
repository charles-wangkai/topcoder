import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class ShipBoxes_Test {
  record Input(int[] box1, int[] box2) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new int[] {1, 4, 9}, new int[] {1, 4, 9}), new Output(140)),
            Arguments.of(new Input(new int[] {1, 1, 1}, new int[] {1, 1, 1}), new Output(12)),
            Arguments.of(
                new Input(new int[] {1, 9000, 9000}, new int[] {40, 40, 40}),
                new Output(164214000)),
            Arguments.of(
                new Input(new int[] {6570, 6076, 5880}, new int[] {7595, 3, 1835}),
                new Output(324635290)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new ShipBoxes().bestCost(input.box1, input.box2));
        });
  }
}