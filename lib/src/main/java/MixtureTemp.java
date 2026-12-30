public class MixtureTemp {
  public double finalTemp(int[] A, int[] B) {
    int heat1 = A[0];
    int temperature1 = A[1];
    int gram1 = A[2];

    int heat2 = B[0];
    int temperature2 = B[1];
    int gram2 = B[2];

    return (double) (temperature1 * gram1 * heat1 + temperature2 * gram2 * heat2)
        / (gram1 * heat1 + gram2 * heat2);
  }
}
