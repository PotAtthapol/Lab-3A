import java.util.Scanner;

public class LoanCalc {
    public static void main(String[] args) {

        double loanAmount, annualInteresRate, power, monthlyInterestRate, totalPaid, totalInterest, monthlyPayment;
        int years, months;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter loan amount ($):");
        loanAmount = scanner.nextDouble();
        System.out.print("Enter annual interest (%):");
        annualInteresRate = scanner.nextDouble();
        System.out.print("Enter loan term (years):");
        years = scanner.nextInt();
        months = years * 12;

        monthlyInterestRate = annualInteresRate / 1200.00;
        power = Math.pow(1 + monthlyInterestRate, months);
        monthlyPayment = (loanAmount * monthlyInterestRate * power) / (power - 1);
        totalPaid = monthlyPayment * months;
        totalInterest = totalPaid - loanAmount;

        System.out.print("\n======= Loan Summary =======");
        System.out.printf("\nPrincipal     : $%.2f\n", loanAmount);
        System.out.printf("Annual Rate     : %.2f%%\n", annualInteresRate);
        System.out.printf("Term            : %d years (%d months)\n", years, months);
        System.out.printf("Monthly Payment : $%,.2f\n", monthlyPayment);
        System.out.printf("Total Paid      : $%,.2f\n", totalPaid);
        System.out.printf("Total Interest  : $%,.2f\n", totalInterest);
        System.err.println("============================");



    



}
}