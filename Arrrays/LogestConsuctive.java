import java.util.Arrays;

public class LogestConsuctive {
  public static void main(String[] args) {
    int nums[] = { 1, 1, 1, 2, 3, 4, 100 };
    System.out.println((demo(nums)));
  }

  public static int demo(int nums[]) {

    if (nums.length == 0) {
      return 0;
    }
    Arrays.sort(nums);

    int log = 1;
    int count = 1;

    for (int i = 1; i < nums.length; i++) {
      if (nums[i] == nums[i - 1]) {
        continue;
      }

      if (nums[i] == nums[i - 1] + 1) {
        count++;
      } else {
        count = 1;
      }
      log = Math.max(count, log);
    }
    return log;
  }

}
