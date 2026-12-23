
public class WaterBottleMain {

	public static void main(String[] args) {
		WaterBottle smallBottle = new WaterBottle();
		WaterBottle mediumBottle = new WaterBottle();
		WaterBottle largeBottle = new WaterBottle();
		//Assigning Values
		smallBottle.make = "Bisleri";
		smallBottle.volume = 100;
		smallBottle.price = 5.25f;
		//Retrieving and printing values
		System.out.println("Small Bottle Details: ");
		System.out.println("Make: " + smallBottle.make);
		System.out.println("Volumn(ML): " + smallBottle.volume);
		System.out.println("Price (INR): " + smallBottle.price);
		//Do similar operations for medium and large bottles
	}

}



