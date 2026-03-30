import java.util.Arrays;

public class SignNum {
  public static void main(String[] args) {
    int nums[] = { 1, -2, 3, 5, -4, -6 };
    int ans[] = demo(nums);
    System.out.println(Arrays.toString(ans));
  }

  public static int[] demo(int nums[]) {
    int pos = 0;
    int neg = 1;
    int ans[] = new int[nums.length];
    for (int i = 0; i < nums.length; i++) {
      if (nums[i] < 0) {
        ans[neg] = nums[i];
        neg += 2;

      } else {
        ans[pos] = nums[i];
        pos += 2;
      }
    }
    return ans;
  }

}
