class TwoSumArray {
  public static void main(String args[]) {

    int arr[] = { 2, 6, 5, 8, 11 };
    int k = 14;
    sum(arr, k);
  }

  public static void sum(int arr[], int k) {
    for (int i = 0; i < arr.length; i++) {
      for (int j = i+1; j < arr.length; j++) {
        if (arr[i] + arr[j] == k) {
          System.out.println(arr[i] + "," + arr[j]);
        }
      }
    }
  }
}