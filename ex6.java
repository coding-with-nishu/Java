package lab_exercies;
import java.util.Scanner;
public class ex6 {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number:-");
        int Number=input.nextInt();
        int i,sum=0;
        for(i=1;i<Number+1;i++){
            if(i%2==0){
                sum=sum+i;

            }
        }
        System.out.println("The sum of even number"+sum);
    }
}
