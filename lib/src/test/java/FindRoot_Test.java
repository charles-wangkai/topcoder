import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class FindRoot_Test {
  record Input(int[] coeff) {}

  record Output(double result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new int[] {4, -4, -1, 0, 1}), new Output(1.314596212276752)),
            Arguments.of(new Input(new int[] {4, -4, -10, -2, 1}), new Output(4.420551065638042)),
            Arguments.of(new Input(new int[] {0, 6, 15, 20, 15, 6, 1}), new Output(0.0)),
            Arguments.of(new Input(new int[] {1, 0, 1}), new Output(0.0)),
            Arguments.of(new Input(new int[] {7, -35, 0}), new Output(0.2)),
            Arguments.of(
                new Input(new int[] {72, -39, 14, -58, -15, -42, 14, 9, 80, 57}),
                new Output(-1.6588583311425098)),
            Arguments.of(
                new Input(
                    new int[] {291, -198, 72, -110, -326, 763, 286, 380, -262, -359, 795, 424}),
                new Output(-0.9612593184418431)));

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
              new FindRoot().largest(input.coeff),
              Math.max(1, Math.abs(output.result)) * 1e-9);
        });
  }
}