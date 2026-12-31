import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class TopoView_Test {
  record Input(String[] topo, int x, int y, String direction) {}

  record Output(int[] result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new String[] {"ABCD", "CBDF", "ACGE", "BEDB"}, 0, 1, "South"),
                new Output(new int[] {0, 3})),
            Arguments.of(
                new Input(new String[] {"ABCD", "CBDF", "ACGE", "BEDB"}, 1, 1, "South"),
                new Output(new int[] {1, 3})),
            Arguments.of(
                new Input(new String[] {"ABCD", "CBDF", "ACGE", "BEDB"}, 1, 1, "East"),
                new Output(new int[] {3, 1})),
            Arguments.of(
                new Input(new String[] {"ABDD", "CBGF", "ACDE", "BECB"}, 2, 2, "North"),
                new Output(new int[] {2, 1})),
            Arguments.of(
                new Input(new String[] {"ABBBBB"}, 5, 0, "West"), new Output(new int[] {1, 0})),
            Arguments.of(
                new Input(new String[] {"CBAA"}, 0, 0, "East"), new Output(new int[] {3, 0})));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertArrayEquals(
              output.result, new TopoView().getPeak(input.topo, input.x, input.y, input.direction));
        });
  }
}