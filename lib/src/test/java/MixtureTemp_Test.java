import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class MixtureTemp_Test {
  record Input(int[] A, int[] B) {}

  record Output(double result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new int[] {1, 100, 10}, new int[] {2, 103, 10}), new Output(102.0)),
            Arguments.of(
                new Input(new int[] {1, 100, 10}, new int[] {2, 103, 20}), new Output(102.4)),
            Arguments.of(
                new Input(new int[] {134, 1000, 104}, new int[] {212, 103, 32}),
                new Output(706.3104247104247)),
            Arguments.of(
                new Input(new int[] {100, 100, 1}, new int[] {20, 100, 34}), new Output(100.0)));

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
              new MixtureTemp().finalTemp(input.A, input.B),
              Math.max(1, Math.abs(output.result)) * 1e-9);
        });
  }
}