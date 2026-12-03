import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Cities_Test {
  record Input(String[] dict) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new String[] {"New York", "Boston", "Princeton", "Newton"}),
                new Output(3)),
            Arguments.of(new Input(new String[] {"Moscow", "Boston", "Princeton"}), new Output(1)),
            Arguments.of(
                new Input(new String[] {"ab", "bc", "cd", "bb", "cc", "dd"}), new Output(6)),
            Arguments.of(new Input(new String[] {"A A", "A B", "A C", "A D", "A"}), new Output(3)),
            Arguments.of(
                new Input(
                    new String[] {
                      "aa", "ab", "ac", "ad", "ba", "bb", "bc", "bd", "ca", "cb", "cc", "cd", "da",
                      "db", "dc", "dd", "aba", "aca", "bbb", "bcb", "ccc", "c", "ddd", "d", "a"
                    }),
                new Output(25)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Cities().length(input.dict));
        });
  }
}