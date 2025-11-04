public class Main {
    public static void main(String[] args) {
        int[][] array = new int[3][];
        array[0] = new int[1];
        array[1] = new int[2];
        array[2] = new int[3];
        array[0][0] = 100;
        array[2][2] = 200;
/*
      int[][] array = {
              {100},
              {0,0},
              {0,0,200}
      };
*/
        System.out.println("array[0][0] : " + array[0][0]);
        System.out.println("array[1][0] : " + array[1][0]);
        System.out.println("array[1][1] : " + array[1][1]);
        System.out.println("array[2][0] : " + array[2][0]);
        System.out.println("array[2][1] : " + array[2][1]);
        System.out.println("array[2][2] : " + array[2][2]);
        System.out.println("------------------");
        System.out.println("array.length : " + array.length);
        System.out.println("array[0].length : " + array[0].length);
        System.out.println("array[1].length : " + array[1].length);
        System.out.println("array[2].length : " + array[2].length);
    }
}
