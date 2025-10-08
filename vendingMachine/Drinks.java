/**  Drinks.java

	Kevin Cruz and Jose Franco, ECS277
	10 October 2018
	
	Purpose:
		Drinks class for vending machine
		
	Inputs:
		Name and price of drink
	Outputs:
		Name and price of drink
*/
package vendingMachine;

public class Drinks extends VendingMachine{

	public String name;// Name of product
	public double price;// Price of product
	
	// Constructor including name and price
	public Drinks(String n, double p) {
		name = n;
		price = p;
	}
	
	// Displays the item name selected and the corresponding price
	public String toString() {
		String text = "Item purchased: " + name 
				+ "\nPrice: $"+ price;
		System.out.println();
		
		return text;
	}
	
}
