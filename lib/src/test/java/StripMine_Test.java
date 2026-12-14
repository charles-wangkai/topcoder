import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class StripMine_Test {
  record Input(int limit, String[] report) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(13, new String[] {"AACEC", "CCBDD", "AGHED", "ULCCZ"}), new Output(7)),
            Arguments.of(new Input(3, new String[] {"ZZZZZZZ", "ZZZZZZZ"}), new Output(66)),
            Arguments.of(new Input(0, new String[] {"ZZZZZZZ", "ZZZZZZZ"}), new Output(0)),
            Arguments.of(
                new Input(8, new String[] {"DDDE", "DDDD", "FEDD", "DDGH"}), new Output(5)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new StripMine().maxProfit(input.limit, input.report));
        });
  }
}