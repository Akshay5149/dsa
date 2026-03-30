class FirstandlastOccurance {
  public static void main(String args[]) {
    int arr[] = { 5, 7, 7, 8, 8, 10 };
    int target = 8;
    int ans[] = search(arr, target);
    System.out.println(ans[0] + "," + ans[1]);

  }

  public static int[] search(int arr[], int target) {
    int first = first(arr, target);
    int second = second(arr, target);
    return new int[] { first, second };
  }

  public static int first(int arr[], int target) {
    int ans = -1;
    int first = 0;
    int end = arr.length - 1;

    while (first <= end) {
      int mid = first + (end - first) / 2;

      if (arr[mid] == target) {
        ans = mid;
        end = mid - 1;
      } else if (arr[mid] < target) {
        first = mid + 1;
      } else {
        end = mid - 1;
      }
    }
    return ans;
  }

  public static int second(int arr[], int target) {
    int ans = -1;
    int first = 0;
    int end = arr.length - 1;

    while (first <= end) {
      int mid = first + (end - first) / 2;
      if (arr[mid] == target) {
        ans = mid;
        first = mid + 1;
      } else if (arr[mid] < target) {
        first = mid + 1;
      } else {
        end = mid - 1;
      }
    }
    return ans;
  }

}
