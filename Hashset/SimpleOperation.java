package Hashset;

import java.util.*;

public class SimpleOperation {
  public static void main(String[] args) {
    HashSet<Integer> set = new HashSet<>();
    set.add(10);
    set.add(20);
    set.add(30);
    set.add(40);
    set.add(10);

    if (set.contains(60)) {
      System.out.println("The element are contans");
    }
    System.out.println(set);

    // remove
    set.remove(10);
    System.out.println("The remove element are list" + set);

    // interator

    Iterator t1 = set.iterator();
    while (t1.hasNext()) {
      System.out.println(t1.next());

    }
  }

}
