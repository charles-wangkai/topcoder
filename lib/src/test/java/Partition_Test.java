import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class Partition_Test {
  record Input(String[] busses, int capacity, int boards) {}

  record Output(int result) {}

  static List<Arguments> testCases() {
    List<Arguments> crafted =
        List.of(
            Arguments.of(
                new Input(new String[] {"32 CPU MEMORY", "16 CPU GRAPHICS"}, 2, 2), new Output(16)),
            Arguments.of(
                new Input(
                    new String[] {"32 CPU MEMORY", "16 CPU GRAPHICS", "8 MEMORY GRAPHICS"}, 2, 2),
                new Output(24)),
            Arguments.of(
                new Input(
                    new String[] {
                      "64 CPU MEMORY", "32 CPU GRAPHICS", "16 MEMORY GRAPHICS", "8 CPU DISK"
                    },
                    2,
                    2),
                new Output(56)));

    return Stream.of(crafted).flatMap(List::stream).toList();
  }

  @ParameterizedTest
  @MethodSource("testCases")
  void test(Input input, Output output) {
    assertTimeoutPreemptively(
        Duration.ofSeconds(2),
        () -> {
          assertEquals(
              output.result, new Partition().mincut(input.busses, input.capacity, input.boards));
        });
  }
}