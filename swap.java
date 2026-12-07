import java.util.Scanner;
class swap {
    public static void main(String[] args)
    {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the value of 1st number\nEnter the value of 2nd Number");
        int num1= input.nextInt();
        int num2=input.nextInt();
        int num3;
        num3=num1;
        num1=num2;
        num2=num3;
        System.out.println("After Swaping");
        System.out.println("Num1 is:"+num1+"\n"+"Num2 is :"+num2);
    }

}
