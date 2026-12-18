import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Security_Test {
  record Input(String[] map, int x, int y, int range) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(
                    new String[] {
                      "111111111",
                      "122222221",
                      "123333321",
                      "123444321",
                      "123454321",
                      "123444321",
                      "123333321",
                      "122222221",
                      "111111111"
                    },
                    4,
                    4,
                    1),
                new Output(4)),
            Arguments.of(
                new Input(
                    new String[] {
                      "111111111",
                      "122222221",
                      "123333321",
                      "123444321",
                      "123454321",
                      "123444321",
                      "123333321",
                      "122222221",
                      "111111111"
                    },
                    4,
                    4,
                    3),
                new Output(2)),
            Arguments.of(
                new Input(
                    new String[] {
                      "111111111",
                      "122222221",
                      "123333321",
                      "123444321",
                      "123454321",
                      "123444321",
                      "123333321",
                      "122222221",
                      "111111111"
                    },
                    4,
                    4,
                    5),
                new Output(0)),
            Arguments.of(new Input(new String[] {"9999999999"}, 4, 0, 1), new Output(0)),
            Arguments.of(
                new Input(new String[] {"9", "9", "9", "9", "9", "9", "9", "9", "9"}, 0, 4, 50),
                new Output(0)),
            Arguments.of(
                new Input(new String[] {"4145", "1890", "3586", "4388", "3261"}, 3, 1, 1),
                new Output(0)));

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
              new Security().signalSecurity(input.map, input.x, input.y, input.range));
        });
  }
}