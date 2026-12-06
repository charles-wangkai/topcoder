import java.util.Arrays;

public class Color {
  public int min(int N, int[] sequence) {
    return search(sequence, new int[N], 0);
  }

  int search(int[] sequence, int[] colors, int index) {
    if (index == colors.length) {
      return getColorNum(sequence, colors);
    }

    int result = Integer.MAX_VALUE;
    for (int color = 0; color <= index; ++color) {
      colors[index] = color;
      result = Math.min(result, search(sequence, colors, index + 1));
    }

    return result;
  }

  int getColorNum(int[] sequence, int[] colors) {
    for (int diff : sequence) {
      for (int i = 0; i + diff < colors.length; ++i) {
        if (colors[i] == colors[i + diff]) {
          return Integer.MAX_VALUE;
        }
      }
    }

    return (int) Arrays.stream(colors).distinct().count();
  }
}
