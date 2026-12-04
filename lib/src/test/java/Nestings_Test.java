import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Nestings_Test {
  record Input(String nested) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(""), new Output(0)),
            Arguments.of(new Input("<(A)(b)>"), new Output(2)),
            Arguments.of(new Input("(/*/)"), new Output(-1)),
            Arguments.of(new Input("<<<</**/asdf>>>>"), new Output(5)),
            Arguments.of(new Input("abcd(A(B(C(D)C)B)A)abcd"), new Output(4)),
            Arguments.of(new Input("([)]"), new Output(-1)),
            Arguments.of(new Input("([{/**/}])"), new Output(4)),
            Arguments.of(new Input("("), new Output(-1)),
            Arguments.of(new Input("]["), new Output(-1)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Nestings().howDeep(input.nested));
        });
  }
}