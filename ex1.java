package lab_exercies;

public class ex1 {
    public static void main(String[] args){
        int i,j,value;
        System.out.println("Multiplaction Table from 2 to 5");
        for(i=2;i<=5;i++){
               for(j=0;j<11;j++){
                   value=i*j;
                   System.out.print(""+String.format("%10d",value));

            }
               System.out.println("");
        }
    }
}
