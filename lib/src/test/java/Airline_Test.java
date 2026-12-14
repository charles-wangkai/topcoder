import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Airline_Test {
  record Input(String[] messages) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> crafted =
        List.of(
            Arguments.of(
                new Input(new String[] {"AAA BBB 100", "BBB CCC 200", "AAA CCC 500"}),
                new Output(300)),
            Arguments.of(
                new Input(
                    new String[] {
                      "AAA BBB 10", "BBB CCC 20", "CCC DDD 30", "AAA DDD 40", "AAA CCC 25"
                    }),
                new Output(60)),
            Arguments.of(
                new Input(
                    new String[] {
                      "AAA BBB 8",
                      "AAA CCC 3",
                      "CCC BBB 2",
                      "BBB DDD 7",
                      "CCC DDD 10",
                      "DDD EEE 4",
                      "BBB EEE 20"
                    }),
                new Output(16)));

    return Stream.of(crafted).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Airline().schedule(input.messages));
        });
  }
}