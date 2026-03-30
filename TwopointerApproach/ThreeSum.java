package TwopointerApproach;

import java.util.Arrays;

public class ThreeSum {
  public static void main(String[] args) {
    int nums[] = { 0, 1, 1, -1, -4 };
    int target = 3;
    demo(nums, target);
  }

  public static void demo(int nums[], int target) {
    Arrays.sort(nums);
    int sum = 0;
    for (int i = 0; i < nums.length; i++) {
      int j = i + 1;
      int k = nums.length - 1;

      while (j < k) {
        sum = nums[i] + nums[j] + nums[k];
        if (sum < target) {
          j++;
        } else {
          k--;
        }
        if (sum == target) {
          System.out.println("(" + i + "," + j + "," + k + ")");
        }

      }
    }
  }
}
