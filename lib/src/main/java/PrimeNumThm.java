import java.util.Arrays;
import java.util.stream.IntStream;

public class PrimeNumThm {
  public int howMany(int lower, int upper) {
    boolean[] primes = new boolean[upper + 1];
    Arrays.fill(primes, true);

    for (int i = 2; i < primes.length; ++i) {
      if (primes[i]) {
        for (int j = i * 2; j < primes.length; j += i) {
          primes[j] = false;
        }
      }
    }

    return (int) IntStream.rangeClosed(lower, upper).filter(i -> primes[i]).count();
  }
}
