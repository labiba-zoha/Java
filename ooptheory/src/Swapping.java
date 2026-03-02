import java.util.Scanner;

public class Swapping {
    public int a,b;
}
class Swappingtester{
    public  static void swap(Swapping st)
    {
        int temp;
        temp=st.a;
        st.a= st.b;
        st.b=temp;
    }

    public static void main(String[] args) {
        Swapping sn=new Swapping();
        Scanner input=new Scanner(System.in);
        sn.a=input.nextInt();
        sn.b=input.nextInt();
        System.out.println("before swapping = "+sn.a+" "+sn.b);
        swap(sn);
        System.out.println("after swapping= "+sn.a+" "+sn.b);
    }
}
