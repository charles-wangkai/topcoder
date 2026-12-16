import java.util.Arrays;

public class Olympics {
  public int getScore(int[] scores) {
    return Arrays.stream(scores).sum()
        - Arrays.stream(scores).min().getAsInt()
        - Arrays.stream(scores).max().getAsInt();
  }
}
