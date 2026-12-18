import java.util.Comparator;
import java.util.stream.IntStream;

public class GuessPeas {
  public String winner(int[] guess, String[] name, int peas) {
    return name[
        IntStream.range(0, guess.length)
            .boxed()
            .min(Comparator.comparing(i -> Math.abs(guess[i] - peas)))
            .get()];
  }
}
