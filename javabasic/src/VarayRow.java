public class VarayRow {
    public static void main(String[] args) {
        int[][] var = new int[3][];
        var[0] = new int[3];
        var[1] = new int[4];
        var[2] = new int[2];


        for (int i = 0; i < var.length; i++) {
            for (int j = 0; j < var[i].length; j++) {
                System.out.print(var[i][j] + " ");
            }
            System.out.println();

        }
    }
}
