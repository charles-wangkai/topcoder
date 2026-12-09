import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Circles_Test {
  record Input(int start, int finish, int[] points) {}

  record Output(String result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(5, 50, new int[] {-315, -20, 12}), new Output("CA")),
            Arguments.of(new Input(320, -320, new int[] {50, 180, 75, 300}), new Output("")),
            Arguments.of(new Input(2, -355, new int[] {363, 4, 6}), new Output("AB")),
            Arguments.of(new Input(350, 10, new int[] {0, 9, -1, 351}), new Output("DCAB")));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Circles().visit(input.start, input.finish, input.points));
        });
  }
}