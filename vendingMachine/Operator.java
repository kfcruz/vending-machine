/**  Operator.java

	Kevin Cruz and Jose Franco, ECS277
	10 October 2018
	
	Purpose:
		This Operator class is accessible only if user is an 
		operator. The operator can either re stock the vending 
		machine or remove the money collected from it.
		
	Inputs:
		Vending machine to be operated with
	Outputs:
		x
*/
package vendingMachine;
public class Operator extends VendingMachine{
	
	public void restock(VendingMachine machine) {
		machine.cokeSupply = 10;
		machine.spriteSupply = 10;
		machine.lemonadeSupply = 10;
		machine.skittlesSupply = 10;
		machine.starburstSupply = 10;
		machine.jollyRanchersSupply = 10;
		machine.dorritosSupply = 10;
		machine.laysSupply =10;
		machine.cheetosSupply = 10;

	}
	
	public void remove(VendingMachine machine) {
		System.out.println("Vending Machine made: $" + machine.getMachineAmount()); 
		machine.machineAmount = 0;
		
	}
	
}
