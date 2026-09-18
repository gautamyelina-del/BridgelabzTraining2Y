import java.util.Scanner;

public class P2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int arr[] = new int[5];

        for (int i = 0; i < 5; i++) {
            arr[i]=sc.nextInt();
        }

        for(int i:arr){
            if(i>0){
                if(i%2==0)
                    System.out.println("The number "+i+" is POSITIVE and EVEN");
                else
                    System.out.println("The number "+i+" is POSITIVE and EVEN");
            }else if(i<0)
                System.out.println("The number "+i+" is NEGATIVE");
            else if(i==0)
                System.out.println("The number "+i+" is ZERO");
        }
        if(arr[0]==arr[-1])
            System.out.println("The number "+arr[0] +" and "+arr[-1]+" are EQUAL");
        else if(arr[0]>arr[-1])
            System.out.println("The number "+arr[0] +" is Greater than "+arr[-1]);
        else if(arr[0]<arr[-1])
            System.out.println("The number "+arr[0] +" is Greater than "+arr[-1]);
    }
}
