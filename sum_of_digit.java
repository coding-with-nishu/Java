import java.util.Scanner;
public class sum_of_digit {
    public static void main() {
        System.out.println("Hey Welcome back to my code");
            System.out.println("Hey ");
            Scanner input = new Scanner(System.in);
            System.out.println("Enter the number:- ");
            int number = input.nextInt();
            int Sum = Sum_of_digit(number);
            System.out.println("Sum_Of_Digit of this number " + number + " is :-" + Sum);
        }
        public static int Sum_of_digit ( int num){
            int Sum_of_digit = 0;
            while (num > 0) {
                int digit = num % 10;
                num = num / 10;
                Sum_of_digit = Sum_of_digit + digit;
            }
            return Sum_of_digit;
        }
    }

