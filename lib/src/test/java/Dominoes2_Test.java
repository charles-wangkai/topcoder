import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Dominoes2_Test {
  record Input(String[] bones) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new String[] {"(3,6)", "(2,4)", "(4,6)", "(1,1)"}), new Output(1)),
            Arguments.of(
                new Input(new String[] {"(0,1)", "(0,2)", "(0,3)", "(1,2)", "(1,3)", "(2,3)"}),
                new Output(2)),
            Arguments.of(
                new Input(new String[] {"(4,4)", "(3,0)", "(5,3)", "(2,3)", "(6,1)", "(5,5)"}),
                new Output(3)),
            Arguments.of(
                new Input(
                    new String[] {"(0,0)", "(1,1)", "(2,2)", "(3,3)", "(4,4)", "(5,5)", "(6,6)"}),
                new Output(6)),
            Arguments.of(
                new Input(
                    new String[] {
                      "(1,1)", "(4,1)", "(3,3)", "(1,6)", "(0,2)", "(0,0)", "(2,4)", "(6,6)",
                      "(6,4)", "(5,3)", "(5,6)", "(4,3)", "(3,0)", "(5,5)", "(2,6)"
                    }),
                new Output(0)),
            Arguments.of(
                new Input(new String[] {"(1,2)", "(2,3)", "(3,1)", "(4,5)", "(5,6)", "(6,4)"}),
                new Output(1)),
            Arguments.of(new Input(new String[] {"(3,2)", "(2,4)", "(4,3)"}), new Output(0)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Dominoes2().fewestNeeded(input.bones));
        });
  }
}