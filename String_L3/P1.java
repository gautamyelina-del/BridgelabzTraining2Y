import java.util.Scanner;

public class P1 {

    public static String[][] calculateBMI(double[][] data) {

        String[][] result = new String[10][4];

        for (int i = 0; i < 10; i++) {

            double weight = data[i][0];
            double heightCm = data[i][1];

            double heightM = heightCm / 100;

            double bmi = weight / (heightM * heightM);

            String status;

            if (bmi < 18.5) {
                status = "Underweight";
            }else if (bmi < 25.0) {
                status = "Normal";
            }else if (bmi < 40.0) {
                status = "Overweight";
            }else {
                status = "Obese";
            }

            result[i][0] = String.valueOf(heightCm);
            result[i][1] = String.valueOf(weight);
            result[i][2] = String.valueOf(bmi);
            result[i][3] = status;
        }

        return result;
    }

    public static void displayResult(String[][] result) {

        System.out.println("\n-------------------------------------------------------");
        System.out.printf("%-15s %-15s %-15s %-15s%n",
                "Height(cm)", "Weight(kg)", "BMI", "Status");
        System.out.println("-------------------------------------------------------");

        for (int i = 0; i < 10; i++) {

            System.out.printf("%-15s %-15s %-15.2f %-15s%n",
                    result[i][0],
                    result[i][1],
                    Double.parseDouble(result[i][2]),
                    result[i][3]);
        }

        System.out.println("-------------------------------------------------------");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[][] data = new double[10][2];

        for (int i = 0; i < 10; i++) {

            System.out.println("\nPerson " + (i + 1));

            System.out.print("Enter weight in kg: ");
            data[i][0] = sc.nextDouble();

            System.out.print("Enter height in cm: ");
            data[i][1] = sc.nextDouble();
        }

        String[][] result = calculateBMI(data);

        displayResult(result);

    }
}