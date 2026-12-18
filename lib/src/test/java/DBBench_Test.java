import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class DBBench_Test {
  record Input(String[] queries) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new String[] {"40 2", "60 0.7"}), new Output(81)),
            Arguments.of(new Input(new String[] {"00100 0099"}), new Output(1)),
            Arguments.of(new Input(new String[] {"0010 100.00", "90 10"}), new Output(5)),
            Arguments.of(
                new Input(
                    new String[] {
                      "7.08 3.0005468696049067",
                      "6.09 2.927543743005923",
                      "6.05 1.8175508886801033",
                      "9.06 0.4004342857814497",
                      "8.14 2.2281611840964493",
                      "11.09 2.826467735712054",
                      "10.02 3.066355338938588",
                      "2.08 4.002775125190415",
                      "13.08 0.8883744919586389",
                      "11.1 4.935868346665145",
                      "5.11 0.8067228277510863",
                      "11.1 0.893867331322834"
                    }),
                new Output(44)));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new DBBench().maxQueries(input.queries));
        });
  }
}