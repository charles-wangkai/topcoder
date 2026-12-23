public class MovinAround {
  static final int[] X_OFFSETS = {0, 1, 0, -1};
  static final int[] Y_OFFSETS = {1, 0, -1, 0};

  public double distance(String[] moves, int xinit, int yinit) {
    double result = 0;
    int direction = 0;
    int x = xinit;
    int y = yinit;
    for (String move : moves) {
      if (move.equals("Move Forward")) {
        x += X_OFFSETS[direction];
        y += Y_OFFSETS[direction];

        result = Math.max(result, computeDistance(xinit, yinit, x, y));
      } else {
        direction = (direction + 1) % X_OFFSETS.length;
      }
    }

    return result;
  }

  double computeDistance(int x1, int y1, int x2, int y2) {
    return Math.sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2));
  }
}
