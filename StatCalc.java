import java.util.Scanner;

public class StatCalc {
    public static void main(String[] args) {
        double s1, s2, s3, s4,
               d1, d2, d3, d4,
               mean, variance, stdDev, highest, lowest;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter score 1:");
        s1 = scanner.nextDouble();
        System.out.print("Enter score 2:");
        s2 = scanner.nextDouble();
        System.out.print("Enter score 3:");
        s3 = scanner.nextDouble();
        System.out.print("Enter score 4:");
        s4 = scanner.nextDouble();

        mean = (s1 + s2 + s3 + s4) / 4.0;
        d1 = s1 - mean;
        d2 = s2 - mean;
        d3 = s3 - mean;
        d4 = s4 - mean;
        variance = (d1 * d1 + d2 * d2 + d3 * d3 + d4 * d4) / 4.0;
        stdDev = Math.sqrt(variance);
        highest = Math.max(Math.max(s1, s2), Math.max(s3, s4));
        lowest = Math.min(Math.min(s1, s2), Math.min(s3, s4));

        System.out.printf("score 1 = %.2f\n", s2);
        System.out.printf("score 2 = %.2f\n", s2);
        System.out.printf("score 3 = %.2f\n", s3);
        System.out.printf("score 4 = %.2f\n", s4);
        System.out.printf("Mean = %.2f\n", mean);
        System.out.printf("Variance = %.2f\n", variance);
        System.out.printf("Standard Deviation  = %.2f\n", stdDev);
        System.out.printf("Highest = %.2f\n", highest);
        System.out.printf("Lowest = %.2f\n", lowest);


    }
}