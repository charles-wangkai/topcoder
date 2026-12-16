import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class LANConnectivity_Test {
  record Input(String[] connects) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new String[] {"1 2 3", "0 4", "0 4", "0 4", "1 2 3"}), new Output(12)),
            Arguments.of(new Input(new String[] {"1", "0"}), new Output(1)),
            Arguments.of(new Input(new String[] {"1 3", "0 2", "1 3", "0 2"}), new Output(4)),
            Arguments.of(
                new Input(
                    new String[] {
                      "1 2 3 4 5", "0 2 3 4 5", "0 1 3 4 5", "0 1 2 4 5", "0 1 2 3 5", "0 1 2 3 4"
                    }),
                new Output(1296)),
            Arguments.of(new Input(new String[] {"1", "0", "3", "2"}), new Output(0)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new LANConnectivity().numConnects(input.connects));
        });
  }
}