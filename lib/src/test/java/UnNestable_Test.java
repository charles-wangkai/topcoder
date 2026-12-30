import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class UnNestable_Test {
  record Input(int a, int p, int n) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(10, 15, 3), new Output(3)),
            Arguments.of(new Input(10, 17, 4), new Output(2)),
            Arguments.of(new Input(3, 1000, 3), new Output(1)),
            Arguments.of(new Input(3, 104729, 10000), new Output(9)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new UnNestable().maxCount(input.a, input.p, input.n));
        });
  }
}