import java.util.Arrays;

public class ArraySort {
    public static void main(String[] args) {
        int[] num={1,3,4,5,6};
        Arrays.sort(num);
        for(int i=0;i<num.length;i++)
        {
            System.out.println(num[i]);
        }
        System.out.println();
        for(int i= num.length-1;i>=0;i--)
        {
            System.out.println(num[i]);
        }


    }
}
