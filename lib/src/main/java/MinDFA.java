// https://chatgpt.com/share/6b1a3952-5a98-83ec-81dc-20b5c09d15b0

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MinDFA {
  public int numStates(String expression) {
    return buildDFA(new NFA(expression));
  }

  int buildDFA(NFA nfa) {
    List<BitSet> states = new ArrayList<>();
    List<int[]> transitions = new ArrayList<>();
    List<Boolean> accepting = new ArrayList<>();

    Map<BitSet, Integer> stateToIndex = new HashMap<>();

    BitSet initial = new BitSet();
    initial.set(nfa.root.begin);
    nfa.closure(initial);

    stateToIndex.put(initial, 0);
    states.add(initial);

    for (int i = 0; i < states.size(); ++i) {
      int[] trans = new int[26];
      Arrays.fill(trans, -1);

      for (char c = 'a'; c <= 'z'; ++c) {
        BitSet next = nfa.move(states.get(i), c);
        if (!next.isEmpty()) {
          if (!stateToIndex.containsKey(next)) {
            stateToIndex.put(next, states.size());
            states.add(next);
          }

          trans[c - 'a'] = stateToIndex.get(next);
        }
      }

      transitions.add(trans);

      accepting.add(states.get(i).get(nfa.root.end));
    }

    int n = states.size();

    for (int i = 0; i < transitions.size(); ++i) {
      for (int j = 0; j < transitions.get(i).length; ++j) {
        if (transitions.get(i)[j] == -1) {
          transitions.get(i)[j] = n;
        }
      }
    }

    transitions.add(IntStream.range(0, 26).map(i -> n).toArray());
    accepting.add(false);

    return minimizeDfa(transitions, accepting);
  }

  int minimizeDfa(List<int[]> transitions, List<Boolean> accepting) {
    int n = transitions.size();
    int dead = n - 1;

    int[] groups = accepting.stream().mapToInt(acpt -> acpt ? 1 : 0).toArray();

    while (true) {
      int[] nextGroups = new int[n];
      Map<String, Integer> keyToNextGroup = new HashMap<>();
      int count = 0;
      for (int i = 0; i < n; ++i) {
        int[] groups_ = groups;
        int i_ = i;
        String key =
            IntStream.concat(
                    IntStream.of(groups[i]),
                    IntStream.range(0, 26).map(j -> groups_[transitions.get(i_)[j]]))
                .mapToObj(String::valueOf)
                .collect(Collectors.joining(","));

        if (!keyToNextGroup.containsKey(key)) {
          keyToNextGroup.put(key, count);
          ++count;
        }

        nextGroups[i] = keyToNextGroup.get(key);
      }

      if (Arrays.equals(nextGroups, groups)) {
        break;
      }

      groups = nextGroups;
    }

    int[] groups_ = groups;
    return (int) Arrays.stream(groups).filter(group -> group != groups_[dead]).distinct().count();
  }

  class NFA {
    String expression;
    int pos;
    List<List<Integer>> eps = new ArrayList<>();
    List<Map<Character, List<Integer>>> edges = new ArrayList<>();
    Fragment root;

    NFA(String expression) {
      this.expression = expression;

      root = parseUnion();
    }

    int getSize() {
      return eps.size();
    }

    int newState() {
      eps.add(new ArrayList<>());
      edges.add(new HashMap<>());

      return getSize() - 1;
    }

    void addEpsilon(int from, int to) {
      eps.get(from).add(to);
    }

    void addEdge(int from, int to, char c) {
      edges.get(from).putIfAbsent(c, new ArrayList<>());
      edges.get(from).get(c).add(to);
    }

    void closure(BitSet states) {
      Queue<Integer> queue = new ArrayDeque<>();

      int index = -1;
      while (true) {
        index = states.nextSetBit(index + 1);
        if (index == -1) {
          break;
        }

        queue.offer(index);
      }

      while (!queue.isEmpty()) {
        int head = queue.poll();
        for (int v : eps.get(head)) {
          if (!states.get(v)) {
            states.set(v);
            queue.offer(v);
          }
        }
      }
    }

    BitSet move(BitSet states, char c) {
      BitSet next = new BitSet();

      int u = -1;
      while (true) {
        u = states.nextSetBit(u + 1);
        if (u == -1) {
          break;
        }

        for (int to : edges.get(u).getOrDefault(c, List.of())) {
          next.set(to);
        }
      }

      closure(next);

      return next;
    }

    Fragment parseUnion() {
      Fragment result = parseConcat();

      while (pos != expression.length() && expression.charAt(pos) == '|') {
        ++pos;

        Fragment right = parseConcat();

        int s = newState();
        int t = newState();

        addEpsilon(s, result.begin);
        addEpsilon(s, right.begin);

        addEpsilon(result.end, t);
        addEpsilon(right.end, t);

        result = new Fragment(s, t);
      }

      return result;
    }

    Fragment parseConcat() {
      Fragment result = parseRepeat();

      while (pos != expression.length()
          && expression.charAt(pos) != ')'
          && expression.charAt(pos) != '|') {
        Fragment next = parseRepeat();

        addEpsilon(result.end, next.begin);

        result = new Fragment(result.begin, next.end);
      }

      return result;
    }

    Fragment parseRepeat() {
      Fragment result = parseAtom();

      if (pos != expression.length() && expression.charAt(pos) == '*') {
        ++pos;

        int s = newState();
        int t = newState();

        addEpsilon(s, result.begin);
        addEpsilon(s, t);

        addEpsilon(result.end, result.begin);
        addEpsilon(result.end, t);

        result = new Fragment(s, t);
      }

      return result;
    }

    Fragment parseAtom() {
      if (expression.charAt(pos) == '(') {
        ++pos;

        Fragment result = parseUnion();

        ++pos;

        return result;
      }

      char c = expression.charAt(pos);
      ++pos;

      int s = newState();
      int t = newState();

      addEdge(s, t, c);

      return new Fragment(s, t);
    }
  }

  record Fragment(int begin, int end) {}
}
