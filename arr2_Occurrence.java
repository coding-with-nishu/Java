import java.util.Scanner;
public class arr2_Occurrence {
    public static void main(String a[]){
        Scanner input =new Scanner(System.in);
        System.out.println("This is use for check the Occurrence of a number in Array ");
        int[] numbers = ArrayUtility.inputArray();
        System.out.print("Enter a number");
        int num=input.nextInt();
        int count=counting(num ,numbers);
        System.out.print("The Occerrence of this number is:- "+count);
    }
    public static int counting(int a,int[] Arr) {
        int count = 0;
        for (int i = 0; i < Arr.length; i++) {
            if (a == Arr[i]) {
                count++;
            }
        }
        return count;
        }
}


