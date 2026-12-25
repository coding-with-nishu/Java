import java.util.Scanner;
public class chl10 {
    public static void main(String a[]) {
        System.out.println("This is  fibonacci series program");
        Scanner input =new Scanner(System.in);
        System.out.print("Enter the number");
        int number=input.nextInt();
        fibonacci(number);
    }
    public static void fibonacci(int a){
        if (a<0 || a==0){
            System.out.println("0");
        }
        else {
            int num1 = 0;
            int num2 = 1;
            System.out.println(num1);
            System.out.println(num2);
            while (num1 + num2 <= a) {
                int num3 = num1 + num2;
                System.out.println(num3 + "");
                num1 = num2;
                num2 = num3;
            }
        }
    }
}
