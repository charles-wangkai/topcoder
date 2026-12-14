import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Booksearch_Test {
  record Input(int[] prices, int[] rates) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new int[] {40, 20, 10}, new int[] {10, 10, 10}), new Output(1)),
            Arguments.of(new Input(new int[] {40, 20, 10}, new int[] {4, 2, 1}), new Output(10)),
            Arguments.of(new Input(new int[] {40, 20, 10}, new int[] {8, 2, 1}), new Output(5)),
            Arguments.of(
                new Input(new int[] {102, 205, 152, 3525, 5253}, new int[] {10, 20, 15, 360, 610}),
                new Output(8)),
            Arguments.of(
                new Input(new int[] {500, 500, 500}, new int[] {15, 25, 35}), new Output(14)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Booksearch().search(input.prices, input.rates));
        });
  }
}