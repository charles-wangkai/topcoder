public class VowelGame {
  public int countVowels(String input) {
    return (int) input.chars().filter(c -> "aeiou".indexOf(c) != -1).count();
  }
}
