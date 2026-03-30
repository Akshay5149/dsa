package Queue;

import java.util.Scanner;

public class Linear {
  int max = 100;
  int data[] = new int[max];
  int front = -1;
  int rear = -1;
  static Scanner sc = new Scanner(System.in);

  public int isEmpty() {
    if (rear == -1) {
      return 1;
    } else {
      return 0;
    }
  }

  public int isFully() {
    if (rear == max - 1) {
      return 1;
    } else {
      return 0;
    }

  }

  public void Insertion() {
    if (isFully() == 0) {
      int x;
      System.out.println("The insert elememt");
      x = sc.nextInt();
      if (rear == -1) {
        rear = front = 0;
        data[rear] = x;
        System.out.println("The Data inserted Queue");
      } else {
        rear = rear + 1;
        data[rear] = x;
        System.out.println("The Data inserted Queue");
      }

    } else {
      System.out.println("The queue is Full!!!");
    }
  }

  public void deletion() {
    if (isEmpty() == 0) {
      int x = data[front];
      if (front == rear) {
        front = rear = -1;
        System.out.println("The data delete" + x);
      } else {
        front = front + 1;
        System.out.println("The data deleted " + x);
      }
    } else {
      System.out.println("the ques are empty!!!");
    }
  }

  public void display() {
    if (front == -1) {
      System.out.println("the que are empty!!");
    } else {
      for (int i = front; i <= rear; i++) {
        System.out.println("The Queue Element are " + data[i]);
      }
    }
  }

  public static void main(String[] args) {
    Linear l1 = new Linear();
    int ch;
    do {
      System.out.println("The Queue operations");
      System.out.println("1. Insertion");
      System.out.println("2.deletions");
      System.out.println("3.Display");
      System.out.println("4.Exits");
      System.out.println("Enter your choice!!");
      ch = sc.nextInt();
      switch (ch) {
        case 1:
          l1.Insertion();
          break;
        case 2:
          l1.deletion();
          break;
        case 3:
          l1.display();
          break;
        case 4:
          break;
        default:
          System.out.println("The invalid Choice!!");
          break;
      }
    } while (ch != 4);
  }

}
