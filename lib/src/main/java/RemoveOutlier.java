import java.util.Comparator;
import java.util.stream.IntStream;

public class RemoveOutlier {
  public String remove(String[] S) {
    return S[
        IntStream.range(0, S.length)
            .boxed()
            .max(Comparator.<Integer, Integer>comparing(i -> S[i].length()).thenComparing(i -> i))
            .get()];
  }
}
