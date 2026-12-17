import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class OrderStatistic_Test {
  record Input(int[] numbers, int i) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new int[] {7, 2, 8, -10}, 1), new Output(8)),
            Arguments.of(new Input(new int[] {7, 2, 8, -10}, 2), new Output(7)),
            Arguments.of(new Input(new int[] {-1, -2, -3, -4, -5}, 1), new Output(-1)),
            Arguments.of(new Input(new int[] {0, 1, 2, 3, 4, 5}, 2), new Output(4)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new OrderStatistic().getStat(input.numbers, input.i));
        });
  }
}