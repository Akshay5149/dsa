package Stack;

import java.util.ArrayList;
import java.util.Scanner;

class ArrayList12 {
  static ArrayList<Integer> list = new ArrayList<>();
  static Scanner sc = new Scanner(System.in);
  // int top = -1;

  public int isEmpty() {
    if (list.size() == 0) {
      return 1;
    } else {
      return 0;
    }
  }

  public void push() {
    int x;
    System.out.println("Enter your number");
    x = sc.nextInt();
    list.add(x);
    System.out.println("The data insert sucessfully!!");
  }

  public void pop() {
    if (isEmpty() == 0) {
      int x;
      x = list.remove(list.size() - 1);
      System.out.println("The deleted Element are " + x);

    } else {
      System.out.println("The stack are empty!!");
    }
  }

  public void peek() {
    if (isEmpty() == 0) {
      int x = list.get(list.size() - 1);
      System.out.println("The top element are " + x);
    } else {
      System.out.println("The stack are Empty!!");

    }
  }

  public void display() {
    if (list.size() == 0) {
      System.out.println("The Stack are Empty");
    } else {
      for (int i = list.size() - 1; i >= 0; i--) {
        System.out.println(list.get(i));
      }
    }
  }

  public static void main(String[] args) {
    ArrayList12 s1 = new ArrayList12();
    int choice;
    do {
      System.out.println("Stack are operations");
      System.out.println("1.PUSH");
      System.out.println("2.POP");
      System.out.println("3.PEAK");
      System.out.println("4.display");
      System.out.println("5.EXIT");
      System.out.println("Enter your choice!!");
      choice = sc.nextInt();
      switch (choice) {
        case 1:
          s1.push();
          break;
        case 2:
          s1.pop();
          break;
        case 3:
          s1.peek();
          break;
        case 4:
          s1.display();
        case 5:
          break;
        default:
          System.out.println("The invalid choice!!!");
          break;
      }

    } while (choice != 5);

  }

}