package Stack;

import java.util.Scanner;

public class Simple {
  static Scanner sc = new Scanner(System.in);
  static int max = 100;
  static int data[] = new int[max];
  static int top = -1;

  public int isEmpty() {
    if (top == -1) {
      return 1;
    } else {
      return 0;
    }
  }

  public int isFull() {
    if (top == max - 1) {
      return 1;
    } else {
      return 0;
    }
  }

  public void push() {
    if (isFull() == 0) {
      int x;
      System.out.println("The Enter your number!!");
      x = sc.nextInt();
      top = top + 1;
      data[top] = x;
      System.out.println("The insert are SuccessFully!!");
    } else {
      System.out.println("The stack are OverFlow!!!");

    }
  }

  public void pop() {
    if (isEmpty() == 0) {
      int x;
      x = data[top];
      top = top - 1;
      System.out.println("The delete are Element are " + x);
    } else {
      System.out.println("The stack are Empty!! ");

    }
  }

  public void display() {
    if (top == -1) {
      System.out.println("The stack are Empty");
    } else {
      for (int i = top; i >= 0; i--) {
        System.out.println(data[i]);
      }
    }
  }

  public static void main(String[] args) {
    Simple s1 = new Simple();
    int choice;
    do {
      System.out.println("Stack are operations");
      System.out.println("1.PUSH");
      System.out.println("2.POP");
      System.out.println("3.display");
      System.out.println("4.EXIT");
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
          s1.display();
        case 4:
          break;
        default:
          System.out.println("The invalid choice!!!");
          break;
      }

    } while (choice != 4);

  }
}
