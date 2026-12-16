import java.util.stream.IntStream;

public class Checkbook {
  public int[] reconcile(int[] checks, int yourBalance, int statementBalance) {
    return IntStream.range(0, 1 << checks.length)
        .filter(mask ->
            IntStream.range(0, checks.length)
                    .filter(i -> ((mask >> i) & 1) == 0)
                    .map(i -> checks[i])
                    .sum()
                == statementBalance - yourBalance)
        .mapToObj(mask ->
            IntStream.range(0, checks.length)
                .filter(i -> ((mask >> i) & 1) == 1)
                .map(i -> checks[i])
                .toArray())
        .findAny()
        .orElse(new int[] {-1});
  }
}
