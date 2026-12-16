import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Checkbook_Test {
  record Input(int[] checks, int yourBalance, int statementBalance) {}

  record Output(int[] result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(new Input(new int[] {800, 400}, 900, 1300), new Output(new int[] {800})),
            Arguments.of(new Input(new int[] {800}, 900, 1300), new Output(new int[] {-1})),
            Arguments.of(
                new Input(new int[] {4567, 3245, 3654, 6498, 2415}, 1790, 1790),
                new Output(new int[] {4567, 3245, 3654, 6498, 2415})),
            Arguments.of(
                new Input(new int[] {20, 10, 40, 50, 80}, 5000, 5200), new Output(new int[] {})),
            Arguments.of(
                new Input(
                    new int[] {23482, 52423, 29434, 25234, 212343, 235234, 958343},
                    4523023,
                    2934243),
                new Output(new int[] {-1})),
            Arguments.of(
                new Input(
                    new int[] {8427, 2591, 3095, 9853, 7842, 9034, 1423, 8543, 9212, 4346},
                    98918,
                    134252),
                new Output(new int[] {2591, 3095, 9034, 1423, 8543, 4346})));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertArrayEquals(
              output.result,
              new Checkbook().reconcile(input.checks, input.yourBalance, input.statementBalance));
        });
  }
}