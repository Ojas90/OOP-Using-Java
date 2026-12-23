package test;

import desserts.IceCream;

public class TestImpl {
	public void doTest() {
		//Unqualified Name: IceCream
		IceCream mango = new IceCream();
		IceCream pista = new IceCream();
		IceCream chocolate = new IceCream();
		//Qualified Name: desserts.brownie.WalnutBrownie
		desserts.brownie.WalnutBrownie brownie1 = 
				new desserts.brownie.WalnutBrownie();
		desserts.brownie.WalnutBrownie brownie2 = 
				new desserts.brownie.WalnutBrownie();
		desserts.brownie.WalnutBrownie brownie3 = 
				new desserts.brownie.WalnutBrownie();
		
		
	}
}
