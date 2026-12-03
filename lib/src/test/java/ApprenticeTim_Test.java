import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class ApprenticeTim_Test {
  record Input(String[] spellbook, String chant) {}

  record Output(String result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(
                    new String[] {
                      "FloatingLady Abracadabra",
                      "RabbitOutOfHat Hocus Pocus",
                      "DisappearingCash Alakazam"
                    },
                    "Hocus Pocus"),
                new Output("RabbitOutOfHat")),
            Arguments.of(
                new Input(
                    new String[] {
                      "FloatingLady Abracadabra",
                      "RabbitOutOfHat Hocus Pocus",
                      "DisappearingCash Alakazam"
                    },
                    "Hocus Pakus er um no its Pocus"),
                new Output("RabbitOutOfHat")),
            Arguments.of(
                new Input(
                    new String[] {"PUFF Tal Ken Ni Zap", "POOF Tal Ken Ni", "BOOM Tal Ken"},
                    "Tal Ken Ni Zap"),
                new Output("BOOM")),
            Arguments.of(
                new Input(
                    new String[] {
                      "WhiteSmoke Nini Weep",
                      "RedSmoke Weep Bom",
                      "YellowSmoke Bah Bom",
                      "GreenSmoke Yaya Bom",
                      "BlueSmoke Nini Bom",
                      "PurpleSmoke Grahna Bom"
                    },
                    "Bah Weep Grahna Weep Nini Bom"),
                new Output("RedSmoke")),
            Arguments.of(new Input(new String[] {"Fun YAY"}, "yay"), new Output("")),
            Arguments.of(new Input(new String[] {"Fun YAY"}, ""), new Output("")));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new ApprenticeTim().spellCast(input.spellbook, input.chant));
        });
  }
}