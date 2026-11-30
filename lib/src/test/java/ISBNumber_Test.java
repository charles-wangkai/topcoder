import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class ISBNumber_Test {
  record Input(String num) {}

  record Output(char result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input("1-861000-27"), new Output('8')),
            Arguments.of(new Input("0-07-882149"), new Output('5')),
            Arguments.of(new Input("0-471-11709"), new Output('9')),
            Arguments.of(new Input("0-425-09961"), new Output('X')));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new ISBNumber().checkDigit(input.num));
        });
  }
}