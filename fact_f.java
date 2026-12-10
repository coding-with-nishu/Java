package lab_exercies;
import java.util.Scanner;
public class fact_f {
    public static void main(String[] args){
        System.out.println("Hey");
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number:-");
        int Number=input.nextInt();
        int factoril=fact(Number);
        System.out.println("factoril of "+Number+" is:-"+(factoril));
    }
    public static int fact(int num)
    {
        int fact=1;
        int i=1;
        while(i<=num){
            fact=fact*i;
            i++;
        }
        return fact;
    }
}
