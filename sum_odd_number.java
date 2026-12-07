package lab_exercies;
import java.util.Scanner;
public class sum_odd_number {
    public static void main(String[] args) {
        System.out.println("Hey welcome again ");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = input.nextInt();
        int sum = odd_Sum(num);
        System.out.println("The sum of 1 to " + num + "is =" + sum);
    }

    public static int odd_Sum(int num) {
        int i = 1;
        int sum = 0;
        while (i <= num) {
            if (i % 2!=0 ) {
                sum = sum + i;
            }
            i++;
        }
        return sum;
    }
}

