import java.util.stream.IntStream;

public class PigLatin {
  public String transform(String word) {
    boolean[] vowels = new boolean[word.length()];
    for (int i = vowels.length - 1; i >= 0; --i) {
      char letter = word.charAt(i);
      if (letter == 'a'
          || letter == 'e'
          || letter == 'i'
          || letter == 'o'
          || letter == 'u'
          || (letter == 'y' && i != vowels.length - 1 && !vowels[i + 1])) {
        vowels[i] = true;
      }
    }

    int firstVowelIndex =
        IntStream.range(0, vowels.length).filter(i -> vowels[i]).findFirst().getAsInt();

    return "%s%say".formatted(word.substring(firstVowelIndex), word.substring(0, firstVowelIndex));
  }
}
