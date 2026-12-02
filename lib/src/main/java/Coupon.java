import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Coupon {
  public String getItem(String[] purchases, String coupon) {
    Set<String> candidates = null;
    for (String purchase : purchases) {
      Map<String, Integer> itemToCount = new HashMap<>();
      int couponCount = 0;

      String[] fields =
          Arrays.stream(purchase.split(" ")).filter(s -> !s.isEmpty()).toArray(String[]::new);
      for (String field : fields) {
        if (Character.isLetter(field.charAt(0))) {
          itemToCount.put(field, itemToCount.getOrDefault(field, 0) + 1);
        } else if (field.equals(coupon)) {
          ++couponCount;
        }
      }

      if (couponCount != 0) {
        int couponCount_ = couponCount;
        candidates =
            intersect(
                candidates,
                itemToCount.keySet().stream()
                    .filter(item -> itemToCount.get(item) >= couponCount_)
                    .collect(Collectors.toSet()));
      }
    }

    return (candidates == null || candidates.size() != 1)
        ? "unknown"
        : candidates.iterator().next();
  }

  Set<String> intersect(Set<String> candidates, Set<String> items) {
    return (candidates == null)
        ? items
        : candidates.stream().filter(items::contains).collect(Collectors.toSet());
  }
}
