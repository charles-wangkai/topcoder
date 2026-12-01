import java.util.ArrayList;
import java.util.List;

public class ChessMoves {
  static final int SIZE = 8;

  public int[] number(String[] board) {
    char[][] grid = new char[SIZE][SIZE];
    for (int r = 0; r < SIZE; ++r) {
      for (int c = 0; c < SIZE; ++c) {
        grid[r][c] = board[r].charAt(c);
      }
    }

    return new int[] {computeValidMoveCount(grid, true), computeValidMoveCount(grid, false)};
  }

  int computeValidMoveCount(char[][] grid, boolean blackOrWhite) {
    return isInCheck(grid, !blackOrWhite)
        ? -1
        : (int)
            buildMoves(grid, blackOrWhite).stream()
                .filter(move -> !isInCheck(makeMove(grid, move), blackOrWhite))
                .count();
  }

  List<Move> buildMoves(char[][] grid, boolean blackOrWhite) {
    List<Move> moves = new ArrayList<>();
    for (int r = 0; r < SIZE; ++r) {
      for (int c = 0; c < SIZE; ++c) {
        if (grid[r][c] != '.' && Character.isUpperCase(grid[r][c]) == blackOrWhite) {
          if (Character.toLowerCase(grid[r][c]) == 'k') {
            for (int dr = -1; dr <= 1; ++dr) {
              for (int dc = -1; dc <= 1; ++dc) {
                int adjR = r + dr;
                int adjC = c + dc;
                if (adjR >= 0
                    && adjR < SIZE
                    && adjC >= 0
                    && adjC < SIZE
                    && (grid[adjR][adjC] == '.'
                        || Character.isUpperCase(grid[adjR][adjC])
                            != Character.isUpperCase(grid[r][c]))) {
                  moves.add(new Move(new Point(r, c), new Point(adjR, adjC)));
                }
              }
            }
          } else if (Character.toLowerCase(grid[r][c]) == 'q') {
            extend(grid, moves, r, c, -1, -1);
            extend(grid, moves, r, c, -1, 0);
            extend(grid, moves, r, c, -1, 1);
            extend(grid, moves, r, c, 0, 1);
            extend(grid, moves, r, c, 1, 1);
            extend(grid, moves, r, c, 1, 0);
            extend(grid, moves, r, c, 1, -1);
            extend(grid, moves, r, c, 0, -1);
          } else if (Character.toLowerCase(grid[r][c]) == 'n') {
            for (int dr = -2; dr <= 2; ++dr) {
              for (int dc = -2; dc <= 2; ++dc) {
                int adjR = r + dr;
                int adjC = c + dc;
                if (Math.abs(dr * dc) == 2
                    && adjR >= 0
                    && adjR < SIZE
                    && adjC >= 0
                    && adjC < SIZE
                    && (grid[adjR][adjC] == '.'
                        || Character.isUpperCase(grid[adjR][adjC])
                            != Character.isUpperCase(grid[r][c]))) {
                  moves.add(new Move(new Point(r, c), new Point(adjR, adjC)));
                }
              }
            }
          } else if (Character.toLowerCase(grid[r][c]) == 'b') {
            extend(grid, moves, r, c, -1, -1);
            extend(grid, moves, r, c, -1, 1);
            extend(grid, moves, r, c, 1, 1);
            extend(grid, moves, r, c, 1, -1);
          } else if (Character.toLowerCase(grid[r][c]) == 'r') {
            extend(grid, moves, r, c, -1, 0);
            extend(grid, moves, r, c, 0, 1);
            extend(grid, moves, r, c, 1, 0);
            extend(grid, moves, r, c, 0, -1);
          } else if (blackOrWhite) {
            if (r != SIZE - 1 && grid[r + 1][c] == '.') {
              moves.add(new Move(new Point(r, c), new Point(r + 1, c)));
            }
            if (r == 1 && grid[2][c] == '.' && grid[3][c] == '.') {
              moves.add(new Move(new Point(1, c), new Point(3, c)));
            }
            for (int dc : new int[] {-1, 1}) {
              int adjR = r + 1;
              int adjC = c + dc;
              if (adjR >= 0
                  && adjR < SIZE
                  && adjC >= 0
                  && adjC < SIZE
                  && grid[adjR][adjC] != '.'
                  && Character.isUpperCase(grid[adjR][adjC]) != Character.isUpperCase(grid[r][c])) {
                moves.add(new Move(new Point(r, c), new Point(adjR, adjC)));
              }
            }
          } else {
            if (r != 0 && grid[r - 1][c] == '.') {
              moves.add(new Move(new Point(r, c), new Point(r - 1, c)));
            }
            if (r == 6 && grid[5][c] == '.' && grid[4][c] == '.') {
              moves.add(new Move(new Point(6, c), new Point(4, c)));
            }
            for (int dc : new int[] {-1, 1}) {
              int adjR = r - 1;
              int adjC = c + dc;
              if (adjR >= 0
                  && adjR < SIZE
                  && adjC >= 0
                  && adjC < SIZE
                  && grid[adjR][adjC] != '.'
                  && Character.isUpperCase(grid[adjR][adjC]) != Character.isUpperCase(grid[r][c])) {
                moves.add(new Move(new Point(r, c), new Point(adjR, adjC)));
              }
            }
          }
        }
      }
    }

    return moves;
  }

  void extend(char[][] grid, List<Move> moves, int r, int c, int dr, int dc) {
    int toR = r;
    int toC = c;
    while (true) {
      toR += dr;
      toC += dc;

      if (!(toR >= 0 && toR < SIZE && toC >= 0 && toC < SIZE)
          || (grid[toR][toC] != '.'
              && Character.isUpperCase(grid[r][c]) == Character.isUpperCase(grid[toR][toC]))) {
        break;
      }

      moves.add(new Move(new Point(r, c), new Point(toR, toC)));

      if (grid[toR][toC] != '.') {
        break;
      }
    }
  }

  boolean isInCheck(char[][] grid, boolean blackOrWhite) {
    return buildMoves(grid, !blackOrWhite).stream()
        .anyMatch(move -> Character.toLowerCase(grid[move.to.r][move.to.c]) == 'k');
  }

  char[][] makeMove(char[][] grid, Move move) {
    char[][] result = new char[SIZE][];
    for (int r = 0; r < SIZE; ++r) {
      result[r] = grid[r].clone();
    }

    result[move.from.r][move.from.c] = '.';
    result[move.to.r][move.to.c] = grid[move.from.r][move.from.c];

    return result;
  }

  record Point(int r, int c) {}

  record Move(Point from, Point to) {}
}
