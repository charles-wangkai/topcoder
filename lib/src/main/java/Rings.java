import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Rings {
  public int score(String[] board, int[] moves) {
    int N = board.length;

    Set<Integer> moveSet = Arrays.stream(moves).boxed().collect(Collectors.toSet());

    boolean[][] selected = new boolean[N][N];
    for (int r = 0; r < N; ++r) {
      String[] fields = board[r].split(" ");
      for (int c = 0; c < N; ++c) {
        selected[r][c] = moveSet.contains(Integer.parseInt(fields[c]));
      }
    }

    int result = computeScore(selected);

    selected = shiftDown(selected);
    result += computeScore(selected);

    selected = shiftRight(selected);
    result += computeScore(selected);

    return result;
  }

  int computeScore(boolean[][] selected) {
    int N = selected.length;

    int result = 0;
    for (int ring = 1,
            minR = (N - 1) / 2,
            maxR = minR + (1 - N % 2),
            minC = (N - 1) / 2,
            maxC = minC + (1 - N % 2);
        minR >= 0;
        ++ring, --minR, ++maxR, --minC, ++maxC) {
      if (isRingSelected(selected, minR, maxR, minC, maxC)) {
        result += ring;
      }
    }

    return result;
  }

  boolean isRingSelected(boolean[][] selected, int minR, int maxR, int minC, int maxC) {
    return IntStream.rangeClosed(minC, maxC).allMatch(c -> selected[minR][c] && selected[maxR][c])
        && IntStream.rangeClosed(minR, maxR).allMatch(r -> selected[r][minC] && selected[r][maxC]);
  }

  boolean[][] shiftDown(boolean[][] selected) {
    int N = selected.length;

    boolean[][] result = new boolean[N][N];
    for (int r = 0; r < N; ++r) {
      for (int c = 0; c < N; ++c) {
        result[r][c] = selected[Math.floorMod(r - 1, N)][c];
      }
    }

    return result;
  }

  boolean[][] shiftRight(boolean[][] selected) {
    int N = selected.length;

    boolean[][] result = new boolean[N][N];
    for (int r = 0; r < N; ++r) {
      for (int c = 0; c < N; ++c) {
        result[r][c] = selected[r][Math.floorMod(c - 1, N)];
      }
    }

    return result;
  }
}
