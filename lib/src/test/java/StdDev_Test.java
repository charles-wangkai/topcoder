import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class StdDev_Test {
  record Input(int[] nums) {}

  record Output(double result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new int[] {0, 2, 3, 4, 6}), new Output(2.0)),
            Arguments.of(new Input(new int[] {1, 2, 3, 4}), new Output(1.118033988749895)),
            Arguments.of(
                new Input(new int[] {15672, -458661, 4567231, -48981111, 4567231, -1000000000}),
                new Output(3.7015176854905784E8)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(
              output.result, new StdDev().stdDev(input.nums), Math.abs(output.result) * 1e-9);
        });
  }
}