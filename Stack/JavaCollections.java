package Stack;

import java.util.Stack;

public class JavaCollections {
  public static void main(String[] args) {
    Stack<Integer> list = new Stack<>();
    list.push(10);
    list.push(20);
    list.push(30);
    System.out.println("The stack are Element are" + list);
    list.pop();
    while (!list.isEmpty()) {
      System.out.println(list.peek());
      list.pop();
    }

  }

}
