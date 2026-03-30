package String;

class Solution {
  public String reverseWords(String s) {
    char[] arr = s.toCharArray();
    reverse(arr, 0, arr.length - 1);

    int start = 0;
    for (int i = 0; i <= arr.length; i++) {
      if (i == arr.length || arr[i] == ' ') {
        reverse(arr, start, i - 1);
        start = i + 1;

      }

    }
    return new String(arr);
  }

  public static void reverse(char[] arr, int left, int right) {
    while (left < right) {
      char temp = arr[left];
      arr[left] = arr[right];
      arr[right] = temp;

      left++;
      right--;

    }
  }

  public static void main(String[] args) {
    String str = "java programing";
    Solution s1 = new Solution();
    System.out.println(s1.reverseWords(str));

  }
}