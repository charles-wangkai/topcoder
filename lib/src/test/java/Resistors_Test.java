import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Resistors_Test {
  record Input(String[] resistors) {}

  record Output(double result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new String[] {"S", "5.3", "P", "40", "60"}), new Output(29.3)),
            Arguments.of(
                new Input(new String[] {"S", "P", "P", "1.65", "7.59", "S", "75", "1.2", "10"}),
                new Output(11.331670926296885)),
            Arguments.of(new Input(new String[] {"032.350"}), new Output(32.35)));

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
              new Resistors().getResistance(input.resistors),
              Math.max(1, Math.abs(output.result)) * 1e-9);
        });
  }
}