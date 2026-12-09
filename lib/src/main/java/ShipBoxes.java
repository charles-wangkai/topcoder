import java.util.stream.IntStream;

public class ShipBoxes {
  public int bestCost(int[] box1, int[] box2) {
    int[][] aSidesArray = buildSidesArray(box1);
    int[][] bSidesArray = buildSidesArray(box2);

    int result = Integer.MAX_VALUE;
    for (int[] aSides : aSidesArray) {
      for (int[] bSides : bSidesArray) {
        result = Math.min(result, computeCost(aSides, bSides));
      }
    }

    return result;
  }

  int[][] buildSidesArray(int[] box) {
    return new int[][] {
      {box[0], box[1], box[2]},
      {box[0], box[2], box[1]},
      {box[1], box[0], box[2]},
      {box[1], box[2], box[0]},
      {box[2], box[0], box[1]},
      {box[2], box[1], box[0]}
    };
  }

  int computeCost(int[] aSides, int[] bSides) {
    int side1 = aSides[0] + bSides[0];
    int side2 = Math.max(aSides[1], bSides[1]);
    int side3 = Math.max(aSides[2], bSides[2]);

    int[] areas = IntStream.of(side1 * side2, side2 * side3, side3 * side1).sorted().toArray();

    return areas[0] * 4 + areas[1] * 2 + areas[2] * 2;
  }
}
