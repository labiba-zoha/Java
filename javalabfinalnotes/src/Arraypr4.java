import java.util.Scanner;

public class Arraypr4 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int x;
        int [] num= new int[101];
        while(true)
        {  x=input.nextInt();
            if(x==0)
            {
                break;
            }
            if(x>=1&&x<=100)
            {
                num[x]++;
            }

        }
        for(int i=1;i<=100;i++)
        {
            if(num[i]>0)
            {
                System.out.println( i +" "+num[i]);
            }
        }
    }
}
