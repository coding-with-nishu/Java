import java.util.Scanner;
public class perimeter {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter Length");
        System.out.println("Enter breath");
        double length= input.nextDouble();
        double breath=input.nextDouble();
        double Area=2*length*breath;
        System.out.println("The perimter is :"+Area);

    }
}
