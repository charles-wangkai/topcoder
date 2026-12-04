import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class BankingArray_Test {
  record Input(int initialCapacity, int numAdds) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(1, 3), new Output(6)),
            Arguments.of(new Input(3, 3), new Output(3)),
            Arguments.of(new Input(1, 500000000), new Output(1036870911)),
            Arguments.of(new Input(1, 0), new Output(0)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(
              output.result, new BankingArray().addCost(input.initialCapacity, input.numAdds));
        });
  }
}