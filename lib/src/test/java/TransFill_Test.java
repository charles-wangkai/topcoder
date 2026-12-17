import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class TransFill_Test {
  record Input(String[] canvas, int row, int column, String[] rules, char fillColor) {}

  record Output(String[] result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new String[] {"AAA", "AAA", "AAA"}, 0, 0, new String[] {}, 'B'),
                new Output(new String[] {"BBB", "BBB", "BBB"})),
            Arguments.of(
                new Input(new String[] {"BBB", "ABB", "BBB"}, 1, 0, new String[] {}, 'C'),
                new Output(new String[] {"BBB", "CBB", "BBB"})),
            Arguments.of(
                new Input(
                    new String[] {"ABBBB", "BBBDD", "DDDDB", "EEEEE", "DDDDD"},
                    0,
                    0,
                    new String[] {"A > B", "A > C", "B > D"},
                    'F'),
                new Output(new String[] {"FFFFF", "FFFFF", "FFFFF", "EEEEE", "DDDDD"})),
            Arguments.of(
                new Input(new String[] {"AA", "AA"}, 1, 1, new String[] {"A > A"}, 'B'),
                new Output(new String[] {"BB", "BB"})),
            Arguments.of(
                new Input(new String[] {"BBB", "BAB", "BBB"}, 1, 1, new String[] {"C > B"}, 'C'),
                new Output(new String[] {"BBB", "BCB", "BBB"})));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertArrayEquals(
              output.result,
              new TransFill()
                  .fill(input.canvas, input.row, input.column, input.rules, input.fillColor));
        });
  }
}