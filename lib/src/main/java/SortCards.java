import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class SortCards {
  static final String[] VALUES = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};
  static final Map<String, Integer> VALUE_TO_INDEX =
      IntStream.range(0, VALUES.length).boxed().collect(Collectors.toMap(i -> VALUES[i], i -> i));

  static final char[] SUITS = {'D', 'C', 'H', 'S'};
  static final Map<Character, Integer> SUIT_TO_INDEX =
      IntStream.range(0, SUITS.length).boxed().collect(Collectors.toMap(i -> SUITS[i], i -> i));

  public String[] sort(String[] cards) {
    Element[] elements =
        Arrays.stream(cards)
            .map(card -> {
              String[] fields = card.split(" ");
              String value = fields[0];
              char suit = fields[1].charAt(0);
              int deckNumber = Integer.parseInt(fields[2]);

              return new Element(VALUE_TO_INDEX.get(value), SUIT_TO_INDEX.get(suit), deckNumber);
            })
            .toArray(Element[]::new);

    return IntStream.range(0, elements.length)
        .boxed()
        .sorted(
            Comparator.<Integer, Integer>comparing(i -> elements[i].valueIndex)
                .thenComparing(i -> elements[i].suitIndex)
                .thenComparing(i -> elements[i].deckNumber))
        .map(i -> cards[i])
        .toArray(String[]::new);
  }

  record Element(int valueIndex, int suitIndex, int deckNumber) {}
}
