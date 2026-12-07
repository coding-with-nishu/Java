import java.util.Scanner;
class arithmetics {
    public static void main(String[] a){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter two number");
        double num1=input .nextDouble();
        double num2=input.nextDouble();
        System.out.println("The sum of both number is :"+ (num1+num2));
        System.out.println("The Subtraction of both number is :" + (num1-num2));
        System.out.println("The multiplaction is :"+(num1*num2));
        System.out.println("The division is :"+(num1/num2));
        System.out.println("The rim is :"+(num1%num2));



    }
}
