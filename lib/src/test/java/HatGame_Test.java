import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class HatGame_Test {
  record Input(int[] nums) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new int[] {1, 2, 3, 4}), new Output(0)),
            Arguments.of(new Input(new int[] {12, 11, 10, 9}), new Output(28)),
            Arguments.of(new Input(new int[] {1, 4, 8, 12}), new Output(11)),
            Arguments.of(new Input(new int[] {2, 4, 6, 8}), new Output(5)),
            Arguments.of(new Input(new int[] {1, 12, 2, 11}), new Output(12)),
            Arguments.of(new Input(new int[] {1, 2, 4, 12}), new Output(1)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new HatGame().numGroups(input.nums));
        });
  }
}