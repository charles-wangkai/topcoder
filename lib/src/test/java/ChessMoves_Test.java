import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class ChessMoves_Test {
  record Input(String[] board) {}

  record Output(int[] result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(
                    new String[] {
                      ".K..R...",
                      "........",
                      "........",
                      "....q...",
                      "........",
                      "........",
                      "....k...",
                      "........"
                    }),
                new Output(new int[] {5, -1})),
            Arguments.of(
                new Input(
                    new String[] {
                      "RNBQKBNR",
                      "PPPPPPPP",
                      "........",
                      "........",
                      "........",
                      "........",
                      "pppppppp",
                      "rnbqkbnr"
                    }),
                new Output(new int[] {20, 20})),
            Arguments.of(
                new Input(
                    new String[] {
                      "RNBQKBNR",
                      ".PPPPPPP",
                      "........",
                      "........",
                      "........",
                      "........",
                      "pppppppp",
                      "rnbqkbnr"
                    }),
                new Output(new int[] {24, 20})),
            Arguments.of(
                new Input(
                    new String[] {
                      ".NBQKBNR",
                      ".PPPPPPP",
                      "........",
                      "....R...",
                      "........",
                      "........",
                      "pppp.ppp",
                      "rnbqkbnr"
                    }),
                new Output(new int[] {-1, 3})),
            Arguments.of(
                new Input(
                    new String[] {
                      ".K......",
                      "........",
                      ".......P",
                      "........",
                      "........",
                      "........",
                      "........",
                      "qrrk...."
                    }),
                new Output(new int[] {0, -1})),
            Arguments.of(
                new Input(
                    new String[] {
                      ".K......",
                      "..Q.....",
                      "...b....",
                      "........",
                      "........",
                      "........",
                      "........",
                      "..k....."
                    }),
                new Output(new int[] {-1, 6})),
            Arguments.of(
                new Input(
                    new String[] {
                      ".K......",
                      "..Q.....",
                      "...b....",
                      "........",
                      "........",
                      "........",
                      "........",
                      ".....k.."
                    }),
                new Output(new int[] {5, 15})));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertArrayEquals(output.result, new ChessMoves().number(input.board));
        });
  }
}