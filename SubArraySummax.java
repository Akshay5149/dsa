//kadanes Algorithms
public class SubArraySummax {
  public static void main(String[] args) {
    int arr[] = { 3, -4, 5, 4, -1, 7, -8 };
    demo(arr);

  }

  public static void demo(int arr[]) {
    int curr = 0;
    int max = Integer.MIN_VALUE;
    for (int i = 0; i < arr.length; i++) {
      curr += arr[i];
      max = Math.max(curr, max);
      if (curr < 0) {
        curr = 0;
      }
    }
    System.out.println("Max subArrays of sum " + max);
  }

}
