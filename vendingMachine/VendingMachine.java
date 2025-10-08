/** Candy.java

	Kevin Cruz and Jose Franco, ECS277
	10 October 2018
	
	Purpose:
		Vending machine class
		
	Inputs:
		Coins and money inserted
	Outputs:
		Products inside the vending machine
*/
package vendingMachine;

public class VendingMachine{

	public double userAmount;// The money inserted
	public double machineAmount;// Money that the vending machine has collected
	// Product starting supply
	int cokeSupply = 1;
	int spriteSupply = 10;
	int lemonadeSupply = 10;
	int skittlesSupply = 5;
	int starburstSupply = 5;
	int jollyRanchersSupply = 5;
	int dorritosSupply = 5;
	int laysSupply =5;
	int cheetosSupply = 5;
	
	//gets amount of money inserted
	public double getUserAmount() {
		return userAmount;
	}

	//returns the amount of money inserted
	public void setUserAmount(double amount) {
		this.userAmount = amount;
	}
	
	//gets the money that the vending machine has collected
	public double getMachineAmount() {
		return machineAmount;
	}
	//returns the money that the vending machine has collected
	public void setMachineAmount(double amount) {
		this.machineAmount = amount;
	}
	
	// A Drinks object is created and the product is retrieved if
	// the money inserted is enough and if it is in stock
	public void drinkAdd(String name, double price) {	
		if(price<=userAmount) {
			Drinks drink = new Drinks(name,price);// Creates a Drinks object
			if(checkDrinkSupply(name) == false) {// Checks product is in stock
				System.out.println("Out of Stock.\nMoney returned: $" + userAmount);//Not in stock
			}else {//in stock
				System.out.println(drink.toString());
				machineAmount += userAmount; 
				userAmount = 0;//resets the amount of money entered by user
			}
		}else {
			// Not enough money added so money is returned
			System.out.println("Sorry not enough money.");
			System.out.println("Out of Stock.\nMoney returned: $" + userAmount);
			userAmount = 0;//resets the amount of money entered by user
		}	
	}
	
	// A Candy object is created and the product is retrieved if
	// the money inserted is enough and if it is in stock
	public void candyAdd(String name, double price) {	
		if(price<=userAmount) {
			Candy candy = new Candy(name,price);// Creates a Candy object
			if(checkCandySupply(name) == false) {// Checks product is in stock
				System.out.println("Out of Stock.\nMoney returned: $" + userAmount);//Not in stock
			}else {
				System.out.println(candy.toString());
				machineAmount += userAmount; 
				userAmount = 0;//resets the amount of money entered by user
			}
		}else {
			// Not enough money added so money is returned
			System.out.println("Sorry not enough money.");
			System.out.println("Out of Stock.\nMoney returned: $" + userAmount);
			userAmount = 0;//resets the amount of money entered by user
		}	
	}
	
	// A Chips object is created and the product is retrieved if
	// the money inserted is enough and if it is in stock
	public void chipsAdd(String name, double price) {	
		if(price<=userAmount) {
			Chips chips = new Chips(name,price); // Creates a Chips object
			if(checkChipsSupply(name) == false) {// Checks product is in stock
				System.out.println("Out of Stock.\nMoney returned: $" + userAmount);//Not in stock
			}else {//in stock
				System.out.println(chips.toString());
				machineAmount += userAmount; 
				userAmount = 0;//resets the amount of money entered by user
			}
		}else {
			// Not enough money added so money is returned
			System.out.println("Sorry not enough money.");
			System.out.println("Out of Stock.\nMoney returned: $" + userAmount);
			userAmount = 0;//resets the amount of money entered by user
		}	
	}

	//Checks if Drinks product is in stock
	//False = Not in Stock
	//True = In Stock
	public boolean checkDrinkSupply(String name) {
		if(name == "Coke") {
			if(cokeSupply < 1) {
				return false;
			}else {
				cokeSupply -= 1;
				return true;
			}
		}else if( name == "Sprite") {
			if(spriteSupply < 1) {
				return false;
			}else {
				spriteSupply -= 1;
				return true;
			}
		}else {
			if(lemonadeSupply < 1) {
				return false;
			}else {
				lemonadeSupply -= 1;
				return true;
			}
		}
	}
	//Checks if Candy product is in stock
	//False = Not in Stock
	//True = In Stock
	public boolean checkCandySupply(String name) {
		if(name == "Skittles") {
			if(skittlesSupply < 1) {
				return false;
			}else {
				skittlesSupply -= 1;
				return true;
			}
		}else if( name == "Starburst") {
			if(starburstSupply < 1) {
				return false;
			}else {
				starburstSupply -= 1;
				return true;
			}
		}else {
			if(jollyRanchersSupply < 1) {
				return false;
			}else {
				jollyRanchersSupply -= 1;
				return true;
			}
		}
	}	
	
	//Checks if Chips product is in stock
	//False = Not in Stock
	//True = In Stock
	public boolean checkChipsSupply(String name) {
		if(name == "Dorritos") {
			if(dorritosSupply < 1) {
				return false;
			}else {
				dorritosSupply -= 1;
				return true;
			}
		}else if( name == "Lays") {
			if(laysSupply < 1) {
				return false;
			}else {
				laysSupply -= 1;
				return true;
			}
		}else {
			if(cheetosSupply < 1) {
				return false;
			}else {
				cheetosSupply -= 1;
				return true;
			}
		}
	}
	
	//Displays the amount of money inserted to the vending machine
	public String toString() {
		String text = "Your amount: $" + userAmount; 
		return text;
	}
}
