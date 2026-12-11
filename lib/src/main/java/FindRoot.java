// https://chatgpt.com/share/6b1b3216-328c-83ec-9d16-f86cfb6e7b99

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;

public class FindRoot {
  static final double EPSILON = 1e-12;
  static final int ITERATION_NUM = 100;

  public double largest(int[] coeff) {
    List<Double> roots = findRoots(Arrays.stream(coeff).asDoubleStream().toArray());

    return roots.isEmpty() ? 0 : roots.getLast();
  }

  List<Double> findRoots(double[] p) {
    if (p.length != 1 && p[p.length - 1] == 0) {
      return findRoots(removeTrailingZeros(p));
    }

    if (p.length == 1) {
      return List.of();
    }

    double bound =
        1
            + IntStream.range(0, p.length - 1)
                .mapToDouble(i -> Math.abs(p[i] / p[p.length - 1]))
                .max()
                .getAsDouble();

    double[] derivative =
        IntStream.range(0, p.length - 1).mapToDouble(i -> (i + 1) * p[i + 1]).toArray();

    double[] points =
        DoubleStream.concat(
                DoubleStream.concat(
                    DoubleStream.of(-bound),
                    findRoots(derivative).stream().mapToDouble(Double::doubleValue)),
                DoubleStream.of(bound))
            .toArray();

    List<Double> roots = new ArrayList<>();
    boolean[] isRoot = new boolean[points.length];

    for (int i = 1; i < points.length - 1; ++i) {
      if (isZero(p, points[i])) {
        roots.add(points[i]);
        isRoot[i] = true;
      }
    }

    for (int i = 0; i < points.length - 1; ++i) {
      double lower = points[i];
      double upper = points[i + 1];
      if (!isRoot[i]
          && !isRoot[i + 1]
          && Math.signum(evaluate(p, lower)) != Math.signum(evaluate(p, upper))) {
        for (int iter = 0; iter < ITERATION_NUM; ++iter) {
          double middle = (lower + upper) / 2;
          if (Math.signum(evaluate(p, middle)) == Math.signum(evaluate(p, lower))) {
            lower = middle;
          } else {
            upper = middle;
          }
        }

        roots.add((lower + upper) / 2);
      }
    }

    Collections.sort(roots);

    return roots;
  }

  double evaluate(double[] p, double x) {
    double result = 0;
    for (int i = p.length - 1; i >= 0; --i) {
      result = result * x + p[i];
    }

    return result;
  }

  boolean isZero(double[] p, double x) {
    double value = evaluate(p, x);
    double scale = evaluate(Arrays.stream(p).map(Math::abs).toArray(), Math.abs(x));

    return Math.abs(value) <= EPSILON * Math.max(1, scale);
  }

  double[] removeTrailingZeros(double[] p) {
    int length = p.length;
    while (length != 1 && p[length - 1] == 0) {
      --length;
    }

    return Arrays.copyOf(p, length);
  }
}
