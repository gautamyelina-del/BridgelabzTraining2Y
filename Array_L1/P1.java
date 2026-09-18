import java.util.Scanner;

class P1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int arr[] = new int[10];

        for (int i = 0; i < 10; i++) {
            arr[i]=sc.nextInt();
        }
  
        for(int i:arr){
            if(i<0)
                System.out.println("Invalid age");
            else{
                if(i>=18)
                    System.out.println("The student with the age "+i+" can vote.");
                else
                    System.out.println("The student with the age "+i+" cannot vote.");
            }
        }
    }
}
