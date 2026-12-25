import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class TextLayout_Test {
  record Input(String[] words, int space, int width) {}

  record Output(String[] result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new String[] {"la", "di", "da", "di", "c", "hmm"}, 3, 11),
                new Output(new String[] {"la   di", "da   di   c", "hmm"})),
            Arguments.of(
                new Input(new String[] {"aaaaa", "aaaaa", "aaaaa", "aaaaa"}, 5, 14),
                new Output(new String[] {"aaaaa", "aaaaa", "aaaaa", "aaaaa"})),
            Arguments.of(
                new Input(new String[] {"H", "e", "l", "l", "o"}, 0, 5),
                new Output(new String[] {"Hello"})),
            Arguments.of(
                new Input(
                    new String[] {"Hmm", "Hmm", "Hmm", "Hmm", "Hmm", "Hmm", "Hmm", "Hmm"}, 1, 15),
                new Output(new String[] {"Hmm Hmm Hmm Hmm", "Hmm Hmm Hmm Hmm"})),
            Arguments.of(
                new Input(new String[] {"Blah"}, 10, 4), new Output(new String[] {"Blah"})));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertArrayEquals(
              output.result, new TextLayout().layout(input.words, input.space, input.width));
        });
  }
}