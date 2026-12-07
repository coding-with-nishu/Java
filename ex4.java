package lab_exercies;
import java.util.Scanner;

public class ex4 {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your Name");
        String Name=input.nextLine();
        System.out.println("Enter a number");
        int Number=input.nextInt();
        int sum=1,i;
        for(i=1;i<=Number;i++){
            sum=sum*i;
        }
        System.out.println("the fact is" + sum);
    }
}
