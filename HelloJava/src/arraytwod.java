public class arraytwod {
    public static void main(String[] args) {
        int count=1;
        int [][]twoD = new int[4][];
        twoD[0] = new int[4];
        twoD[1] = new int[3];
        twoD[2] = new int[2];
        twoD[3] = new int[1];
        for(int i=0;i<twoD.length;i++)
        {
            for(int j=0;j<twoD[i].length;j++)
            {
                twoD[i][j]=count;
                count++;
            }
        }
        for(int [] x:twoD)
        {
            for(int y:x)
            {
                System.out.print(y +" ");
            }
            System.out.println( );
        }

    }
}
