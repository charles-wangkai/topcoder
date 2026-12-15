import java.util.Arrays;

public class Maps {
  public int maxOverlap(String[] map1, String[] map2) {
    char[][] squares1 = buildSquares(map1);
    char[][] squares2 = buildSquares(map2);

    int result = 0;
    for (int i = 0; i < 4; ++i) {
      result = Math.max(result, computeMaxOverlap(squares1, squares2));
      squares2 = rotate(squares2);
    }

    return result;
  }

  int computeMaxOverlap(char[][] squares1, char[][] squares2) {
    int row1 = squares1.length;
    int col1 = squares1[0].length;

    int row2 = squares2.length;
    int col2 = squares2[0].length;

    int result = 0;
    for (int rOffset = -row2 + 1; rOffset <= row1 - 1; ++rOffset) {
      for (int cOffset = -col2 + 1; cOffset <= col1 - 1; ++cOffset) {
        int minR1 = Math.max(0, rOffset);
        int minC1 = Math.max(0, cOffset);
        int maxR1 = Math.min(row1 - 1, rOffset + row2 - 1);
        int maxC1 = Math.min(col1 - 1, cOffset + col2 - 1);

        int minR2 = Math.max(0, -rOffset);
        int minC2 = Math.max(0, -cOffset);
        int maxR2 = Math.min(row2 - 1, -rOffset + row1 - 1);
        int maxC2 = Math.min(col2 - 1, -cOffset + col1 - 1);

        if (Arrays.deepEquals(
            getSubSquares(squares1, minR1, minC1, maxR1, maxC1),
            getSubSquares(squares2, minR2, minC2, maxR2, maxC2))) {
          result = Math.max(result, (maxR1 - minR1 + 1) * (maxC1 - minC1 + 1));
        }
      }
    }

    return result;
  }

  char[][] getSubSquares(char[][] squares, int minR, int minC, int maxR, int maxC) {
    int row = maxR - minR + 1;
    int col = maxC - minC + 1;

    char[][] result = new char[row][col];
    for (int r = 0; r < row; ++r) {
      for (int c = 0; c < col; ++c) {
        result[r][c] = squares[minR + r][minC + c];
      }
    }

    return result;
  }

  char[][] buildSquares(String[] map) {
    int row = map.length;
    int col = map[0].length();

    char[][] result = new char[row][col];
    for (int r = 0; r < row; ++r) {
      for (int c = 0; c < col; ++c) {
        result[r][c] = map[r].charAt(c);
      }
    }

    return result;
  }

  char[][] rotate(char[][] squares) {
    int row = squares[0].length;
    int col = squares.length;

    char[][] result = new char[row][col];
    for (int r = 0; r < row; ++r) {
      for (int c = 0; c < col; ++c) {
        result[r][c] = squares[c][row - 1 - r];
      }
    }

    return result;
  }
}
