package lab_exercies;
import java.util.Scanner;
public class ex5 {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number");
        int number=input.nextInt();
        int a=0,b=1,c,i;
        System.out.println(a);
        System.out.println(b);
        for(i=2;i<number+1;i++){
            c=a+b;
            System.out.println(c);
            a=b;
            b=c;
        }
    }
}
