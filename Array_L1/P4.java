
import java.util.Scanner;

public class P4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        double arr[]=new double[10];
        double n=0.0;
        int i=0;

        while(true){
            double user=sc.nextDouble();

            if(user==0 || user<0)
                break;

            if(i==10)
                break;
            arr[i]=user;
            i++;
        }

        for(double j:arr){
            n+=j;
        }
        
        System.out.println(n);
    }
}
