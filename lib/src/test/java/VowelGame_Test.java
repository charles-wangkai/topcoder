import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class VowelGame_Test {
  record Input(String input) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(""), new Output(0)),
            Arguments.of(new Input("aeiou"), new Output(5)),
            Arguments.of(new Input("topcoder"), new Output(3)),
            Arguments.of(
                new Input("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"), new Output(50)),
            Arguments.of(new Input("czczczczczczczczc"), new Output(0)),
            Arguments.of(new Input("yyyyyyyyyyyyyyyyyyyy"), new Output(0)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new VowelGame().countVowels(input.input));
        });
  }
}