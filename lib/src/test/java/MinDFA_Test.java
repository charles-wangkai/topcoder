import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class MinDFA_Test {
  record Input(String expression) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input("aa*bb*(ab)*|a*"), new Output(5)),
            Arguments.of(new Input("abc"), new Output(4)),
            Arguments.of(new Input("a*"), new Output(1)),
            Arguments.of(
                new Input("(a|b)*a(a|b)(a|b)(a|b)(a|b)(a|b)(a|b)(a|b)(a|b)"), new Output(512)),
            Arguments.of(new Input("a|b|c|d|e|f|g|h|i|j|k|l|m|n"), new Output(2)),
            Arguments.of(new Input("d*|u*"), new Output(3)),
            Arguments.of(new Input("(a(bc))"), new Output(4)),
            Arguments.of(new Input("(a|b)*a(a|b)(a|b)*"), new Output(3)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new MinDFA().numStates(input.expression));
        });
  }
}