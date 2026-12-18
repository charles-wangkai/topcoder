import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class RemoveOutlier_Test {
  record Input(String[] S) {}

  record Output(String result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(
                    new String[] {
                      "a", "quick", "brown", "fox", "jumps", "over", "the", "lazy", "dog"
                    }),
                new Output("jumps")),
            Arguments.of(new Input(new String[] {"a", "b", "c"}), new Output("c")),
            Arguments.of(new Input(new String[] {"1", "aM", "1337"}), new Output("1337")));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new RemoveOutlier().remove(input.S));
        });
  }
}