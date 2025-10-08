/**  VendingMachineTester.java
	
	Kevin Cruz and Jose Franco, ECS277
	10 October 2018
	
	Purpose:
		Vending machine tester class prompts the user if they 
		want to insert money, purchase an item, remove money 
		from the vending machine or re-stocking it (only if they
		are an operator), and/or exit the program using a menu 
		
	Inputs:
		x
	Outputs:
		x
*/
package vendingMachine;
import java.util.Scanner;

public class VendingMachineTester {

	public static void main(String[] args) {
		//Creates a vendingMachine object
		VendingMachine machine = new VendingMachine();
	    int choice;// main menu choice
	    double userAmount;// amount of money inserted
 	    Scanner input = new Scanner(System.in);
 
	       do{
	    	   System.out.println("Welcome to the Vending Machine");
	           // display the menu options
	           System.out.println("----MENU----");
	           System.out.println("1. Insert money");
	           System.out.println("2. Purchase");
	           System.out.println("3. Operator tasks");
	           System.out.println("4. Exit");
	           System.out.println("------------");
	          
	           // prompt the user to enter a menu choice
	           System.out.print("Please enter choice: ");
	           choice = input.nextInt();
	           
	           // switch statement: depending on choice
	           switch(choice){
	               case 1: // Insert Coins
	                   System.out.println("Please insert coins:");
	        	       Scanner coins = new Scanner(System.in);
	        	       // Prompts user to pick the amount and type
	        	       // of coins used
	                   System.out.print("Quarters: ");
	        	       int q = coins.nextInt(); // number of quarters
	        	       System.out.print("Dimes: ");
	                   int d = coins.nextInt(); // number of dimes
	                   System.out.print("Nickels: ");
	                   int n = coins.nextInt(); // number of nickels
	                   System.out.print("Pennies: ");
	                   int p = coins.nextInt(); // number of pennies
	                   
	                   // Creates a Coin object in order to convert
	                   // the amount of coins inserted into a 
	                   // currency format
	                   Coins coin = new Coins(q,d,n,p);
	                   userAmount = coin.convert();  
	                   machine.setUserAmount(userAmount);
	                   // Displays amount entered in dollar format
	                   System.out.println(machine.toString()); 
	                   
	                   break;// Back to main menu
	                  
	               case 2: // Purchase a product
	            	   Scanner in = new Scanner(System.in);
	            	   //Displays the product options
	            	    System.out.println("Choose a product: ");
	                    System.out.println("Drinks: D1-Coke,     D2-Sprite,    D3-Lemonade");
	                    System.out.println("Candy:  C1-Skittles, C2-Starburst, C3-Jolly Ranchers");
	                    System.out.println("Chips:  F1-Dorritos, F2-Lays,      F3-Cheeetos");
	                    // Prompts user to choose a product
	                    String productChoice = in.next();
	                    if(productChoice.equals("D1")) {
	                    	machine.drinkAdd("Coke",1.00);
	                    }else if(productChoice.equals("D2")) {
	                    	machine.drinkAdd("Sprite",1.00);
	                    }else if(productChoice.equals("D3")) {
	                    	machine.drinkAdd("Lemonade",1.00);
	                    }else if(productChoice.equals("C1")) {
	                    	machine.candyAdd("Skittles", 0.25);
	                    }else if(productChoice.equals("C2")) {
	                    	machine.candyAdd("Starburst", 1.25);
	                    }else if(productChoice.equals("C3")) {
	                    	machine.candyAdd("Jolly Ranchers", 0.75);
	                    }else if(productChoice.equals("F1")) {
	                    	machine.chipsAdd("Doritos", 2.00);
	                    }else if(productChoice.equals("F2")) {
	                    	machine.chipsAdd("Lays", 1.50);
	                    }else if(productChoice.equals("F3")) {
	                    	machine.chipsAdd("Cheetos", 0.25);
	                    }else {
	                    	System.out.println("Input invalid try again.");
	                    }
	    	           
	                   break;// Back to main menu
	                  
	               case 3: // Restock or remove money
	            	   Scanner o = new Scanner(System.in);
	            	   // Checks to see if Operator is present
	            	   System.out.print("Are you the operator? y/n: ");
	            	   String op = o.nextLine();
	            	   // Only if the user is the Operator
	            	   if(op.equals("y")) {
	            		   Operator operator = new Operator();// Creates an Operator object
	            		   // Prompts Operator to Restock or Remove money from machine
	               		   System.out.print("Would you like to 1.Restock or 2.Remove? ");
	            		   int oper = o.nextInt();
	            		   if(oper == 1) {
	            			   operator.restock(machine);// Restocks the vending machine
	            		   }else if(oper == 2) {
	            			   operator.remove(machine);// Empties out the money in the vending machine
	            		   }else {// Incorrect selection
	            			   System.out.println("Please try again");
	            		   }
	            	   }else {// Not the Operator
	            		   System.out.println("Sorry you are not the operator.");
	            	   }
	  
	                   break;// Back to main menu
	                  
	               case 4: // Exit
	                   System.out.println("Thank you");
	                   break;// Back to main menu
	                  
	               default: // invalid option
	                   System.out.println("Invalid option, please try again.");
	           }
	           System.out.println();
	       }while(choice != 4); // There are 4 menu options to choose from
	}
}
