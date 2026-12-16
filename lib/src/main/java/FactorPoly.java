import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FactorPoly {
  public String remove(String poly) {
    Term[] terms =
        Arrays.stream(poly.split("\\+"))
            .map(s -> {
              int[] fields = Arrays.stream(s.split("x\\^")).mapToInt(Integer::parseInt).toArray();
              int a = fields[0];
              int k = fields[1];

              return new Term(a, k);
            })
            .sorted(Comparator.comparing(Term::k))
            .toArray(Term[]::new);

    int[] polynomial = new int[terms[terms.length - 1].k + 1];
    for (Term term : terms) {
      polynomial[term.k] = term.a;
    }

    int firstIndex = 0;
    while (polynomial[firstIndex] == 0) {
      ++firstIndex;
    }

    int[] reduced =
        IntStream.range(firstIndex, polynomial.length).map(i -> polynomial[i]).toArray();

    int g = Arrays.stream(reduced).reduce(this::gcd).getAsInt();
    if (Integer.signum(g) != Integer.signum(reduced[reduced.length - 1])) {
      g *= -1;
    }

    int g_ = g;
    long[] coeffs = Arrays.stream(reduced).mapToLong(x -> x / g_).toArray();

    int aLimit = (int) coeffs[coeffs.length - 1];
    int bLimit = (int) Math.abs(coeffs[0]);

    for (int a = 1; a <= aLimit; ++a) {
      for (int b = -bLimit; b <= bLimit; ++b) {
        if (b != 0) {
          while (true) {
            long[] nextCoeffs = divide(coeffs, a, b);
            if (nextCoeffs == null) {
              break;
            }

            coeffs = nextCoeffs;
          }
        }
      }
    }

    long[] coeffs_ = coeffs;
    return IntStream.range(0, coeffs.length)
        .filter(i -> coeffs_[coeffs_.length - 1 - i] != 0)
        .mapToObj(i -> "%dx^%d".formatted(coeffs_[coeffs_.length - 1 - i], coeffs_.length - 1 - i))
        .collect(Collectors.joining("+"));
  }

  long[] divide(long[] coeffs, int a, int b) {
    if (coeffs.length == 1) {
      return null;
    }

    long[] rests = coeffs.clone();

    long[] result = new long[coeffs.length - 1];
    for (int i = 0; i < result.length; ++i) {
      if (rests[i] % b != 0) {
        return null;
      }

      result[i] = rests[i] / b;
      rests[i + 1] -= result[i] * a;
    }

    return (rests[rests.length - 1] == 0) ? result : null;
  }

  int gcd(int x, int y) {
    return (y == 0) ? x : gcd(y, x % y);
  }

  record Term(int a, int k) {}
}
