import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class SetComparison_Test {
  record Input(String a, String b) {}

  record Output(String[] result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input("{}", "{a,b,c,c,c,d,d,d}"),
                new Output(new String[] {"PROPER SUBSET", "SUBSET"})),
            Arguments.of(
                new Input("{{a,b},{a},{b},{}}", "{a,b}"), new Output(new String[] {"POWERSET"})),
            Arguments.of(
                new Input("{a,b,c,d,e}", "{a,a,b,b,c,c,d,d,e,e}"),
                new Output(new String[] {"EQUIPOTENT", "EQUIVALENT", "SUBSET"})),
            Arguments.of(
                new Input("{{a}}", "{{{a}},{a}}"),
                new Output(new String[] {"MEMBER", "PROPER SUBSET", "SUBSET"})),
            Arguments.of(
                new Input("{a,a,{a},{a},{a,a,a},{},{},a,aa}", "{a,{a},{},aa}"),
                new Output(new String[] {"EQUIPOTENT", "EQUIVALENT", "SUBSET"})),
            Arguments.of(
                new Input("{frank,bob}", "{{},{frank,frank},{bob},{frank,bob,bob},{}}"),
                new Output(new String[] {"MEMBER"})),
            Arguments.of(
                new Input("{{a,b},{a},{a,b},{},{b},{b,a}}", "{a,b}"),
                new Output(new String[] {"POWERSET"})),
            Arguments.of(new Input("{a,b,c,d}", "{a,b}"), new Output(new String[] {})));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertArrayEquals(output.result, new SetComparison().relation(input.a, input.b));
        });
  }
}