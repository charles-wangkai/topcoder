import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Register_Test {
  record Input(String input) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input("10+20="), new Output(30)),
            Arguments.of(new Input("100="), new Output(100)),
            Arguments.of(new Input("9999999999999999999999"), new Output(-1)),
            Arguments.of(new Input("1+2+3+4+5+6+7+8+9+10="), new Output(55)),
            Arguments.of(new Input("=1+2+3+4="), new Output(-1)),
            Arguments.of(new Input("1++2+3+4="), new Output(-1)),
            Arguments.of(new Input("0001+0002+0003="), new Output(6)),
            Arguments.of(new Input("100+100+="), new Output(-1)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Register().compute(input.input));
        });
  }
}