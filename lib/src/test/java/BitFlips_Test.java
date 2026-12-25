import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class BitFlips_Test {
  record Input(int low, int high) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(1, 6), new Output(9)),
            Arguments.of(new Input(1, 100000), new Output(199993)),
            Arguments.of(new Input(50, 51), new Output(1)),
            Arguments.of(new Input(65535, 65536), new Output(17)),
            Arguments.of(new Input(99, 9999), new Output(19796)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new BitFlips().howMany(input.low, input.high));
        });
  }
}