import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Cities {
  public int length(String[] dict) {
    Element[] elements =
        Arrays.stream(dict)
            .map(s ->
                new Element(
                    Character.toLowerCase(s.charAt(0)),
                    Character.toLowerCase(s.charAt(s.length() - 1))))
            .toArray(Element[]::new);

    Set<State> dp = new HashSet<>();
    for (int i = 0; i < elements.length; ++i) {
      dp.add(new State(1 << i, i, false));

      if (elements[i].left == elements[i].right) {
        dp.add(new State(1 << i, i, true));
      }
    }

    int result = 0;
    while (!dp.isEmpty()) {
      ++result;

      Set<State> nextDp = new HashSet<>();
      for (State state : dp) {
        if (state.restricted) {
          for (int i = 0; i < elements.length; ++i) {
            if (((state.mask >> i) & 1) == 0
                && elements[i].left == elements[state.lastIndex].right) {
              nextDp.add(new State(state.mask + (1 << i), i, false));
            }
          }
        } else {
          int index = 0;
          while (index != elements.length
              && (((state.mask >> index) & 1) == 1
                  || elements[index].left != elements[state.lastIndex].right
                  || elements[index].left != elements[index].right)) {
            ++index;
          }

          if (index != elements.length) {
            nextDp.add(new State(state.mask + (1 << index), index, true));
          }
        }
      }

      dp = nextDp;
    }

    return result;
  }

  record Element(char left, char right) {}

  record State(int mask, int lastIndex, boolean restricted) {}
}
