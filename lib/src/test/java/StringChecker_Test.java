import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class StringChecker_Test {
  record Input(String num) {}

  record Output(String result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input("100.45E-8"), new Output("")),
            Arguments.of(new Input("100.e8"), new Output("")),
            Arguments.of(new Input("-.45E0"), new Output("")),
            Arguments.of(new Input("100.45E-"), new Output("INVALID")),
            Arguments.of(new Input("23"), new Output("")),
            Arguments.of(new Input(".E1"), new Output("INVALID")),
            Arguments.of(new Input("45.32.32"), new Output("MULTIPLE DECIMAL POINTS")),
            Arguments.of(new Input("this is not a number"), new Output("INVALID CHARACTERS")),
            Arguments.of(new Input("5E1e10"), new Output("INVALID EXPONENT")),
            Arguments.of(new Input("43.-32"), new Output("INVALID SIGN")));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new StringChecker().isNumber(input.num));
        });
  }
}