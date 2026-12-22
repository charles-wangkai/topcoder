import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class VertHorizInter_Test {
  record Input(String[] lines) {}

  record Output(String[] result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new String[] {"0 0 10 0", "5 0 5 10", "0 5 10 5"}),
                new Output(new String[] {"5 0", "5 5"})),
            Arguments.of(
                new Input(new String[] {"0 5 10 5", "10 5 20 5"}),
                new Output(new String[] {"10 5"})),
            Arguments.of(
                new Input(new String[] {"0 0 0 1", "0 1 1 1", "1 1 1 0", "1 0 0 0"}),
                new Output(new String[] {"0 0", "0 1", "1 0", "1 1"})),
            Arguments.of(
                new Input(
                    new String[] {
                      "0 0 0 5", "1 0 1 5", "2 0 2 5", "3 0 3 5", "0 0 5 0", "0 1 5 1", "0 2 5 2",
                      "0 3 5 3"
                    }),
                new Output(
                    new String[] {
                      "0 0", "0 1", "0 2", "0 3", "1 0", "1 1", "1 2", "1 3", "2 0", "2 1", "2 2",
                      "2 3", "3 0", "3 1", "3 2", "3 3"
                    })));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertArrayEquals(output.result, new VertHorizInter().howMany(input.lines));
        });
  }
}