public class TopoView {
  public int[] getPeak(String[] topo, int x, int y, String direction) {
    int farthestX = x;
    int farthestY = y;
    while (true) {
      int nextFarthestX = farthestX;
      int nextFarthestY = farthestY;
      if (direction.equals("North")) {
        --nextFarthestY;
      } else if (direction.equals("East")) {
        ++nextFarthestX;
      } else if (direction.equals("South")) {
        ++nextFarthestY;
      } else {
        --nextFarthestX;
      }

      if (!canSee(topo, x, y, farthestX, farthestY, nextFarthestX, nextFarthestY)) {
        break;
      }

      farthestX = nextFarthestX;
      farthestY = nextFarthestY;
    }

    return new int[] {farthestX, farthestY};
  }

  boolean canSee(
      String[] topo,
      int x,
      int y,
      int farthestX,
      int farthestY,
      int nextFarthestX,
      int nextFarthestY) {
    if (!(nextFarthestX >= 0
        && nextFarthestX < topo[0].length()
        && nextFarthestY >= 0
        && nextFarthestY < topo.length)) {
      return false;
    }
    if (farthestX == x && farthestY == y) {
      return true;
    }

    return (topo[nextFarthestY].charAt(nextFarthestX) - topo[y].charAt(x))
            * computeDistance(x, y, farthestX, farthestY)
        >= (topo[farthestY].charAt(farthestX) - topo[y].charAt(x))
            * computeDistance(x, y, nextFarthestX, nextFarthestY);
  }

  int computeDistance(int x1, int y1, int x2, int y2) {
    return Math.abs(x1 - x2) + Math.abs(y1 - y2);
  }
}
