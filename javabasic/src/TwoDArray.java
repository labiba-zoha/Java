public class TwoDArray {
    public static void main(String[] args) {
        int[][] twod = new int[3][5];
        System.out.println(twod.length);
        System.out.println(twod[0].length);
        for (int i = 0; i < twod.length; i++) {
            for (int j = 0; j < twod[0].length; j++) {
                System.out.print(twod[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
        for (int []x:twod) {
            for (int y:x) {
                System.out.print(y+" ");

            }
            System.out.println();

        }
    }
}
