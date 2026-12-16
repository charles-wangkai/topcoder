import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class HighestScore_Test {
  record Input(int[] scores, int limit) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new int[] {13000, 17000, 16000, 15000, 14000}, 11000), new Output(1)),
            Arguments.of(
                new Input(new int[] {13000, 17000, 16000, 15000, 14000}, 13999), new Output(0)),
            Arguments.of(
                new Input(
                    new int[] {
                      1000000, 2000000, 3000000, 4000000, 5000000, 6000000, 7000000, 8000000,
                      9000000, 10000000, 11000000
                    },
                    10000),
                new Output(2)),
            Arguments.of(
                new Input(new int[] {230000, 450000, 980000, 170000}, 125000), new Output(0)),
            Arguments.of(
                new Input(
                    new int[] {
                      1000000000,
                      999999999,
                      999999998,
                      999999997,
                      999999996,
                      999999995,
                      999999994,
                      999999993,
                      999999992,
                      999999
                    },
                    1000000),
                new Output(1)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new HighestScore().bestFive(input.scores, input.limit));
        });
  }
}