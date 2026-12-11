import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Multiplier_Test {
  record Input(int amount, int[] percent) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(23, new int[] {20, 50, 10, 40}), new Output(23)),
            Arguments.of(new Input(100000, new int[] {35, 60, 70, 25}), new Output(1026091)),
            Arguments.of(new Input(5, new int[] {19, 19, 19, 19}), new Output(0)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Multiplier().spending(input.amount, input.percent));
        });
  }
}