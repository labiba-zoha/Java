package finalexam;

import java.util.Scanner;

public class Hell {
}


    class InvalidUserException extends Exception {
        InvalidUserException(String message) {
            super(message);
        }
    }

    class ExceptionDemo {
        void UserCheck(int age, int work_experience) throws InvalidUserException {
            if (age < 50) {
                throw new InvalidUserException("Ineligible for Elderly pension because of age");
            }
            else if (work_experience < 20) {
                throw new InvalidUserException("Ineligible for Elderly pension because of work experience");
            }
        }
    }


    class Main {
        public static void main(String args[]) {
            ExceptionDemo obj = new ExceptionDemo();

            Scanner input=new Scanner(System.in);

            try {
                System.out.println("Enter age:");
                int age = input.nextInt();
                System.out.println("Enter work experience:");
                int work_experience = input.nextInt();
                obj.UserCheck(age, work_experience);
            } catch (InvalidUserException e) {
                System.out.println("Caught the exception: " + e.getMessage());
            }

        }
    }


