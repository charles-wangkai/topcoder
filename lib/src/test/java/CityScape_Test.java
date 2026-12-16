import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class CityScape_Test {
  record Input(String[] topView) {}

  record Output(String[] result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(new String[] {"18", "35"}),
                new Output(new String[] {"--", "-X", "-X", "-X", "-X", "-X", "XX", "XX", "XX"})),
            Arguments.of(
                new Input(new String[] {"678917654"}),
                new Output(
                    new String[] {
                      "---X-----",
                      "--XX-----",
                      "-XXX-X---",
                      "XXXX-XX--",
                      "XXXX-XXX-",
                      "XXXX-XXXX",
                      "XXXX-XXXX",
                      "XXXX-XXXX",
                      "XXXXXXXXX"
                    })),
            Arguments.of(
                new Input(
                    new String[] {
                      "1293842347472",
                      "1934825837483",
                      "9209482048309",
                      "4832849249294",
                      "3524983295924",
                      "3498292924184"
                    }),
                new Output(
                    new String[] {
                      "XXXXXXXXXXXXX",
                      "XXXXXXXXXXXXX",
                      "XXXXXXXXXXXXX",
                      "XXXXXXXXXXXXX",
                      "XXXXXXXXXXXXX",
                      "XXXXXXXXXXXXX",
                      "XXXXXXXXXXXXX",
                      "XXXXXXXXXXXXX",
                      "XXXXXXXXXXXXX"
                    })),
            Arguments.of(
                new Input(
                    new String[] {
                      "326106200030403002190140",
                      "624610061575010123216040",
                      "120611502203053100014253",
                      "100011202231454712141030",
                      "604312015012010070010120",
                      "014011244120124130034206",
                      "034116110002651001611020",
                      "235041060310022001073042",
                      "414302046120110004000010",
                      "331620041032162311040215",
                      "200620032603002010330051",
                      "211222310014006000310540",
                      "421826045032702323035051",
                      "000030117020200530350331",
                      "314110030202044433134530",
                      "230101001001120324181012",
                      "032113046305652011241120",
                      "445542332550031435325014",
                      "210564351162010441101040",
                      "117500113030021011124021",
                      "210142271104120032011120",
                      "010022026202123061681515",
                      "000111510020203042500202",
                      "024402036211433113601044",
                      "001031063221122221422014",
                      "214003173003413230300132",
                      "200320160110120110003432",
                      "110361011147471440203501"
                    }),
                new Output(
                    new String[] {
                      "-------------------X----",
                      "---X---------------X----",
                      "--XX---XX-XXXX-XX--X----",
                      "X-XXXX-XXXXXXXXXX-XXX--X",
                      "X-XXXXXXXXXXXXXXXXXXXXXX",
                      "XXXXXXXXXXXXXXXXXXXXXXXX",
                      "XXXXXXXXXXXXXXXXXXXXXXXX",
                      "XXXXXXXXXXXXXXXXXXXXXXXX",
                      "XXXXXXXXXXXXXXXXXXXXXXXX"
                    })));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertArrayEquals(output.result, new CityScape().draw(input.topView));
        });
  }
}