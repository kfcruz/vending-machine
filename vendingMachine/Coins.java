/**  Coins.java

	Kevin Cruz and Jose Franco, ECS277
	10 October 2018
	
	Purpose:
		Coins class for vending machine
		
	Inputs:
		Quantity of coins
	Outputs:
		Quantity and total value of coins
*/
package vendingMachine;
	
	public class Coins {
		public int q;// quarters
		public int d;// dimes
		public int n;// nickels
		public int p;// pennies
		public double total;// Sum of money entered by customer
		
		//Constructor including quarters, nickels, dimes, and pennies
		Coins(int quarters, int dimes, int nickels, int pennies){
			q = quarters;
			d = dimes;
			n = nickels;
			p = pennies;
		}
	
		// Creates a value in dollar form 
		// and adds it to a total
		public double convert() {
			total += q *.25;
			total += d *.10;
			total += n *.05;
			total += p *.01;
			
			return total;	
		}
		
		//Displays amount of money entered by customer
		public String toString() {
			String text = "Your amount: $"; 
					
				return text;
		}
	
}
