package lab_exercies;

import java.util.Scanner;

public class multiplcation_FL1 {
    public static void main(String[] args){
        System.out.println("Hey welcome again ");
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number:-");
        int num=input.nextInt();
        int i=1;
        while(i<11){
            System.out.println(num*i);
            i++;
        }


    }
}
