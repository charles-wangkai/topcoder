public class Fishin {
  public int maxFish(String[] lake) {
    int row = lake.length;
    int col = lake[0].length();

    int result = 0;
    for (int r = 0; r < row; ++r) {
      for (int c = 0; c < col; ++c) {
        int fishCount = 0;
        for (int dr = -1; dr <= 1; ++dr) {
          for (int dc = -1; dc <= 1; ++dc) {
            int adjR = r + dr;
            int adjC = c + dc;
            if ((dr != 0 || dc != 0)
                && adjR >= 0
                && adjR < row
                && adjC >= 0
                && adjC < col
                && lake[adjR].charAt(adjC) == '#') {
              ++fishCount;
            }
          }
        }

        result = Math.max(result, fishCount);
      }
    }

    return result;
  }
}
