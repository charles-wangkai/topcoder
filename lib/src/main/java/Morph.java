// https://oi-wiki.org/math/numerical/gauss/

public class Morph {
  public double coordSum(int[] x, int[] y, int[] newx, int[] newy, int px, int py) {
    double[][] matrix = {
      {x[0], y[0], 1, 0, 0, 0, newx[0]},
      {0, 0, 0, x[0], y[0], 1, newy[0]},
      {x[1], y[1], 1, 0, 0, 0, newx[1]},
      {0, 0, 0, x[1], y[1], 1, newy[1]},
      {x[2], y[2], 1, 0, 0, 0, newx[2]},
      {0, 0, 0, x[2], y[2], 1, newy[2]}
    };
    double[] c = gaussElimination(matrix);

    double newpx = c[0] * px + c[1] * py + c[2];
    double newpy = c[3] * px + c[4] * py + c[5];

    return newpx + newpy;
  }

  double[] gaussElimination(double[][] matrix) {
    int N = matrix.length;

    for (int c = 0; c < N; ++c) {
      swap(matrix, c, findR(matrix, c));

      double factor = matrix[c][c];
      for (int c1 = 0; c1 < matrix[c].length; ++c1) {
        matrix[c][c1] /= factor;
      }

      for (int r = 0; r < N; ++r) {
        if (r != c) {
          double f = matrix[r][c];
          for (int c1 = 0; c1 < matrix[r].length; ++c1) {
            matrix[r][c1] -= matrix[c][c1] * f;
          }
        }
      }
    }

    double[] result = new double[N];
    for (int i = 0; i < result.length; ++i) {
      result[i] = matrix[i][N];
    }

    return result;
  }

  void swap(double[][] matrix, int r1, int r2) {
    double[] temp = matrix[r1];
    matrix[r1] = matrix[r2];
    matrix[r2] = temp;
  }

  int findR(double[][] matrix, int c) {
    int result = c;
    for (int r = c + 1; r < matrix.length; ++r) {
      if (Math.abs(matrix[r][c]) > Math.abs(matrix[result][c])) {
        result = r;
      }
    }

    return result;
  }
}
