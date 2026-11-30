public class LeanTo {
  static final int ITERATION_NUM = 100;

  public String height(int extHt, int livingWidth, int storageRoof) {
    double lower = 0;
    double upper = extHt;
    for (int i = 0; i < ITERATION_NUM; ++i) {
      double middle = (lower + upper) / 2;
      if (square(middle) + square(middle * livingWidth / (extHt - middle)) > square(storageRoof)) {
        upper = middle;
      } else {
        lower = middle;
      }
    }

    String result = "%.4f".formatted((lower + upper) / 2);
    if (result.startsWith("0")) {
      result = result.substring(1);
    }

    return result;
  }

  double square(double x) {
    return x * x;
  }
}
