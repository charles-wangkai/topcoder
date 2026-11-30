import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

public class Checkout {
  public String price(String[] items) {
    int costSum = 0;
    Map<String, Integer> itemToCount = new HashMap<>();
    List<Coupon> coupons = new ArrayList<>();
    for (String s : items) {
      String[] fields = s.split(" ");
      if (fields[0].equals("Item:")) {
        String item = fields[1];
        int cost = Integer.parseInt(fields[2]);

        costSum += cost;
        itemToCount.put(item, itemToCount.getOrDefault(item, 0) + 1);
      } else {
        String[] its =
            (fields.length == 3) ? new String[] {fields[1]} : new String[] {fields[1], fields[2]};
        int savings = Integer.parseInt(fields[fields.length - 1]);

        coupons.add(new Coupon(its, savings));
      }
    }

    int totalCost =
        Math.max(
            0,
            costSum
                - IntStream.range(0, 1 << coupons.size())
                    .filter(mask -> {
                      Map<String, Integer> itemToNeeded = new HashMap<>();
                      for (int i = 0; i < coupons.size(); ++i) {
                        if (((mask >> i) & 1) == 1) {
                          for (String item : coupons.get(i).items) {
                            itemToNeeded.put(item, itemToNeeded.getOrDefault(item, 0) + 1);
                          }
                        }
                      }

                      return itemToNeeded.keySet().stream()
                          .allMatch(
                              item -> itemToCount.getOrDefault(item, 0) >= itemToNeeded.get(item));
                    })
                    .map(mask ->
                        IntStream.range(0, coupons.size())
                            .filter(i -> ((mask >> i) & 1) == 1)
                            .map(i -> coupons.get(i).savings)
                            .sum())
                    .max()
                    .getAsInt());

    return "$%d.%02d".formatted(totalCost / 100, totalCost % 100);
  }

  record Coupon(String[] items, int savings) {}
}
