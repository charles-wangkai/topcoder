import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class ManyPaths_Test {
  record Input(String[] map, int len) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(
                    new String[] {
                      "START A ONE", "START A TWO", "START B THREE", "ONE C SACRED", "TWO B SACRED"
                    },
                    2),
                new Output(2)),
            Arguments.of(
                new Input(new String[] {"START A START", "START B START", "START C SACRED"}, 2),
                new Output(2)),
            Arguments.of(
                new Input(new String[] {"START A START", "START B START", "START C SACRED"}, 5),
                new Output(16)),
            Arguments.of(
                new Input(
                    new String[] {"START A ONE", "START B TWO", "ONE B THREE", "TWO A THREE"}, 2),
                new Output(0)),
            Arguments.of(
                new Input(
                    new String[] {
                      "START A ONE",
                      "START B TWO",
                      "ONE B THREE",
                      "TWO A THREE",
                      "THREE C SACRED",
                      "THREE A SACRED"
                    },
                    3),
                new Output(4)),
            Arguments.of(
                new Input(
                    new String[] {
                      "START A START",
                      "START A A",
                      "START A B",
                      "START A SACRED",
                      "A A START",
                      "A A A",
                      "A A B",
                      "A A SACRED",
                      "B A START",
                      "B A A",
                      "B A B",
                      "B A SACRED",
                      "SACRED A START",
                      "SACRED A A",
                      "SACRED A B",
                      "SACRED A SACRED",
                      "START B START",
                      "START B A",
                      "START B B",
                      "START B SACRED",
                      "A B START",
                      "A B A",
                      "A B B",
                      "A B SACRED",
                      "B B START",
                      "B B A",
                      "B B B",
                      "B B SACRED",
                      "SACRED B START",
                      "SACRED B A",
                      "SACRED B B",
                      "SACRED B SACRED",
                      "START C START",
                      "START C A",
                      "START C B",
                      "START C SACRED",
                      "A C START",
                      "A C A",
                      "A C B",
                      "A C SACRED",
                      "B C START",
                      "B C A",
                      "B C B",
                      "B C SACRED",
                      "SACRED C START",
                      "SACRED C A",
                      "SACRED C B",
                      "SACRED C SACRED"
                    },
                    4),
                new Output(81)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new ManyPaths().numWin(input.map, input.len));
        });
  }
}