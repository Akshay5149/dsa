package TwopointerApproach;

import java.util.*;

public class TwoSum {
  public static void main(String[] args) {
    int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
    int target = 5;
    Sum(arr, target);

  }
  public static void Sum(int arr[], int target) {
    
    int start = 0;
    int last = arr.length - 1;
    int sum = 0;
    while (start < last) {
      sum = arr[start] + arr[last];

      if (sum == target) {
        System.out.println("(" + start + "," + last + ")");
      }

      if (sum < target) {
        start++;
      } else {
        last--;
      }
    }
  }

}
