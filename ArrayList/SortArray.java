package ArrayList;

import java.util.*;

public class SortArray {
  public static void main(String[] args) {
    ArrayList<Integer> list = new ArrayList<>();
    list.add(10);
    list.add(40);
    list.add(39);
    list.add(20);

    System.out.println("The orignal ArrayList are" + list);
    Collections.sort(list);
    System.out.println("The After are element are sorted " + list);
  }

}
