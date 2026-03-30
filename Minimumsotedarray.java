public class Minimumsotedarray {
  public static void main(String[] args) {
    int nums[] = { 7, 8, 1, 02, 3, 4, 5, 6 };
    demo(nums);
  }

  public static void demo(int nums[]) {
    int ans = Integer.MAX_VALUE;
    int low = 0;
    int high = nums.length - 1;
    while (low <= high) {
      int mid = low + (high - low) / 2;


      
      if (nums[low] <= nums[mid]) {
        ans = Math.min(ans, nums[low]);
        low = mid + 1;

      } else {
        ans = Math.min(ans, nums[mid]);
        high = mid - 1;
      }
    }
    System.out.println(ans);
  }

}
