public class Calcutator {

        public int a;
        public int b;

        Calcutator(int firstNumber, int secondNumber){
            this.a = firstNumber;
            this.b = secondNumber;
        }

        public int sum(){
            return a + b;
        }

        public int subtract(){
            return a - b;
        }
    }

     class AdvancedCalculator extends Calcutator {
        public int[] numbers=new int[3];

        AdvancedCalculator(int firstNumber, int secondNumber, int[] numbers) {
            super(firstNumber, secondNumber);
            this.numbers = numbers;//refernce pass
        }

        @Override
        public int sum() {
            int sumOfFirstTwoNumbers = super.sum();
            int totalSum =0; //sumOfFirstTwoNumbers;
            for (int number : numbers) {
                totalSum += number;
            }
            return totalSum+sumOfFirstTwoNumbers;
        }
    }

     class maint {
        public static void main(String[] args) {
            AdvancedCalculator c = new AdvancedCalculator(1, 2, new int[]{3, 4, 5});
            System.out.println("Subtraction result: " + c.subtract());
            System.out.println("Summation result: " + c.sum());
        }
    }


