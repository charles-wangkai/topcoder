import java.util.Arrays;

public class TransFill {
  static final int SIZE = 26;
  static final int[] R_OFFSETS = {-1, 0, 1, 0};
  static final int[] C_OFFSETS = {0, 1, 0, -1};

  public String[] fill(String[] canvas, int row, int column, String[] rules, char fillColor) {
    int height = canvas.length;
    int width = canvas[0].length();

    boolean[][] colorMatrix = new boolean[SIZE][SIZE];
    for (int i = 0; i < SIZE; ++i) {
      colorMatrix[i][i] = true;
    }
    for (String rule : rules) {
      char color1 = rule.charAt(0);
      char color2 = rule.charAt(4);

      colorMatrix[color1 - 'A'][color2 - 'A'] = true;
    }
    for (int k = 0; k < SIZE; ++k) {
      for (int i = 0; i < SIZE; ++i) {
        for (int j = 0; j < SIZE; ++j) {
          colorMatrix[i][j] |= colorMatrix[i][k] && colorMatrix[k][j];
        }
      }
    }

    boolean[][] filled = new boolean[height][width];
    search(filled, canvas, canvas[row].charAt(column), colorMatrix, row, column);

    char[][] result = new char[height][width];
    for (int r = 0; r < height; ++r) {
      for (int c = 0; c < width; ++c) {
        result[r][c] = filled[r][c] ? fillColor : canvas[r].charAt(c);
      }
    }

    return Arrays.stream(result).map(String::valueOf).toArray(String[]::new);
  }

  void search(
      boolean[][] filled, String[] canvas, char color, boolean[][] colorMatrix, int r, int c) {
    int height = canvas.length;
    int width = canvas[0].length();

    filled[r][c] = true;

    for (int i = 0; i < R_OFFSETS.length; ++i) {
      int adjR = r + R_OFFSETS[i];
      int adjC = c + C_OFFSETS[i];
      if (adjR >= 0
          && adjR < height
          && adjC >= 0
          && adjC < width
          && !filled[adjR][adjC]
          && colorMatrix[color - 'A'][canvas[adjR].charAt(adjC) - 'A']) {
        search(filled, canvas, color, colorMatrix, adjR, adjC);
      }
    }
  }
}
