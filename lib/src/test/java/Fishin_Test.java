import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Fishin_Test {
  record Input(String[] lake) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new String[] {"~~~~~~~~", "~~~#~~~~", "~~~~##~~", "~~~~~~~~"}),
                new Output(3)),
            Arguments.of(
                new Input(
                    new String[] {"~~~~~~~~", "~~~###~~", "~~~###~~", "~~~###~~", "~~~~~~~~"}),
                new Output(8)),
            Arguments.of(new Input(new String[] {"#"}), new Output(0)),
            Arguments.of(
                new Input(
                    new String[] {
                      "########",
                      "########",
                      "########",
                      "########",
                      "########",
                      "########",
                      "########",
                      "########"
                    }),
                new Output(8)),
            Arguments.of(
                new Input(
                    new String[] {
                      "~~~~~~~~",
                      "~~~~~~~~",
                      "~~~~~~~~",
                      "~~~~~~~~",
                      "~~~~~~~~",
                      "~~~~~~~~",
                      "~~~~~~~~",
                      "~~~~~~~~"
                    }),
                new Output(0)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Fishin().maxFish(input.lake));
        });
  }
}