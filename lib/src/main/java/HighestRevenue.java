public class HighestRevenue {
  public int optimalPrice(int a, int b) {
    int maxRevenue = -1;
    int bestPrice = -1;
    for (int q = 0; ; ++q) {
      int p = a - b * q;
      if (p < 0) {
        break;
      }

      int revenue = p * q;
      if (revenue > maxRevenue || (revenue == maxRevenue && p > bestPrice)) {
        maxRevenue = revenue;
        bestPrice = p;
      }
    }

    return bestPrice;
  }
}
