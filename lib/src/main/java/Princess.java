import java.util.OptionalInt;
import java.util.stream.IntStream;

public class Princess {
  public int husband(int[] suitors, int skip) {
    if (skip == 0) {
      return 1;
    }

    int maxSkipped = IntStream.range(0, skip).map(i -> suitors[i]).max().getAsInt();

    OptionalInt index =
        IntStream.range(skip, suitors.length).filter(i -> suitors[i] > maxSkipped).findFirst();

    return index.isPresent() ? (index.getAsInt() + 1) : suitors.length;
  }
}
