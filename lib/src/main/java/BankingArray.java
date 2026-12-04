public class BankingArray {
  public int addCost(int initialCapacity, int numAdds) {
    int result = 0;
    int capacity = initialCapacity;
    int rest = capacity;
    while (true) {
      if (numAdds > rest) {
        numAdds -= rest;
        result += rest + capacity;
        rest = capacity;
        capacity *= 2;
      } else {
        result += numAdds;

        break;
      }
    }

    return result;
  }
}
