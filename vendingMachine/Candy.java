/** Candy.java

	Kevin Cruz and Jose Franco, ECS277
	10 October 2018
	
	Purpose:
		Candy class for vending machine
		
	Inputs:
		Name and price of candy
	Outputs:
		Name and price of candy
*/
package vendingMachine;

public class Candy extends VendingMachine{

	public String name;// Name of product
	public double price;// Price of product

	// Constructor including name and price
	public Candy(String n, double p) {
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
