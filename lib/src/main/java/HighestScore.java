import java.util.Arrays;

public class HighestScore {
  public int bestFive(int[] scores, int limit) {
    return (int) Arrays.stream(scores).filter(score -> score > limit).count() / 5;
  }
}
