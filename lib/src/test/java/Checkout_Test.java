import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Checkout_Test {
  record Input(String[] items) {}

  record Output(String result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(
                    new String[] {"Coupon: Shoes 1000", "Item: Shoes 200", "Item: Socks 300"}),
                new Output("$0.00")),
            Arguments.of(
                new Input(
                    new String[] {
                      "Item: Shoes 1000",
                      "Item: Shoes 1000",
                      "Item: Socks 999",
                      "Coupon: Shoes 005",
                      "Coupon: Socks 009",
                      "Coupon: Shoes Socks 99"
                    }),
                new Output("$28.95")),
            Arguments.of(new Input(new String[] {"Coupon: HotDog 2100"}), new Output("$0.00")),
            Arguments.of(
                new Input(new String[] {"Item: HotDog 399", "Item: Fries 049", "Item: Drink 099"}),
                new Output("$5.47")));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new Checkout().price(input.items));
        });
  }
}