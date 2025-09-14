import java.util.Scanner;
/**
 * ProChall13 class does the following:
 * 1)sets constants
 * 2)sets variables
 * 3)creates scanner object
 * 4)gets input
 * 5)calculates
 *
 * @author Nathan Ocampo, nocampo005@student.sdccd.edu
 * @version v1.0
 * @since 9/12/2025
 */
public class prochall13xc {
    public static void main(String[] args) {
        final double TAX = 0.0675;
        final double TIP = 0.20;

        double meal, total, taxAmount, tipAmount;

        Scanner input = new Scanner(System.in);

        System.out.print("Type meal amount: $");
        meal = input.nextDouble();

        taxAmount = meal * TAX;
        tipAmount = (meal + taxAmount) * TIP;
        total = meal + taxAmount + tipAmount;

        System.out.printf("\nThe tax is: $%,.2f", taxAmount);
        System.out.printf("\nThe tip amount is: $%,.2f", tipAmount);
        System.out.printf("\nThe meal cost with tax and tip is: $%,.2f", total);

        input.close();
    }
}