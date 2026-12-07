import java.util.Scanner;
class triangle {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        double base=input.nextDouble();
        double height= input.nextDouble();
        double Area=0.5*base*height;
        System.out.println("The Area of Triangle is  :"+(Area));
    }
}
