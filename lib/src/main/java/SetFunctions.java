import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class SetFunctions {
  public int[] operate(int[] set1, int[] set2, String op) {
    Set<Integer> s1 = Arrays.stream(set1).boxed().collect(Collectors.toSet());
    Set<Integer> s2 = Arrays.stream(set2).boxed().collect(Collectors.toSet());

    IntStream values;
    if (op.equals("UNION")) {
      values = IntStream.concat(Arrays.stream(set1), Arrays.stream(set2));
    } else if (op.equals("SYMDIFF")) {
      values =
          IntStream.concat(
              Arrays.stream(set1).filter(x -> !s2.contains(x)),
              Arrays.stream(set2).filter(x -> !s1.contains(x)));
    } else if (op.equals("INTERSECTION")) {
      values = Arrays.stream(set1).filter(s2::contains);
    } else {
      values = Arrays.stream(set1).filter(x -> !s2.contains(x));
    }

    return values.distinct().sorted().toArray();
  }
}
