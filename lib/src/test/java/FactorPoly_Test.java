import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class FactorPoly_Test {
  record Input(String poly) {}

  record Output(String result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input("1x^3+4x^2+4x^1+3x^0"), new Output("1x^2+1x^1+1x^0")),
            Arguments.of(new Input("2x^3+8x^2+8x^1+6x^0"), new Output("1x^2+1x^1+1x^0")),
            Arguments.of(new Input("2x^4+8x^3+8x^2+6x^1"), new Output("1x^2+1x^1+1x^0")),
            Arguments.of(new Input("1x^3+3x^2+3x^1+1x^0"), new Output("1x^0")),
            Arguments.of(new Input("-2x^4+-6x^3+-6x^2+-2x^1"), new Output("1x^0")),
            Arguments.of(new Input("2x^0+-2x^2"), new Output("1x^0")),
            Arguments.of(new Input("1x^4+-1x^0"), new Output("1x^2+1x^0")),
            Arguments.of(new Input("64x^7+1x^1+64x^0"), new Output("64x^7+1x^1+64x^0")));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new FactorPoly().remove(input.poly));
        });
  }
}