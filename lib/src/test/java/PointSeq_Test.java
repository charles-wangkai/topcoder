import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class PointSeq_Test {
  record Input(int[] xs, int[] ys) {}

  record Output(String[] result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new int[] {5, 10, 15, 20}, new int[] {5, 5, 5, 4}),
                new Output(new String[] {"5,5", "15,5", "20,4"})),
            Arguments.of(
                new Input(new int[] {0, 5, 10}, new int[] {0, 5, 0}),
                new Output(new String[] {"0,0", "5,5", "10,0"})),
            Arguments.of(
                new Input(
                    new int[] {
                      10, 9, 8, 7, 6, 5, 4, 3, 2, 1, 0, -1, -2, -3, -4, -5, -6, -7, -8, -9, -10
                    },
                    new int[] {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}),
                new Output(new String[] {"-10,0", "10,0"})),
            Arguments.of(
                new Input(
                    new int[] {
                      -3058, -6953, -2111, 6350, -9345, -115, -8288, 5120, -7013, -4452, -8991, 439,
                      -187, -6636, 6493, -7694, -1258, 206, -7785, 4823, -7788, 5081, -986, -2641,
                      9029, -302, -4969, -5534, 7866, -9222, 9318, 6776, 1239, 8878, -444, 187,
                      -6530, 3485, 9896, -4433, -8842, -840, 9937, 6264, 9671, -7525, -9138, 5682,
                      4175, -5459
                    },
                    new int[] {
                      -4131, -9232, -1401, 1942, -4900, 2067, 5353, 7408, -22, 9789, 358, -7986,
                      7409, -6401, -733, -4263, 1243, 1538, 7568, -2141, 3793, -1614, 1125, 4171,
                      9563, -2577, 5378, 7136, -9683, -9024, -5180, 6913, 5638, 137, -587, 6127,
                      -1898, 9055, 9568, -3729, -2772, -5821, -3659, -1359, 1330, 3851, 8480, 7688,
                      -8584, 8641
                    }),
                new Output(
                    new String[] {
                      "-9345,-4900", "-9138,8480", "-4452,9789", "9896,9568", "9937,-3659"
                    })),
            Arguments.of(
                new Input(new int[] {-100000, 99999, 100000}, new int[] {0, 20000, 19999}),
                new Output(new String[] {"-100000,0", "99999,20000", "100000,19999"})),
            Arguments.of(
                new Input(new int[] {15, 5, 0}, new int[] {0, 0, 5}),
                new Output(new String[] {"0,5", "15,0"})),
            Arguments.of(
                new Input(new int[] {-7168, 13471, 30562}, new int[] {-9537, 89464, 37788}),
                new Output(new String[] {"-7168,-9537", "13471,89464", "30562,37788"})),
            Arguments.of(
                new Input(new int[] {0, 5, 10}, new int[] {0, 5, 10}),
                new Output(new String[] {"0,0", "10,10"})));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertArrayEquals(output.result, new PointSeq().makeSeq(input.xs, input.ys));
        });
  }
}