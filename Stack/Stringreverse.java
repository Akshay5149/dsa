package Stack;

import java.util.Stack;

public class Stringreverse {
  public static void printStackBotton(Stack<Integer> list, int data) {
    if (list.isEmpty()) {
      list.push(data);
      return;
    }
    int top = list.pop();
    printStackBotton(list, data);
    list.push(top);
  }

  public static void reverse(Stack<Integer> list) {
    if (list.isEmpty()) {
      return;
    }
    int top = list.pop();
    reverse(list);
    printStackBotton(list, top);
  }

  public static void print(Stack<Integer> list) {
    for (int i = list.size() - 1; i >= 0; i--) {
      System.out.print(list.get(i)+ " ");
    }
    System.out.println();
  }

  public static void main(String[] args) {
    Stack<Integer> list = new Stack<>();
    list.push(1);
    list.push(2);
    list.push(3);
    
    print(list);
    reverse(list);
    print(list);
  }

}
