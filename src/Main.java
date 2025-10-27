import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] dataPoints = new int[100];
        Random random = new Random();


        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = random.nextInt(100) + 1;
        }


        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i]);
            if (i < dataPoints.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();

        int sum = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            sum += dataPoints[i];
        }
        double average = (double) sum / dataPoints.length;

        System.out.println("\nThe sum of all values in the dataPoints array is: " + sum);
        System.out.println("The average of the values in the dataPoints array is: " + average);


        System.out.println("Average of dataPoints is: " + getAverage(dataPoints));
    }


    public static double getAverage(int values[]) {
        int sum = 0;


        for (int i = 0; i < values.length; i++) {
            sum += values[i];
        }


        return (double) sum / values.length;
    }
}