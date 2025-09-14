import javax.swing.JOptionPane;
/**
 * ProChall15 class does the following:
 * 1)sets constant commission rate
 * 2)sets variables
 * 3)gets number of shares
 * 4)gets price per share
 * 5)variable equations
 * 6)shows output
 * 
 * @author Nathan Ocampo, nocampo005@student.sdccd.edu
 * @version v1.0
 * @since 9/12/2025
 */
public class prochall15 {
    public static void main(String[] args) {
        final double COMM_RATE = 0.02;

        String temp;
        double total, pricePerShare, commission, totalCostShares;
        int numShares;

        temp = JOptionPane.showInputDialog("Type number of shares purchased:");
        numShares = Integer.parseInt(temp);

        temp = JOptionPane.showInputDialog("Type price per share:");
        pricePerShare = Double.parseDouble(temp);

        totalCostShares = numShares * pricePerShare;
        commission = totalCostShares * COMM_RATE;
        total = totalCostShares + commission;

        JOptionPane.showMessageDialog(null,
            String.format("Total cost of shares are: $%,.2f", totalCostShares) +
            String.format("\nCommission cost is: $%,.2f", commission) +
            String.format("\nTotal Cost is: $%,.2f", total)
        );

        System.exit(0);
    }
}