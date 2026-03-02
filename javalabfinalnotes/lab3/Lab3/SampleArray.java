import java.util.Scanner;
import java.lang.Math;
class SampleArray {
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
    public static int[] getPrime(int[] nums){
        int count = 0;
        for(int a : nums){
            if(isPrime(a)==true){
                count++;
            }
        }
        int[] result = new int[count];
        int c = 0;
        for(int i = 0; i<nums.length; i++){
            if(isPrime(nums[i])==true){
                result[c] = nums[i];
                c++;
            }
        }
        return result;
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[10];
        for(int i=0; i<numbers.length; i++){
            // numbers[i] = input.nextInt();
            numbers[i] = (int)(Math.random()*100);
        }
        int[] r = getPrime(numbers);
        System.out.println("Prime numbers are: ");
        for(int i=0; i<r.length; i++){
            System.out.println(r[i]);
        }
        // System.out.println("Even numbers are (for each loop): ");
        // for(int a : numbers){
        //     if(a%2==0){
        //         System.out.println(a);
        //     }
        // }
    }
}