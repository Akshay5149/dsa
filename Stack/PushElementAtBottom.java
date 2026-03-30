package Stack;

import java.util.Stack;

public class PushElementAtBottom {
  public static void AtBottomElement(Stack<Integer> list, int data) {
    if (list.isEmpty()) {
      list.push(data);
      return;
    }
    int top = list.pop();
    AtBottomElement(list, data);
    list.push(top);
  }

  public static void main(String[] args) {
    Stack<Integer> list = new Stack<>();
    list.push(1);
    list.push(2);
    list.push(3);
    AtBottomElement(list, 4);
    System.out.println(list);
  }

}
