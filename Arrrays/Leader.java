class Leader {
  public static void main(String[] args) {
    int arr[] = { 10, 22, 12, 3, 0, 6 };
    demo(arr);
  }

  public static void demo(int arr[]) {
    for (int i = 0; i < arr.length; i++) {
      boolean leader = true;
      for (int j = i + 1; j < arr.length; j++) {
        if (arr[j] > arr[i]) {
          leader = false;
          break;
        }

      }
      if (leader == true) {
        System.out.println(arr[i]);
      }
    }
  }
}