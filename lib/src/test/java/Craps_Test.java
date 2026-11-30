import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Craps_Test {
  record Input(String[] rolls) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new String[] {"2,4", "1,1", "3,4", "2,4"}), new Output(-1)),
            Arguments.of(
                new Input(new String[] {"6,1", "1,1", "5,6", "5,5", "2,3", "6,4", "2,3", "1,4"}),
                new Output(3)),
            Arguments.of(new Input(new String[] {"1,1"}), new Output(-1)),
            Arguments.of(new Input(new String[] {"1,1", "3,4"}), new Output(0)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Craps().difference(input.rolls));
        });
  }
}