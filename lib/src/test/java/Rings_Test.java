import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Rings_Test {
  record Input(String[] board, int[] moves) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new String[] {"00 01", "02 03"}, new int[] {0, 1, 2, 3}), new Output(3)),
            Arguments.of(
                new Input(new String[] {"00 01 02", "03 04 05", "06 07 08"}, new int[] {1}),
                new Output(1)),
            Arguments.of(
                new Input(
                    new String[] {"00 01 02 03", "04 05 06 07", "08 09 10 11", "12 13 14 15"},
                    new int[] {1, 2, 5, 6}),
                new Output(1)),
            Arguments.of(
                new Input(
                    new String[] {"00 01 02 03", "04 05 06 07", "08 09 10 11", "12 13 14 15"},
                    new int[] {0, 1, 2, 3, 4, 7, 8, 11, 12, 13, 14, 15}),
                new Output(2)),
            Arguments.of(
                new Input(
                    new String[] {"01 01 01 01", "01 02 02 01", "01 02 02 01", "01 01 01 00"},
                    new int[] {0, 1}),
                new Output(2)),
            Arguments.of(
                new Input(
                    new String[] {
                      "00 01 02 03 16",
                      "04 05 06 07 17",
                      "08 09 10 11 18",
                      "12 13 14 15 19",
                      "20 21 22 23 24"
                    },
                    new int[] {0, 1, 2, 3, 16, 4, 17, 8, 18, 12, 19, 20, 21, 22, 23, 24, 5}),
                new Output(4)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Rings().score(input.board, input.moves));
        });
  }
}