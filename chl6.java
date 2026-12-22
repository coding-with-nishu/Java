import java.util.Scanner;
public class chl6 {
    public static void main(String a[]){
        System.out.println("This is a lcm program");
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number:- ");
        int num=input.nextInt();
        System.out.print("Enter 2nd number:- ");
        int num2=input.nextInt();
        int lcmis= lcm(num,num2);
        System.out.println("The lcm is "+lcmis);
    }
    public static int lcm(int a,int b) {
        int lcm = 0;
        for (int i = 1; i <= a * b; i++) {
            if (i % a == 0 && i % b == 0) {
                lcm = i;
                break;
            }

        }
        return lcm;
    }
}
