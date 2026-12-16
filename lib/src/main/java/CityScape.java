import java.util.Arrays;

public class CityScape {
  public String[] draw(String[] topView) {
    int row = 9;
    int col = topView[0].length();

    int[] heights = new int[col];
    for (String line : topView) {
      for (int i = 0; i < heights.length; ++i) {
        heights[i] = Math.max(heights[i], line.charAt(i) - '0');
      }
    }

    char[][] result = new char[row][col];
    for (int r = 0; r < row; ++r) {
      Arrays.fill(result[r], '-');
    }
    for (int c = 0; c < col; ++c) {
      for (int i = 0; i < heights[c]; ++i) {
        result[row - 1 - i][c] = 'X';
      }
    }

    return Arrays.stream(result).map(String::valueOf).toArray(String[]::new);
  }
}
