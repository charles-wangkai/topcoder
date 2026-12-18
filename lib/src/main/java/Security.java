public class Security {
  public int signalSecurity(String[] map, int x, int y, int range) {
    int row = map.length + 2;
    int col = map[0].length() + 2;

    int[][] levels = new int[row][col];
    for (int r = 1; r < row - 1; ++r) {
      for (int c = 1; c < col - 1; ++c) {
        levels[r][c] = map[r - 1].charAt(c - 1) - '0';
      }
    }

    int result = Integer.MAX_VALUE;
    for (int r = 0; r < row; ++r) {
      for (int c = 0; c < col; ++c) {
        if (isInRange(range, y + 1, x + 1, r, c)) {
          result = Math.min(result, levels[r][c]);
        }
      }
    }

    return result;
  }

  boolean isInRange(int range, int r1, int c1, int r2, int c2) {
    return (r1 - r2) * (r1 - r2) + (c1 - c2) * (c1 - c2) <= range * range;
  }
}
