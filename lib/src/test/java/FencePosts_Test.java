import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class FencePosts_Test {
  record Input(String[] field) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new String[] {"....", ".##.", ".##.", "...."}), new Output(16)),
            Arguments.of(new Input(new String[] {"....", ".#..", "..#.", "...."}), new Output(15)),
            Arguments.of(new Input(new String[] {".##.", "####", "####", ".##."}), new Output(32)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new FencePosts().number(input.field));
        });
  }
}