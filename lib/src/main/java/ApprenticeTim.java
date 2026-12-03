import java.util.stream.IntStream;

public class ApprenticeTim {
  public String spellCast(String[] spellbook, String chant) {
    String result = "";
    int minMatchLength = Integer.MAX_VALUE;
    for (String spell : spellbook) {
      String[] fields = spell.split(" ");
      String name = fields[0];
      String[] magicWords =
          IntStream.range(1, fields.length).mapToObj(i -> fields[i]).toArray(String[]::new);

      int matchLength = computeMatchLength(chant, magicWords);
      if (matchLength < minMatchLength) {
        result = name;
        minMatchLength = matchLength;
      }
    }

    return result;
  }

  int computeMatchLength(String chant, String[] magicWords) {
    String[] words = chant.split(" ");

    int result = 0;
    for (String magicWord : magicWords) {
      while (result != words.length && !words[result].equals(magicWord)) {
        ++result;
      }
      if (result == words.length) {
        return Integer.MAX_VALUE;
      }

      ++result;
    }

    return result;
  }
}
