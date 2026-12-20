import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class PrimeNumThm_Test {
  record Input(int lower, int upper) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(2, 5), new Output(3)),
            Arguments.of(new Input(7, 7), new Output(1)),
            Arguments.of(new Input(14, 16), new Output(0)),
            Arguments.of(new Input(2, 1000), new Output(168)),
            Arguments.of(new Input(2, 5000000), new Output(348513)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new PrimeNumThm().howMany(input.lower, input.upper));
        });
  }
}