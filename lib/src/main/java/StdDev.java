import java.util.Arrays;

public class StdDev {
  public double stdDev(int[] nums) {
    double avg = Arrays.stream(nums).average().getAsDouble();

    return Math.sqrt(
        Arrays.stream(nums).mapToDouble(x -> (x - avg) * (x - avg)).sum() / nums.length);
  }
}
