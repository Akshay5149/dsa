package Trees;

import java.util.LinkedList;
import java.util.Queue;

class BinaryTress {

  public static class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
      this.data = data;
      this.left = null;
      this.right = null;
    }
  }

  public static class BuildTrees {
    static int idx = -1;

    public static Node Build(int nodes[]) {
      idx++;

      if (nodes[idx] == -1) {
        return null;
      }
      Node newnode = new Node(nodes[idx]);
      newnode.left = Build(nodes);
      newnode.right = Build(nodes);
      return newnode;
    }

    public static void preorder(Node root) {
      if (root == null) {
        return;
      }
      System.out.print(root.data + " ");
      preorder(root.left);
      preorder(root.right);
    }

    public static void inorder(Node root) {
      if (root == null) {
        return;
      }

      inorder(root.left);
      System.out.print(root.data + " ");
      inorder(root.right);
    }

    public static void postorder(Node root) {
      if (root == null) {
        return;
      }
      postorder(root.left);
      postorder(root.right);
      System.out.print(root.data + " ");
    }

    // Level order

    public static void LevelOrder(Node root) {
      if (root == null) {
        return;
      }

      Queue<Node> q1 = new LinkedList<>();
      q1.add(root);
      q1.add(null);

      while (!q1.isEmpty()) {
        Node curr = q1.remove();
        if (curr == null) {
          System.out.println();
          if (q1.isEmpty()) {
            break;
          } else {
            q1.add(null);
          }
        } else {
          System.out.print(curr.data + " ");
          if (curr.left != null) {
            q1.add(curr.left);
          }
          if (curr.right != null) {
            q1.add(curr.right);
          }
        }

      }

    }

    // Height

    public static int height(Node root) {
      if (root == null) {
        return 0;
      }

      int left = height(root.left);
      int right = height(root.right);

      return Math.max(left, right) + 1;
    }

    public static int count(Node root) {
      if (root == null) {
        return 0;
      }
      int left = count(root.left);
      int right = count(root.right);
      return left + right + 1;
    }

    public static int Sum(Node root) {
      if (root == null) {
        return 0;
      }

      int left = Sum(root.left);
      int right = Sum(root.right);
      return left + right + root.data;
    }

    public static int Diameter(Node root) {
      if (root == null) {
        return 0;
      }

      int leftd = Diameter(root.left);
      int rightd = Diameter(root.right);

      int lh = height(root.left);
      int rh = height(root.right);
      int self = lh + rh + 1;
      return Math.max(self, Math.max(lh, rh));
    }

  }

  public static void main(String[] args) {
    BuildTrees t1 = new BuildTrees();
    int nodes[] = { 1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1 };
    Node root = t1.Build(nodes);
    // System.out.println(root.data);
    // t1.preorder(root);
    // t1.inorder(root);

    t1.LevelOrder(root);
    int demo = t1.height(root);
    System.out.println("The Height are " + demo);

    int result = t1.count(root);
    System.out.println("The Node of Count" + result);

    int SumTotal = t1.Sum(root);
    System.out.println("The Total sum  of :" + SumTotal);
    System.out.println(t1.Diameter(root));
  }

}