 import java.util.Scanner;
public class chl11{
    public static void main(String a[]){
        System.out.println("This is a Reverse Number Program");
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number:- ");
        int number=input.nextInt();
        int rev=reverse(number);
        if(rev==number){
            System.out.println("The Number is polidrom");
        }
        else{
            System.out.println("The Number is not polidrom");
        }

    }
    public static int reverse(int num){
        int rev=0;
        while(num>0){
            int digit=num%10;
            rev=rev*10+digit;
            num=num/10;
        }
        return rev;
   }

}
