public class SearchroatedArrays {
  public static void main(String[] args) {
    int arr[] = { 3, 4, 5, 6, 7, 0, 1, 2 };
    int target = 11;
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
      int mid = low + (high - low) / 2;
      if (arr[mid] == target) {
        return mid;
      }

      if (arr[low] <= arr[mid]) {// left array are sorted
        if (arr[low] <= target && target <= arr[mid]) {
          high = mid - 1;
        } else {
          low = mid + 1;
        }
      } else {// right array soted
        if (arr[mid] <= target && target <= arr[high]) {
          low = mid + 1;
        } else {
          high = mid - 1;
        }

      }
    }
    return -1;
  }

}
