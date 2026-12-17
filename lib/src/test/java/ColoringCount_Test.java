import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class ColoringCount_Test {
  record Input(String[] input) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new String[] {"...#...", "...#...", "#######", "...#...", "###...#"}),
                new Output(4)),
            Arguments.of(new Input(new String[] {"#"}), new Output(0)),
            Arguments.of(new Input(new String[] {"."}), new Output(1)),
            Arguments.of(
                new Input(
                    new String[] {
                      "....................",
                      "....................",
                      "....................",
                      "....................",
                      "....................",
                      "....................",
                      "....................",
                      "....................",
                      "....................",
                      "....................",
                      "....................",
                      "....................",
                      "....................",
                      "....................",
                      "....................",
                      "....................",
                      "....................",
                      "....................",
                      "....................",
                      "...................."
                    }),
                new Output(1)),
            Arguments.of(
                new Input(
                    new String[] {
                      ".#.#.#.#.#.#.#.#.#.#",
                      "#.#.#.#.#.#.#.#.#.#.",
                      ".#.#.#.#.#.#.#.#.#.#",
                      "#.#.#.#.#.#.#.#.#.#.",
                      ".#.#.#.#.#.#.#.#.#.#",
                      "#.#.#.#.#.#.#.#.#.#.",
                      ".#.#.#.#.#.#.#.#.#.#",
                      "#.#.#.#.#.#.#.#.#.#.",
                      ".#.#.#.#.#.#.#.#.#.#",
                      "#.#.#.#.#.#.#.#.#.#.",
                      ".#.#.#.#.#.#.#.#.#.#",
                      "#.#.#.#.#.#.#.#.#.#.",
                      ".#.#.#.#.#.#.#.#.#.#",
                      "#.#.#.#.#.#.#.#.#.#.",
                      ".#.#.#.#.#.#.#.#.#.#",
                      "#.#.#.#.#.#.#.#.#.#.",
                      ".#.#.#.#.#.#.#.#.#.#",
                      "#.#.#.#.#.#.#.#.#.#.",
                      ".#.#.#.#.#.#.#.#.#.#",
                      "#.#.#.#.#.#.#.#.#.#."
                    }),
                new Output(200)),
            Arguments.of(new Input(new String[] {"...#...#...#"}), new Output(3)),
            Arguments.of(new Input(new String[] {".", "#", ".", ".", "#", "."}), new Output(3)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new ColoringCount().howMany(input.input));
        });
  }
}