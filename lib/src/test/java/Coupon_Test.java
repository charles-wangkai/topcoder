import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Coupon_Test {
  record Input(String[] purchases, String coupon) {}

  record Output(String result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(
                    new String[] {"Tuna Rice Milk 3 5", "Milk Tuna 1 3", "Tuna Rice 3 4"}, "3"),
                new Output("Tuna")),
            Arguments.of(
                new Input(
                    new String[] {"Hammer Nail Nail Hammer 1 1 2 2", "Hammer Nail Nail 1 2 2"},
                    "1"),
                new Output("unknown")),
            Arguments.of(
                new Input(
                    new String[] {" 1 Hammer  2 Nail  1 Hammer ", " Hammer 1  Nail 2  Nail 2 "},
                    "1"),
                new Output("Hammer")),
            Arguments.of(new Input(new String[] {"Stuff"}, "1"), new Output("unknown")));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Coupon().getItem(input.purchases, input.coupon));
        });
  }
}