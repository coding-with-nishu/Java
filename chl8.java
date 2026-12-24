import java.util.Scanner;
public class chl8 {
    public static void main(String a[]) {
        System.out.println("This is a prime number program");
        Scanner input=new Scanner(System.in);
        System.out.print("Enter 1st number:- ");
        int num1=input.nextInt();
       int prime=prime(num1);
       if(prime==1){
           System.out.println("This is a prime number"+ num1);
       }
       else {
           System.out.println("The is  not a prime number:- " + num1);
       }
    }
    public static int prime(int a){
        int prime =1;
        for(int i=2;i<a;i++){
            if(a % i == 0){
                prime=0;
                break;
            }
        }
        return prime;
    }
}