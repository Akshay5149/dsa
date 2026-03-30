package ArrayList;

import java.util.*;

public class Simpleoperation {
  public static void main(String[] args) {
    ArrayList<Integer> list = new ArrayList<>();

    list.add(10);
    list.add(20);
    list.add(30);
    list.add(40);
    list.add(50);
    System.out.println("The orignal arrayList" + list);

    // remove
    list.remove(0);
    System.out.println("The remove arrayList" + list);

    // get
    int result = list.get(1);
    System.out.println("The result are " + result);

    // conatins
    boolean demo = list.contains(10);
    System.out.println("The elemet are not present " + demo);

    // set

    list.set(0, 10);
    System.out.println("The final arrayList" + list);

    //size
    System.out.println(list.size());
  }
}
