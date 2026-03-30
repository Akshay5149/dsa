class Solution123 {
  public static int firstUniqChar(String s) {
    int[] freq = new int[26];
    char[] arr = s.toCharArray();
    for (int i = 0; i < arr.length; i++) {
      freq[arr[i]-'a']++;
    }
    for (int i = 0; i < arr.length; i++) {
      if (freq[arr[i] - 'a'] == 1) {
        return i;
      }
    }
    return -1;
  }

  public static void main(String[] args) {
    String s = "leetcode";
    System.out.println(firstUniqChar(s));
  }
}