import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class KNN_Test {
  record Input(String[] known, int[] unknown, int[] weights, int K) {}

  record Output(String result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(
                    new String[] {
                      "370 NORMAL",
                      "371 NORMAL",
                      "369 NORMAL",
                      "396 FEVER",
                      "387 NORMAL",
                      "404 FEVER",
                      "440 FEVER"
                    },
                    new int[] {385},
                    new int[] {1},
                    3),
                new Output("NORMAL")),
            Arguments.of(
                new Input(
                    new String[] {
                      "386 NORMAL",
                      "387 NORMAL",
                      "389 NORMAL",
                      "396 FEVER",
                      "397 NORMAL",
                      "404 FEVER",
                      "440 FEVER"
                    },
                    new int[] {397},
                    new int[] {1},
                    3),
                new Output("FEVER")),
            Arguments.of(
                new Input(
                    new String[] {
                      "999 999 999 999 999 999 999 999 999 999 999 999 A",
                      "999 999 999 999 999 999 999 999 999 999 999 998 B"
                    },
                    new int[] {
                      -999, -999, -999, -999, -999, -999, -999, -999, -999, -999, -999, -999
                    },
                    new int[] {10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10},
                    1),
                new Output("B")),
            Arguments.of(
                new Input(
                    new String[] {
                      "75 301 CLEAR",
                      "78 302 CLEAR",
                      "69 299 RAINY",
                      "63 298 RAINY",
                      "65 300 RAINY",
                      "84 302 CLEAR",
                      "71 299 CLOUDY",
                      "72 301 CLOUDY"
                    },
                    new int[] {73, 300},
                    new int[] {5, 3},
                    3),
                new Output("CLOUDY")));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(
              output.result, new KNN().knn(input.known, input.unknown, input.weights, input.K));
        });
  }
}