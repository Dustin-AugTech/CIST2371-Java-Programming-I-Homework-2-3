import java.util.Scanner;

public class InvoiceApp {

    public static void main(String[] args) {
        // welcome the user to the program
        System.out.println("Welcome to the Invoice Total Calculator");
        System.out.println(); // print a blank line

        // create a Scanner object named sc
        Scanner sc = new Scanner(System.in);

        // initialize variables for summary statistics
        int invoiceCount = 0;
        double totalSum = 0.0;
        double discountSum = 0.0;

        // perform invoice calculations until choice isn't equal to "y" or "Y"
        String choice = "y";
        while (choice.equalsIgnoreCase("y")) {
            // get the invoice subtotal from the user
            double subtotal = 0.0;
            boolean validInput = false;
            while (!validInput) {
                System.out.print("Enter subtotal:   ");
                String input = sc.nextLine();
                try {
                    subtotal = Double.parseDouble(input);
                    if (subtotal < 0) {
                        System.out.println("Subtotal must be a non-negative number. Please try again.");
                    } else {
                        validInput = true;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a valid number.");
                }
            }

            // calculate the discount percent
            double discountPercent;
            if (subtotal >= 500) {
                discountPercent = .25;
            } else if (subtotal >= 200) {
                discountPercent = .2;
            } else if (subtotal >= 100) {
                discountPercent = .1;
            } else {
                discountPercent = 0.0;
            }
            double discountAmount = subtotal * discountPercent;
            double total = subtotal - discountAmount;

            // display the results for this invoice
            String message = "Discount percent: " + discountPercent + "\n"
                    + "Discount amount:  " + discountAmount + "\n"
                    + "Invoice total:    " + total + "\n";
            System.out.println(message);

            // update summary statistics
            invoiceCount++;
            totalSum += total;
            discountSum += discountAmount;

            // see if the user wants to continue
            boolean validChoice = false;
            while (!validChoice) {
                System.out.print("Continue? (y/n): ");
                choice = sc.nextLine().trim();
                if (choice.equalsIgnoreCase("y") || choice.equalsIgnoreCase("n")) {
                    validChoice = true;
                } else {
                    System.out.println("Invalid choice. Please enter 'y' or 'n'.");
                }
            }
            System.out.println();
        }

        // display summary statistics
        if (invoiceCount > 0) {
            double averageInvoice = totalSum / invoiceCount;
            double averageDiscount = discountSum / invoiceCount;
            System.out.println("Number of Invoices: " + invoiceCount);
            System.out.println("Average Invoice: " + averageInvoice);
            System.out.println("Average Discount: " + averageDiscount);
        }
    }
}