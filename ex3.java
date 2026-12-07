package lab_exercies;

public class ex3 {
    public static void main(String[] args){
        int sum=0,count=0,i;
        for(i=100;i<200;i++){
            if(i%7==0){
                sum=sum+i;
                count=count+1;
            }

        }
        System.out.println(sum);
        System.out.println(count);
    }
}
