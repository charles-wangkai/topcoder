import java.util.Arrays;

public class FencePosts {
  public int number(String[] field) {
    char[][] grid = enlarge(extend(field));

    int row = grid.length;
    int col = grid[0].length;
    for (int r = 0; r < row; ++r) {
      for (int c = 0; c < col; ++c) {
        if (grid[r][c] == '#') {
          if (grid[r - 2][c] == '.') {
            grid[r - 1][c - 1] = '+';
            grid[r - 1][c] = '+';
            grid[r - 1][c + 1] = '+';
          }
          if (grid[r][c + 2] == '.') {
            grid[r - 1][c + 1] = '+';
            grid[r][c + 1] = '+';
            grid[r + 1][c + 1] = '+';
          }
          if (grid[r + 2][c] == '.') {
            grid[r + 1][c - 1] = '+';
            grid[r + 1][c] = '+';
            grid[r + 1][c + 1] = '+';
          }
          if (grid[r][c - 2] == '.') {
            grid[r - 1][c - 1] = '+';
            grid[r][c - 1] = '+';
            grid[r + 1][c - 1] = '+';
          }
        }
      }
    }

    int result = 0;
    for (int r = 0; r < row; ++r) {
      for (int c = 0; c < col; ++c) {
        if (grid[r][c] == '+') {
          ++result;
        }
      }
    }

    return result;
  }

  char[][] enlarge(char[][] grid) {
    int row = grid.length;
    int col = grid[0].length;

    char[][] result = new char[row * 2 - 1][col * 2 - 1];
    for (int r = 0; r < row; ++r) {
      for (int c = 0; c < col; ++c) {
        result[r * 2][c * 2] = grid[r][c];
      }
    }

    return result;
  }

  char[][] extend(String[] field) {
    int row = field.length;
    int col = field[0].length();

    char[][] result = new char[row + 2][col + 2];
    for (int r = 0; r < result.length; ++r) {
      Arrays.fill(result[r], '.');
    }
    for (int r = 0; r < row; ++r) {
      for (int c = 0; c < col; ++c) {
        result[r + 1][c + 1] = field[r].charAt(c);
      }
    }

    return result;
  }
}
