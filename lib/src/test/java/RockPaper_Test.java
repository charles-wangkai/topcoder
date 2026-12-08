import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class RockPaper_Test {
  record Input(String moves) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input("RRRPPPSSS"), new Output(9)),
            Arguments.of(new Input("RPSRPSRPS"), new Output(3)),
            Arguments.of(new Input("RRRRPPPPS"), new Output(7)),
            Arguments.of(new Input("SSRRPPSSRRPP"), new Output(8)),
            Arguments.of(new Input("SRPRRRPSSSSPSSS"), new Output(11)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new RockPaper().maxWins(input.moves));
        });
  }
}