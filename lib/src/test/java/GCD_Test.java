import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class GCD_Test {
  record Input(int a, int b) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(30, 48), new Output(6)),
            Arguments.of(new Input(-30, -48), new Output(6)),
            Arguments.of(new Input(-5, 0), new Output(5)),
            Arguments.of(new Input(94572, 156762), new Output(18)),
            Arguments.of(new Input(-5, 7), new Output(1)),
            Arguments.of(new Input(1000000, 1000000), new Output(1000000)),
            Arguments.of(new Input(0, -2), new Output(2)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new GCD().gcd(input.a, input.b));
        });
  }
}