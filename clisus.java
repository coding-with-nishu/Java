import java.util.Scanner;
class clisus {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        int c;
        int f=input.nextInt();
        System.out.println("Enter f");
        System.out.println("Enter fahrenheit");
        c=(f-32)*5/9;
        System.out.println("The temp in celsius"+c);
    }
}
