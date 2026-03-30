
import java.util.Arrays;

class MergeSort {
  public static void main(String[] args) {
    int arr[] = { 1, 4, 3, 2, 5, 7, 8, 9, 6,33,4,0,12,12,34,4,-1,5,5555555,555 };
    int demo[] = mergerSort(arr);
    System.out.println(Arrays.toString(demo));

  }

  static int[] mergerSort(int arr[]) {
    if (arr.length == 1) {
      return arr;
    }

    int mid = arr.length / 2;
    int left[] = mergerSort(Arrays.copyOfRange(arr, 0, mid));
    int right[] = mergerSort(Arrays.copyOfRange(arr, mid, arr.length));
    return merge(left, right);
  }

  static int[] merge(int first[], int second[]) {
    int mix[] = new int[first.length + second.length];
    int i = 0;
    int j = 0;
    int k = 0;
    while (i < first.length && j < second.length) {
      if (first[i] < second[j]) {
        mix[k] = first[i];
        i++;
      } else {
        mix[k] = second[j];
        j++;
      }
      k++;
    }

    while (i < first.length) {
      mix[k] = first[i];
      i++;
      k++;
    }

    while (j < second.length) {
      mix[k] = second[j];
      j++;
      k++;
    }
    return mix;

  }
}