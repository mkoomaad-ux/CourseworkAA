/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package skmotorsauction;
/**
 *
 * @author mohamed
 */

import java.util.Scanner;

public class SKMotorsAuction {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== SK MOTORS AUCTION SYSTEM =====");

        // Vehicle details
        System.out.print("Enter vehicle registration number: ");
        String regNumber = input.nextLine();

        System.out.print("Enter vehicle cost: ");
        double vehicleCost = input.nextDouble();

        System.out.print("Enter total deposits made: ");
        double deposits = input.nextDouble();

        System.out.print("Enter total expenses incurred: ");
        double expenses = input.nextDouble();

        // Accept 3 bidders
        System.out.print("Enter bid amount from Bidder 1: ");
        double bid1 = input.nextDouble();

        System.out.print("Enter bid amount from Bidder 2: ");
        double bid2 = input.nextDouble();

        System.out.print("Enter bid amount from Bidder 3: ");
        double bid3 = input.nextDouble();

        // Determine highest bidder
        double highestBid = bid1;
        int highestBidder = 1;

        if (bid2 > highestBid) {
            highestBid = bid2;
            highestBidder = 2;
        }
        if (bid3 > highestBid) {
            highestBid = bid3;
            highestBidder = 3;
        }

        // Compute balance left after deposits
        double balanceLeft = highestBid - deposits;

        if (balanceLeft < 0) {
            balanceLeft = 0; // prevent negative balance
        }

        // Compute total cost
        double totalCost = vehicleCost + expenses;

        // Compute profit or loss
        double profitOrLoss = highestBid - totalCost;

        // Display results
        System.out.println("\n===== AUCTION RESULTS =====");
        System.out.println("Vehicle Registration Number: " + regNumber);
        System.out.println("Vehicle Cost: " + vehicleCost);
        System.out.println("Deposits Made: " + deposits);
        System.out.println("Expenses Incurred: " + expenses);
        System.out.println("Highest Bid: " + highestBid);
        System.out.println("Balance Left: " + balanceLeft);

        System.out.println("\nHighest Bidder: Bidder " + highestBidder);

        System.out.println("\n===== PROFIT / LOSS REPORT =====");
        if (profitOrLoss > 0) {
            System.out.println("Profit Made: " + profitOrLoss);
        } else if (profitOrLoss < 0) {
            System.out.println("Loss Made: " + profitOrLoss);
        } else {
            System.out.println("No Profit, No Loss.");
        }
    }
}
