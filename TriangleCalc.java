import java.util.Scanner;

public class TriangleCalc {
    public static void main(String[] args) {
    double a, b, c, s, perimeter, area, longest, shortest;
    Scanner scan = new Scanner(System.in);

    System.out.print("Enter side a:");
    a = scan.nextDouble();
    System.out.print("Enter side b:");
    b = scan.nextDouble();
    System.out.print("Enter side c:");
    c = scan.nextDouble();
    
    System.out.print("\n");

    perimeter = a + b + c;
    s = perimeter / 2;
    area = Math.sqrt(s * (s-a) * (s-b) * (s-c));
    longest = Math.max(Math.max(a,b), c);
    shortest = Math.min(Math.min(a,b), c);

    System.out.printf("Perimeter     : %.2f", perimeter);
    System.out.printf("\nArea          : %.2f", area);
    System.out.printf("\nLongest side  : %.2f", longest);
    System.out.printf("\nShortest side : %.2f", shortest);

}
}