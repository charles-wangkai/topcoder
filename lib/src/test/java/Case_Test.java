import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Case_Test {
  record Input(String text) {}

  record Output(String result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input("tOpcOder"), new Output("TopCoder")),
            Arguments.of(new Input("uSA<;and;rUssia"), new Output("USA, and Russia")),
            Arguments.of(
                new Input("nEw;yOrk;;;aND:;;bOston"), new Output("New York   AND   Boston")),
            Arguments.of(new Input(""), new Output("")),
            Arguments.of(new Input(";A"), new Output(" a")));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Case().recover(input.text));
        });
  }
}