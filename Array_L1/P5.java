import java.util.Scanner;

class P5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int multiplicationResult[]=new int[10];

        if(n>=6 && n<=9){
            for (int i = 1; i <= 10; i++) {
                multiplicationResult[i-1]=n*i;
            }
            for(int j=1;j<=10;j++){
            System.out.println(n+" * "+j+" = "+multiplicationResult[j-1]);
            }
        }else{
            System.out.println("Invalid Choice Entered");
        }

        
        
    }    
}
