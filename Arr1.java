import java.util.Scanner;
public class Arr1 {
    public static void main(String a[]){
        System.out.println("This is a array program for find sum or average of element in array");
        int [] arr1={21,54,75,64,87};
        
        int sum_of_array=sum(arr1);
        System.out.println(sum_of_array);
        System.out.println("Avg_of_array is:-" +(double)sum_of_array/arr1.length);
    }
    public static int sum(int[] arr1){
        int i=0;
        int sum=0;
        while(i<arr1.length){
           sum+=arr1[i];
           i++;
        }
        return sum;
    }
       }

