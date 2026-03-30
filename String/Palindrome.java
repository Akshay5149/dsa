class Palindrome {
  public static void main(String[] args) {
    String str = "madam";
    boolean palindrome = true;
    for (int i = 0; i < str.length() / 2; i++) {
      if (str.charAt(i) != str.charAt(str.length() - 1 - i)) {
        palindrome = false;
        break;
      }
    }
    if (palindrome) {
      System.out.println("The String is Palindrome");
    } else {
      System.out.println("The String is not Palindrome");
    }

  }
}