public class ColoringCount {
  static final int[] R_OFFSETS = {-1, 0, 1, 0};
  static final int[] C_OFFSETS = {0, 1, 0, -1};

  public int howMany(String[] input) {
    int row = input.length;
    int col = input[0].length();

    char[][] board = new char[row][col];
    for (int r = 0; r < row; ++r) {
      for (int c = 0; c < col; ++c) {
        board[r][c] = input[r].charAt(c);
      }
    }

    int result = 0;
    for (int r = 0; r < row; ++r) {
      for (int c = 0; c < col; ++c) {
        if (board[r][c] == '.') {
          fill(board, r, c);
          ++result;
        }
      }
    }

    return result;
  }

  void fill(char[][] board, int r, int c) {
    int row = board.length;
    int col = board[0].length;

    board[r][c] = 'X';

    for (int i = 0; i < R_OFFSETS.length; ++i) {
      int adjR = r + R_OFFSETS[i];
      int adjC = c + C_OFFSETS[i];
      if (adjR >= 0 && adjR < row && adjC >= 0 && adjC < col && board[adjR][adjC] == '.') {
        fill(board, adjR, adjC);
      }
    }
  }
}
