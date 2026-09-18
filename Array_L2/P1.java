import java.util.Scanner;

class P1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] oldSalary = new double[10];
        double[] years = new double[10];
        double[][] result = new double[10][2];

        double totalBonus = 0;
        double totalOldSalary = 0;
        double totalNewSalary = 0;

        for (int i = 0; i < 10; i++) {
            System.out.println("\nEmployee " + (i + 1));
            System.out.print("Enter old salary: ");
            oldSalary[i] = sc.nextDouble();
            System.out.print("Enter years of service: ");
            years[i] = sc.nextDouble();
            if (oldSalary[i] < 0 || years[i] < 0) {
                System.out.println("Invalid input! Enter again.");
                i--;
            }
        }

        for (int i = 0; i < 10; i++) {
            double bonus;
            if (years[i] > 5) {
                bonus = oldSalary[i] * 0.05;
            } else {
                bonus = oldSalary[i] * 0.02;
            }
            double newSalary = oldSalary[i] + bonus;
            result[i][0] = bonus;
            result[i][1] = newSalary;
            totalBonus += bonus;
            totalOldSalary += oldSalary[i];
            totalNewSalary += newSalary;
        }

        System.out.println("\n----- Employee Details -----");

        for (int i = 0; i < 10; i++) {
            System.out.println("\nEmployee " + (i + 1));
            System.out.println("Old Salary: " + oldSalary[i]);
            System.out.println("Years of Service: " + years[i]);
            System.out.println("Bonus: " + result[i][0]);
            System.out.println("New Salary: " + result[i][1]);
        }

        System.out.println("\n----- Total Details -----");
        System.out.println("Total Bonus: " + totalBonus);
        System.out.println("Total Old Salary: " + totalOldSalary);
        System.out.println("Total New Salary: " + totalNewSalary);
    }
}
