public class MethodOverload {
public static void printsum(int x,int y)
{
    int z=x+y;
    System.out.println(z);
}
public static void printsum(int x,int y,int w)
{
    int z=x+y+w;
    System.out.println(z);
}

    public static void main(String[] args) {
        printsum(5,7);
        printsum(5,6,8);
    }


}
