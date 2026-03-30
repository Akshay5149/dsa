package Queue;

import java.util.LinkedList;
import java.util.Queue;

public class JavaCollections {
  public static void main(String[] args) {
    Queue<Integer> q1 = new LinkedList<>();
    q1.add(10);
    q1.add(20);
    q1.add(30);
    q1.add(40);
    while (!q1.isEmpty()) {
      System.out.println(q1.peek());
      q1.remove();
    }
  }

}
