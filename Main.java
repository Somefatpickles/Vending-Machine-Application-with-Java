// Initial library imports

import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.text.DecimalFormat;
import java.util.InputMismatchException;
import java.util.ArrayList;
import java.util.List;

// Driver method

public class VendingMachine{
	public static void main(String[] args) {
		
		// Declarations & Initializations of Variables
		
		float funds = 0.00f;
		float addedFunds = 0.00f;
		int response = 0;
		int itemsPurchased = 0;
		float totalSpent = 0.00f;
		String productsPurchased = "";
		String code;
		
		// Loading vending machine inventory as objects using Inventory class
		
		Inventory item1 = new Inventory("Green", "Tea          ", 1.25f, "A1");
		Inventory item2 = new Inventory("Strawberry", "Soda    ", 1.75f, "A2");
		Inventory item3 = new Inventory("Peach", "Energy Drink ", 2.50f, "A3");
		Inventory item4 = new Inventory("Original Diet", "Soda ", 1.25f, "B1");
		Inventory item5 = new Inventory("Blue Raspberry", "Soda", 1.75f, "B2");
		Inventory item6 = new Inventory("Black", "Tea          ", 1.25f, "B3");
		Inventory item7 = new Inventory("Grape", "Energy Drink ", 2.50f, "C1");
		Inventory item8 = new Inventory("Cherry", "Soda        ", 1.75f, "C2");
		Inventory item9 = new Inventory("Filtered", "Water     ", 1.00f, "C3");
		
		// Initializing Scanner to listen for user inputs
		
		Scanner input = new Scanner(System.in);
		
		// Vending Machine Interface
		
		System.out.println("******Welcome to The Vending Machine!******");
		
		// While loop begins here and ends with the user opting to end the transaction
		
		while(true) {
		System.out.println("\n   Your options are: \n   1. Present funds (Current balance: $" + funds + ")\n   2. View inventory\n   3. End transaction\n");
		System.out.print("What would you like to do? (input 1 - 3): ");
		
		// Try - catch here to address any non-numeric character inputs
		
	    try {
	        response = input.nextInt();
	    }
	    catch (InputMismatchException e) {
	        System.out.println("Invalid selection. Returning to main menu.");
	        input.next();
	        continue;
	    }
		
		
	    
	    // If statements which branch to other Vending Machine prompts based on user's initial input
	    
	    if(response == 1) {
	        System.out.print("How much money would you like to add? (for example: $5.00): $");
	    try {
	        addedFunds = input.nextFloat();
	    }
	    catch (InputMismatchException e) {
	        System.out.println("Invalid input. Returning to main menu.");
	        input.next();
	        continue;
	    }
	        funds = funds + addedFunds;
		        System.out.println("Funds successfully added! Your current balance is: $" + funds);
		    continue;
		    }
		    
	    if(response == 2) {
	        System.out.println("Currently, the following drinks are available:");
	        item1.getProductInfo();  // Retrieving each item using a method housed within the Inventory class
	        item2.getProductInfo();
	        item3.getProductInfo();
	        item4.getProductInfo();
	        item5.getProductInfo();
	        item6.getProductInfo();
	        item7.getProductInfo();
	        item8.getProductInfo();
	        item9.getProductInfo();
	        System.out.print("Current balance: $" + funds + "\n");
	        System.out.print("Which drink would you like to purchase? Input item code here: ");
	        input.nextLine();
	        code = input.nextLine();
	        
	        // If statements which point to each of the nine possible purchases made
	        // Each subsequently nested if statement checks to ensure there are sufficient
	        // funds to complete the purchase, subtracts the amount spent from the
	        // available balance, and returns the user to the main menu to repeat as needed.
	        
	        if(code.equalsIgnoreCase("A1")) {
	            System.out.print("You've selected: ");
	            item1.getProductSelection();
	            if(funds - item1.getProductPrice() >= 0) {
	                funds = funds - item1.getProductPrice();
	                System.out.print("Dispensing...");
	                System.out.println("Your new balance is: $" + funds);
	                itemsPurchased++; // Upon dispensing, increments this variable by 1
	                totalSpent = totalSpent + item1.getProductPrice();
	                productsPurchased += item1.getProductReceipt();
	            }
	            else {
	                System.out.println("Insufficient funds. Returning to main menu.");
	            }
	        }
	        else if(code.equalsIgnoreCase("A2")) {
	            System.out.print("You've selected: ");
	            item2.getProductSelection();
	            if(funds - item2.getProductPrice() >= 0) {
	                funds = funds - item2.getProductPrice();
	                System.out.print("Dispensing...");
	                System.out.println("Your new balance is: $" + funds);
	                itemsPurchased++;
	                totalSpent = totalSpent + item2.getProductPrice();
	                productsPurchased += item2.getProductReceipt();
	            }
	            else {
	                System.out.println("Insufficient funds. Returning to main menu.");
	            }
	        }
	        else if(code.equalsIgnoreCase("A3")) {
	            System.out.print("You've selected: ");
	            item3.getProductSelection();
	            if(funds - item3.getProductPrice() >= 0) {
	                funds = funds - item3.getProductPrice();
	                System.out.print("Dispensing...");
	                System.out.println("Your new balance is: $" + funds);
	                itemsPurchased++;
	                totalSpent = totalSpent + item3.getProductPrice();
	                productsPurchased += item3.getProductReceipt();
	            }
	            else {
	                System.out.println("Insufficient funds. Returning to main menu.");
	            }
	        }
	        else if(code.equalsIgnoreCase("B1")) {
	            System.out.print("You've selected: ");
	            item4.getProductSelection();
	            if(funds - item4.getProductPrice() >= 0) {
	                funds = funds - item4.getProductPrice();
	                System.out.print("Dispensing...");
	                System.out.println("Your new balance is: $" + funds);
	                itemsPurchased++;
	                totalSpent = totalSpent + item4.getProductPrice();
	                productsPurchased += item4.getProductReceipt();
	            }
	            else {
	                System.out.println("Insufficient funds. Returning to main menu.");
	            }
	        }
            else if(code.equalsIgnoreCase("B2")) {
	            System.out.print("You've selected: ");
	            item5.getProductSelection();
	            if(funds - item5.getProductPrice() >= 0) {
	                funds = funds - item5.getProductPrice();
	                System.out.print("Dispensing...");
	                System.out.println("Your new balance is: $" + funds);
	                itemsPurchased++;
	                totalSpent = totalSpent + item5.getProductPrice();
	                productsPurchased += item5.getProductReceipt();
	            }
	            else {
	                System.out.println("Insufficient funds. Returning to main menu.");
	            }
	        }
            else if(code.equalsIgnoreCase("B3")) {
	            System.out.print("You've selected: ");
	            item6.getProductSelection();
	            if(funds - item6.getProductPrice() >= 0) {
	                funds = funds - item6.getProductPrice();
	                System.out.print("Dispensing...");
	                System.out.println("Your new balance is: $" + funds);
	                itemsPurchased++;
	                totalSpent = totalSpent + item6.getProductPrice();
	                productsPurchased += item6.getProductReceipt();
	            }
	            else {
	                System.out.println("Insufficient funds. Returning to main menu.");
	            }
	        }
            else if(code.equalsIgnoreCase("C1")) {
	            System.out.print("You've selected: ");
	            item7.getProductSelection();
	            if(funds - item7.getProductPrice() >= 0) {
	                funds = funds - item7.getProductPrice();
	                System.out.print("Dispensing...");
	                System.out.println("Your new balance is: $" + funds);
	                itemsPurchased++;
	                totalSpent = totalSpent + item7.getProductPrice();
	                productsPurchased += item7.getProductReceipt();
	            }
	            else {
	                System.out.println("Insufficient funds. Returning to main menu.");
	            }
	        }
            else if(code.equalsIgnoreCase("C2")) {
	            System.out.print("You've selected: ");
	            item8.getProductSelection();
	            if(funds - item8.getProductPrice() >= 0) {
	                funds = funds - item8.getProductPrice();
	                System.out.print("Dispensing...");
	                System.out.println("Your new balance is: $" + funds);
	                itemsPurchased++;
	                totalSpent = totalSpent + item8.getProductPrice();
	                productsPurchased += item8.getProductReceipt();
	            }
	            else {
	                System.out.println("Insufficient funds. Returning to main menu.");
	            }
	        }
            else if(code.equalsIgnoreCase("C3")) {
	            System.out.print("You've selected: ");
	            item9.getProductSelection();
	            if(funds - item9.getProductPrice() >= 0) {
	                funds = funds - item9.getProductPrice();
	                System.out.print("Dispensing...");
	                System.out.println("Your new balance is: $" + funds);
	                itemsPurchased++;
	                totalSpent = totalSpent + item9.getProductPrice();
	                productsPurchased += item9.getProductReceipt();
	            }
	            else {
	                System.out.println("Insufficient funds. Returning to main menu.");
	            }
	        }
	        
	        // Edge case covered here in the event that the user input is erroneous.
	        
            else {
	                System.out.println("Invalid selection. Returning to main menu.");
	            }
	        
	        continue;  // This single line (word) is what drives the vending machine loop.
	    }
	    
	    // Within this if statement are nested if statements which check to see if any
	    // funds were deposited or if any purchases were made.  Doing so allows the
	    // program to know when or when not to print a receipt, regardless of whether
	    // change back was given.
	    
	    if(response == 3) {
	        if(funds > 0) {
	            System.out.println("Dispensing $" + funds + "...");
	        }
	        if(itemsPurchased == 0) {
	            System.out.println("Transaction cancelled. Have a great day!");
	        }
	        
	        else if(itemsPurchased > 0) {
	            System.out.println("Generating receipt...");
	            System.out.println("------The Vending Machine Receipt------");
	            System.out.println("   Items purchased: ");
	            System.out.print(productsPurchased);
	            System.out.println("   Total spent:          $" + totalSpent);
	            System.out.println("   Total dispensed:      $" + funds);
	            LocalDateTime timestamp = LocalDateTime.now();  // Retrieving and formatting timestamp
	            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	            String formattedTimestamp = timestamp.format(formatter);
	            System.out.println("   Timestamp: " + formattedTimestamp);
	            System.out.println("------Thank you for your business!-----");
	        } 
	        }
        
        // This statement covers any erroneous inputs at the main menu.
        
        if(response < 1 || response > 3) {
            System.out.println("Invalid selection. Returning to main menu.");
            continue;
        }
	
	        break; // The end of the loop, reached only when the user ends the transaction.
	        }
		}
}

public class Inventory {
    private String productFlavor;
    private String productType;
    private float productPrice;
    private String productCode;
    
    public Inventory(String productFlavor, String productType, float productPrice, String productCode) {
        this.productFlavor = productFlavor;
        this.productType = productType;
        this.productPrice = productPrice;
        this.productCode = productCode;
    }
    
    // Retrieves productPrice to subtract from balance
    public float getProductPrice() {
        return productPrice;
    }
    
    // Used for the purpose of printing out information on each of the items in the vending machine
    public void getProductInfo() {
        System.out.print(productFlavor + " " + productType + ", $" + productPrice + ", Code: " + productCode + "\n");
    }
    
    // Retrieves the productCode to proceed with purchase
    public String getProductCode() {
        return productCode;
    }
    
    // Prints confirmation of the user's selection
    public void getProductSelection() {
        System.out.print(productFlavor + " " + productType + "\n");
    }
    
    // Used to document each of the purchases made on the receipt
    public String getProductReceipt() {
        return "   " + productFlavor + " " + productType + "   $" + productPrice + "\n";
    }
}
