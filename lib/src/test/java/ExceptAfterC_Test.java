import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class ExceptAfterC_Test {
  record Input(String word) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input("PIES"), new Output(0)),
            Arguments.of(new Input("RECIEVE"), new Output(1)),
            Arguments.of(new Input("RECEIVE"), new Output(0)),
            Arguments.of(new Input("NEIGHBOR"), new Output(1)),
            Arguments.of(new Input("ACIEIB"), new Output(2)),
            Arguments.of(new Input("EIEIEICIEIEIE"), new Output(6)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new ExceptAfterC().violations(input.word));
        });
  }
}