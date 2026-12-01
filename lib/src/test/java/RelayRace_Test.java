import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class RelayRace_Test {
  record Input(String[] times) {}

  record Output(String result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new String[] {"00:00:20.0000", "00:00:30.0000", "00:00:50.0000"}),
                new Output("00:00:10.0000")),
            Arguments.of(
                new Input(new String[] {"00:00:20.0000", "00:00:30.0000"}),
                new Output("00:00:10.0000")),
            Arguments.of(new Input(new String[] {"00:00:20.0000"}), new Output("00:00:20.0000")),
            Arguments.of(
                new Input(new String[] {"80:00:00.0001", "90:00:00.0000"}),
                new Output("09:59:59.9999")),
            Arguments.of(
                new Input(new String[] {"00:00:50.0000", "00:01:00.0000", "00:01:30.0000"}),
                new Output("00:00:10.0000")),
            Arguments.of(
                new Input(new String[] {"59:39:08.3647", "59:39:08.3648"}),
                new Output("00:00:00.0001")));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new RelayRace().fastest(input.times));
        });
  }
}