import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

public class TwentyOne {
  public int[] getBestOption(int lastNumber, int[] skillLevels) {
    Outcome outcome = search(new HashMap<>(), skillLevels, lastNumber, 0);

    return IntStream.range(0, outcome.sayNum).map(i -> lastNumber + 1 + i).toArray();
  }

  Outcome search(Map<State, Outcome> cache, int[] skillLevels, int lastNumber, int index) {
    State state = new State(lastNumber, index);
    if (!cache.containsKey(state)) {
      Rational[][] nextLoseChances = new Rational[3][skillLevels.length];
      for (int i = 0; i < nextLoseChances.length; ++i) {
        if (lastNumber + 1 + i >= 21) {
          Arrays.fill(nextLoseChances[i], new Rational(0, 1));
          nextLoseChances[i][index] = new Rational(1, 1);
        } else {
          nextLoseChances[i] =
              search(cache, skillLevels, lastNumber + 1 + i, (index + 1) % skillLevels.length)
                  .loseChances;
        }
      }

      Outcome outcome;
      if (skillLevels[index] == 0) {
        Rational[] loseChances = new Rational[skillLevels.length];
        Arrays.fill(loseChances, new Rational(0, 1));

        for (int i = 0; i < nextLoseChances.length; ++i) {
          for (int j = 0; j < nextLoseChances[i].length; ++j) {
            loseChances[j] =
                Rational.add(
                    loseChances[j],
                    new Rational(
                        nextLoseChances[i][j].numer,
                        nextLoseChances[i][j].denom * nextLoseChances.length));
          }
        }

        outcome = new Outcome(-1, loseChances);
      } else {
        int bestSay = 0;
        for (int i = 1; i < nextLoseChances.length; ++i) {
          if (Rational.compare(nextLoseChances[i][index], nextLoseChances[bestSay][index]) < 0) {
            bestSay = i;
          }
        }

        outcome = new Outcome(bestSay + 1, nextLoseChances[bestSay]);
      }

      cache.put(state, outcome);
    }

    return cache.get(state);
  }

  record State(int lastNumber, int index) {}

  record Outcome(int sayNum, Rational[] loseChances) {}

  static class Rational {
    int numer;
    int denom;

    Rational(int numer, int denom) {
      int g = gcd(numer, denom);

      this.numer = numer / g;
      this.denom = denom / g;
    }

    int gcd(int x, int y) {
      return (y == 0) ? x : gcd(y, x % y);
    }

    static Rational add(Rational r1, Rational r2) {
      return new Rational(r1.numer * r2.denom + r2.numer * r1.denom, r1.denom * r2.denom);
    }

    static int compare(Rational r1, Rational r2) {
      return Integer.compare(r1.numer * r2.denom, r2.numer * r1.denom);
    }
  }
}
