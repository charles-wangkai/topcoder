import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Maps_Test {
  record Input(String[] map1, String[] map2) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(
                    new String[] {"AABBB", "AABBC", "AABCC", "AABBC"},
                    new String[] {"BBBB", "BBBB", "CCBB", "CCBB", "CBBA", "BBBA"}),
                new Output(6)),
            Arguments.of(
                new Input(
                    new String[] {"ABCDE", "ABCDE"}, new String[] {"DC", "DC", "DC", "DC", "DC"}),
                new Output(4)),
            Arguments.of(
                new Input(new String[] {"AAAAA", "BBBBB", "AAAAA"}, new String[] {"BAB"}),
                new Output(2)),
            Arguments.of(
                new Input(
                    new String[] {"AAA", "ABB", "ABB", "AAA"}, new String[] {"CBB", "CBB", "CCC"}),
                new Output(0)),
            Arguments.of(
                new Input(
                    new String[] {
                      "AFRFC", "CDLMZ", "RETCX", "JDYIR", "CZMBX", "EHIHB", "QDIRB", "PNRJU",
                      "KHBPP", "PNAAA", "JFVIN", "UBBCF", "WKXPY"
                    },
                    new String[] {
                      "IAPJRHBIC",
                      "NAPUBBXRX",
                      "TISRUWAIY",
                      "WSRCWLKBY",
                      "VAZCLXLHT",
                      "SZCHONWUL",
                      "TQWZJSAXJ",
                      "ODXIMIUYA",
                      "HIZYWVMVB",
                      "SOGGYNVAU",
                      "LRJTVUYQN"
                    }),
                new Output(18)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Maps().maxOverlap(input.map1, input.map2));
        });
  }
}