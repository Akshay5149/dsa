class Singlesortedarrayelement {
  public static void main(String[] args) {
    int arr[] = { 1, 1, 3, 3, 4, 4, 5, 8 };

  }

  public static int demo(int arr[]) {
    int start = 0;
    int end = arr.length - 1;
    while (start <= end) {
      int mid = start + (end - start) / 2;
      if (arr[mid - 1] != arr[mid] && arr[mid] != arr[mid + 1]) {
        return arr[mid];
      }

      if (mid % 2 == 0) {
        if (arr[mid - 1] != arr[mid]) {
          start = mid + 1;
        } else {
          end = mid - 1;
        }
      } else {
        if (arr[mid + 1] != arr[mid]) {

        }

      }
    }
  }
}