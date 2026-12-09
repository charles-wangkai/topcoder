import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class DropRocks_Test {
  record Input(String[] rocks) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new String[] {"4 0 5 3"}), new Output(4)),
            Arguments.of(
                new Input(new String[] {"3 0 3 2", "2 1 7 2", "3 0 3 4", "1 2 8 5"}),
                new Output(4)),
            Arguments.of(
                new Input(
                    new String[] {
                      "1 0 0 0", "1 1 0 0", "1 2 0 0", "1 3 0 0", "1 4 0 0", "1 5 0 0"
                    }),
                new Output(1)),
            Arguments.of(new Input(new String[] {"250 0 0 0", "250 0 100 100"}), new Output(400)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new DropRocks().maxWave(input.rocks));
        });
  }
}