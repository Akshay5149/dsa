class Solution {
    public static void main(String[] args) {
        int nums[] ={-1,-2,-3,-4,3,2,1};
        int demo = arraySign(nums);
        System.out.println(demo);
    }

    public static int arraySign(int[] nums) {
        int negativeCount = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                return 0;
            }

            if (nums[i] < 0) {
                negativeCount++;
            }
        }

        if (negativeCount % 2 == 0) {
            return 1;
        } else {
            return -1;
        }

    }
}