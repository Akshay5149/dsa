public class Binary {
  public static void main(String[] args) {
    int arr[] = { 1, 2, 3, 4, 5, 6, 7 };
    int target = 2;
    int result = demo(arr, target);
    if (result == -1) {
      System.out.println("The element are not found!!!");
    } else {
      System.out.println("The element are found " + result);
    }
  }

  public static int demo(int arr[], int target) {
    int low = 0;
    int high = arr.length - 1;
    while (low <= high) {
      int mid = low + high / 2;
      if (arr[mid] == target) {
        return mid;
      } else if (arr[mid] < target) {
        low = mid + 1;
      } else {
        high = mid - 1;
      }
    }
    return -1;
  }

}
