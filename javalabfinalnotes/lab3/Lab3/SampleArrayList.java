import java.util.Scanner;
import java.util.ArrayList;
import java.lang.Math;
class SampleArrayList {
    public static int[] getEven(int[] nums){
        int count = 0;
        for(int a : nums){
            if(a%2==0){
                count++;
            }
        }
        int[] result = new int[count];
        int c = 0;
        for(int i = 0; i<nums.length; i++){
            if(nums[i]%2==0){
                result[c] = nums[i];
                c++;
            }
        }
        return result;
    }
    public static boolean isPrime(int n){
        if(n==0 || n==1){
            return false;
        }
        else{
            for(int i= 2; i<=Math.sqrt(n); i++){
                if(n%i==0){
                    return false;
                }
            }
            return true;
        }
    }
    public static ArrayList<Integer> getPrime(ArrayList<Integer> nums){
        ArrayList<Integer> result = new ArrayList<Integer>();
        for(Integer a : nums){
            if(isPrime(a)==true){
                result.add(a);
            }
        }
        return result;
    }
    public static void main(String[] args){
        // Scanner input = new Scanner(System.in);
        // ArrayList<Integer> numbers = new ArrayList<Integer>();
        // numbers.add(5);
        // numbers.add(10);
        // numbers.add(15);
        // numbers.add(1, 25);
        // numbers.add(4, 100);
        // System.out.println(numbers.get(3));
        // numbers.set(4, 58);
        // for(Integer a: numbers){
        //     System.out.println(a);
        // }
        // System.out.println("After deleting: ");
        // numbers.remove(0);
        // for(int i=0; i<numbers.size(); i++){
        //     System.out.println(numbers.get(i));
        // }
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        for(int i=0; i<10; i++){
            numbers.add((int)(Math.random()*100));
        }
        System.out.println("Original ArrayList: ");
        for(int i=0; i<numbers.size(); i++){
            System.out.println(numbers.get(i));
        }
        ArrayList<Integer> r = getPrime(numbers);
        System.out.println("Prime numbers are: ");
        for(int i=0; i<r.size(); i++){
            System.out.println(r.get(i));
        }
    }
}