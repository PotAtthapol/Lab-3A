import java.util.Scanner;

public class MathToolkit {
    public static void main(String[] args) {
        
        double fisrt_num, second_num;
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter first number:");
        fisrt_num = scan.nextDouble();

        System.out.print("Enter second number:");
        second_num = scan.nextDouble();

        System.out.printf("a = %.2f" + " " + "b = %.2f", fisrt_num, second_num);
        System.out.print("\n-----------------------");
        System.out.printf("\nabs(a) = %.2f", Math.abs(fisrt_num));
        System.out.printf("\nabs(b) = %.2f", Math.abs(second_num));
        System.out.printf("\nmax(a,b) = %.2f", Math.max(fisrt_num, second_num));
        System.out.printf("\nmin(a,b) = %.2f", Math.min(fisrt_num, second_num));
        System.out.printf("\nsqrt(b) = %.2f", Math.sqrt(second_num));
        System.out.printf("\nfloor(a) = %.2f", Math.floor(fisrt_num));
        System.out.printf("\nceil(a) = %.2f", Math.ceil(fisrt_num));
        System.out.printf("\nround(b) = %d", Math.round(second_num));



    }
    
}
