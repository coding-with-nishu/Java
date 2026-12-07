import java.util.Scanner;
class compund {
    public static void main(String[] a){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter principal");
        System.out.println("Enter Time");
        System.out.println("Enter Rate");
        int p =input.nextInt();
        int t=input.nextInt();
        int R=input.nextInt();
        System.out.println("The compount interest is "+(p*(1+R/100)^t));

    }
}
