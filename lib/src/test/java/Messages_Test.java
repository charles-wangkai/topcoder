import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Messages_Test {
  record Input(String word, String[] keys) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(
                    "TOPCODER",
                    new String[] {"ABC", "DEF", "GHI", "JKL", "MNO", "PQRS", "TUV", "WXYZ"}),
                new Output(17)),
            Arguments.of(
                new Input("MESSAGE", new String[] {"ABCDEFGHIJKLMNOPQRSTUVWXYZ"}), new Output(69)),
            Arguments.of(
                new Input(
                    "IAMTHEBESTPROGRAMMERINTHEWORLD",
                    new String[] {"ZKEHL", "AJRWP", "QIX", "MBGUCV", "TFYOD", "NS"}),
                new Output(79)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Messages().keyPresses(input.word, input.keys));
        });
  }
}