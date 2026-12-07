import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class ElevatorMove_Test {
  record Input(int position, int destination, int request, int direction) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(4, 10, 5, 1), new Output(1)),
            Arguments.of(new Input(4, 10, 5, -1), new Output(11)),
            Arguments.of(new Input(4, 4, 4, -1), new Output(0)),
            Arguments.of(new Input(4, 10, 4, -1), new Output(12)),
            Arguments.of(new Input(4, 10, 3, 1), new Output(13)),
            Arguments.of(new Input(4, 10, 11, -1), new Output(7)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(
              output.result,
              new ElevatorMove()
                  .distance(input.position, input.destination, input.request, input.direction));
        });
  }
}