import java.util.Arrays;

public class ArrayApi {
    public static void main(String[] args) {

        int[] a = {2, 6, 7, 3, 5};
        Arrays.sort(a);
        for (int x : a) {
            System.out.println(x + " ");

        }
        System.out.println();

        int b[] = new int[a.length];
        System.arraycopy(a, 0, b, 0, a.length);
        for (int x : b) {
            System.out.println(x + " ");

        }
        System.out.println();
        b[4]=0;
        for (int x : a) {
            System.out.println(x + " ");

        }
        System.out.println("elemntes 5 found at position "+Arrays.binarySearch(a,5));
        Arrays.fill(b,1);
        for (int x : b) {
            System.out.println(x + " ");

        }
    }

}
