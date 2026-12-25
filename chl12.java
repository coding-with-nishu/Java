import java.util.Scanner;
public class chl12 {
 public static void main(String a[]){
     System.out.println("This is a star pattren program ");
     Scanner input=new Scanner(System.in);
     System.out.print("Enter a number");
     int num=input.nextInt();
     Starp1(num);
     Starp2(num);
     Starp3(num);

 }
 public static void Starp1(int a){
     for(int i=1;i<=a;i++){
         for(int j=1;j<=i;j++){
             System.out.print("*");
         }
         System.out.println("");
     }
 }
    public static void Starp2(int a){
        for(int i=1;i<=a;i++){
            for(int j=a;j>=i;j--){
                System.out.print("*");
            }
            System.out.println("");
        }
    }
    public static void Starp3(int a){
        for(int i=1;i<=a;i++){
            for(int j = 1; j <= a - i; j++)
            {
                System.out.print("  ");
            }
            for(int j=1;j<=i;j++){

                System.out.print("* ");
            }
           System.out.println("");
        }
    }

}
