import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class SortCards_Test {
  record Input(String[] cards) {}

  record Output(String[] result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new String[] {"3 C 1", "2 C 1"}),
                new Output(new String[] {"2 C 1", "3 C 1"})),
            Arguments.of(
                new Input(new String[] {"2 S 1", "2 D 1"}),
                new Output(new String[] {"2 D 1", "2 S 1"})),
            Arguments.of(
                new Input(new String[] {"10 C 1", "2 D 5", "2 D 1"}),
                new Output(new String[] {"2 D 1", "2 D 5", "10 C 1"})),
            Arguments.of(
                new Input(new String[] {"10 C 5", "10 D 3", "10 C 3", "10 C 2", "10 C 1"}),
                new Output(new String[] {"10 D 3", "10 C 1", "10 C 2", "10 C 3", "10 C 5"})),
            Arguments.of(
                new Input(new String[] {"A D 1", "7 C 2", "5 H 3", "2 S 4", "2 D 5"}),
                new Output(new String[] {"2 D 5", "2 S 4", "5 H 3", "7 C 2", "A D 1"})));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertArrayEquals(output.result, new SortCards().sort(input.cards));
        });
  }
}