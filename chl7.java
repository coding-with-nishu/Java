import java.util.Scanner;
public class chl7 {
    public static void main(String a[]){
        System.out.println("This is a GCD program");
        Scanner input=new Scanner(System.in);
        System.out.print("Enter 1st nummber:- ");
        int num1=input.nextInt();
        System.out.print("Enter 2nd number:- ");
        int num2=input.nextInt();
        int Gcd =GCD(num1,num2);
        System.out.println("The GCD is "+Gcd);
    }
    public static int GCD(int a,int b){
        int gcd=0;
        for(int i=1;i<=a;i++){
            if(a%i==0 && b%i==0){
                gcd=i;
            }
        }
        return gcd;
    }
}
