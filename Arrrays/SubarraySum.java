class SubarraySum {
  public static void main(String[] args) {
    int arr[] = { -2, -3, 4, -1, -2, 1, 5, -3 };
    demo(arr);

  }

  public static void demo(int arr[]) {
    int maxSum=Integer.MIN_VALUE;

    for (int i = 0; i < arr.length; i++) {
      int start = i;
      for (int j = i; j < arr.length; j++) {
        int end = j;
        int sum = 0;

        for (int k = start; k <= end; k++) {
          sum += arr[k];
        }
        maxSum = Math.max(sum, maxSum);
      }
    }
    System.out.println(maxSum);
  }
}