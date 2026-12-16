import static java.util.Map.entry;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class SetComparison {
  static final Relation EQUIVALENT_RELATION = (a, b) -> a instanceof Set<?> aSet && aSet.equals(b);
  static final Relation SUBSET_RELATION =
      (a, b) -> a instanceof Set<?> aSet && b instanceof Set<?> bSet && bSet.containsAll(aSet);

  static final Map<String, Relation> NAME_TO_RELATION =
      Map.ofEntries(
          entry("MEMBER", (a, b) -> b instanceof Set<?> bSet && bSet.contains(a)),
          entry("EQUIVALENT", EQUIVALENT_RELATION),
          entry("SUBSET", SUBSET_RELATION),
          entry(
              "PROPER SUBSET",
              (a, b) -> SUBSET_RELATION.check(a, b) && !EQUIVALENT_RELATION.check(a, b)),
          entry(
              "POWERSET",
              (a, b) -> {
                if (b instanceof Set<?> bSet) {
                  List<?> elements = List.copyOf(bSet);

                  return IntStream.range(0, 1 << elements.size())
                      .mapToObj(mask ->
                          IntStream.range(0, elements.size())
                              .filter(i -> ((mask >> i) & 1) == 1)
                              .mapToObj(elements::get)
                              .collect(Collectors.toSet()))
                      .collect(Collectors.toSet())
                      .equals(a);
                }

                return false;
              }),
          entry(
              "EQUIPOTENT",
              (a, b) ->
                  a instanceof Set<?> aSet
                      && b instanceof Set<?> bSet
                      && aSet.size() == bSet.size()));

  public String[] relation(String a, String b) {
    return NAME_TO_RELATION.keySet().stream()
        .filter(name -> NAME_TO_RELATION.get(name).check(parse(a), parse(b)))
        .sorted()
        .toArray(String[]::new);
  }

  Object parse(String s) {
    String[] tokens =
        Arrays.stream(s.replace("{", ",{,").replace("}", ",},").split(","))
            .filter(x -> !x.isEmpty())
            .toArray(String[]::new);

    Deque<Object> stack = new ArrayDeque<>();
    for (String token : tokens) {
      if (token.equals("}")) {
        Set<Object> set = new HashSet<>();
        while (true) {
          Object top = stack.pop();
          if (top.equals("{")) {
            break;
          }

          set.add(top);
        }

        stack.push(set);
      } else {
        stack.push(token);
      }
    }

    return stack.peek();
  }

  interface Relation {
    boolean check(Object a, Object b);
  }
}
