class SpiralMatrix {
  public static void main(String args[]) {
    int matrix[][] = {
        { 1, 2, 3, 4 },
        { 5, 6, 7, 8 },
        { 9, 10, 11, 12 },
        { 13, 14, 15, 16 }
    };
    demo(matrix);

  }

  public static void demo(int matrix[][]) {
    int n = matrix.length;
    int startrow = 0;
    int endrow = n - 1;
    int startcol = 0;
    int endcol = n - 1;
    while (startrow <= endrow && startcol <= endcol) {
      // top
      for (int j = startcol; j <= endcol; j++) {
        System.out.print(matrix[startrow][j] + " ");
      }
      // right
      for (int i = startcol + 1; i <= endrow; i++) {
        System.out.print(matrix[i][endcol] + " ");

      }
      // bottom
      for (int j = endcol - 1; j >= startcol; j--) {
        System.out.print(matrix[endrow][j] + " ");
      }
      // left
      for (int i = endrow - 1; i >= startcol + 1; i--) {
        System.out.print(matrix[i][startcol] + " ");
      }

      startrow++;
      startcol++;
      endrow--;
      endcol--;

    }
  }
}