import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Isomorph_Test {
  record Input(int numVertices, String[] graph) {}

  record Output(int[] result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(3, new String[] {"0 2", "1 0"}), new Output(new int[] {3, 6})),
            Arguments.of(new Input(8, new String[] {}), new Output(new int[] {0, 0})),
            Arguments.of(
                new Input(
                    8,
                    new String[] {
                      "1 2", "2 3", "3 4", "3 5", "4 5", "4 6", "4 7", "5 6", "5 7", "6 7"
                    }),
                new Output(new int[] {321456, 267395200})),
            Arguments.of(
                new Input(4, new String[] {"0 1", "3 1", "2 3", "2 1", "0 3"}),
                new Output(new int[] {31, 62})));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertArrayEquals(
              output.result, new Isomorph().minMaxCode(input.numVertices, input.graph));
        });
  }
}