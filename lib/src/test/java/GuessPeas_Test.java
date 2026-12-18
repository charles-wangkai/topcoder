import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class GuessPeas_Test {
  record Input(int[] guess, String[] name, int peas) {}

  record Output(String result) {}

  static List<Arguments> testCases() {
    List<Arguments> examples =
        List.of(
            Arguments.of(
                new Input(
                    new int[] {823, 637, 512, 783, 1073, 600},
                    new String[] {"Lars", "Jimmy", "Brett", "Mike", "Tom", "Jack"},
                    625),
                new Output("Jimmy")),
            Arguments.of(
                new Input(
                    new int[] {5729, 4509, 8639, 7203},
                    new String[] {"Joe", "Mary", "John", "Alice"},
                    7203),
                new Output("Alice")),
            Arguments.of(
                new Input(
                    new int[] {1, 10000},
                    new String[] {"MrUnderestimator", "MrOverestimator"},
                    5000),
                new Output("MrUnderestimator")),
            Arguments.of(
                new Input(new int[] {10}, new String[] {"Alone"}, 20), new Output("Alone")),
            Arguments.of(
                new Input(
                    new int[] {
                      6135, 8110, 4820, 4527, 5737, 8740, 8767, 6963, 5585, 4980, 4971, 6567, 5103,
                      9157, 9193, 6707, 7854, 6040, 7061, 5875, 9217, 6287, 6039, 4807, 7759, 9158,
                      6675, 5230, 6070, 5199, 7836
                    },
                    new String[] {
                      "tIRDqcUZyMwHxemLiikIKoUWflExrgaCXNy",
                      "qeYrTJemCdcuZVNQX",
                      "vnLCBIcsSrHXgyAyIgXgNiWk",
                      "BKgrfnWaWOLOyjJgAfDRgmOrUsciwhSmxKMOxq",
                      "gKWmgqcpcqQyuD",
                      "FqwGcwFfWvlXMVUiREnIuuiTeQLoNabEbiIGrUSX",
                      "mngVMLbdkrtSYvZNtKqaYELrfZhX",
                      "WJTqGjjdDfORVDfqOpCZibOmHOc",
                      "UACKKgvrrQvEKKCYpKZBxWhbjpxwKeAiHPnEucMZS",
                      "TcwtrjXOKiPSbYXikNKnVdpggLahJchNdVVLGuNopEquQBD",
                      "hOCYNcstBCcahosgzjwmGQHKABRXSJgWEXcybcuhGueBi",
                      "zztGRxiStiRCVCsTqlivayrdCYYnqFLurYYV",
                      "TUpGMEtYLKoOGtkFaMNR",
                      "vBBIWIViMfRwSZNbhzaforR",
                      "FwInIZggJLStzkwWvPhBTZdwRGOt",
                      "vtbmqwSbYENmhIQqVzUtdZwICcsRzrxYZpnxw",
                      "PrAR",
                      "AYKHEEShxwEdsnliepD",
                      "oCqBflbhcTheydTIaXlvAQxuZmuSEb",
                      "ELGevIHwHTSNVHldXufqDXRMxXgKZFPSJwbxVcWtkxmwQgaHQY",
                      "hJp",
                      "KCjocFaHFIOIczJQX",
                      "OIYsIZetzjGvGewkIdVIAgUsFdNbnhrCf",
                      "NwHkxDrOTuzzquSNGEbYTPFtSsYqsTAe",
                      "fbCKd",
                      "PvUVffGFPqFpJtOOqkyUi",
                      "eeeqUEShrNKHFWhovLtLBualgLqHH",
                      "GJrlURMeazjMyuQDiuc",
                      "RlTqf",
                      "EOxbDItCfVpBetpVbEn",
                      "pQCLSXiXJaSbNmvkCAHeVRrZqiWw"
                    },
                    8653),
                new Output("FqwGcwFfWvlXMVUiREnIuuiTeQLoNabEbiIGrUSX")));

    return Stream.of(examples).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(output.result, new GuessPeas().winner(input.guess, input.name, input.peas));
        });
  }
}