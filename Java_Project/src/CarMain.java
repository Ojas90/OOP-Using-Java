
public class CarMain {

	public static void main(String[] args) {
		Car simpleCar, premiumCar;
		/*
		 * simpleCar does not have music system and it has an engine with very
		 * basic specifications.
		 * 
		 * premiumCar has a music system also and it has a powerful engine.
		 */
		simpleCar = new Car();
		System.out.println(simpleCar.getDescription());
		System.out.println(simpleCar.getPrice());
		//Print power of engine installed in simpleCar
		
		//Using Explicit Reference		
		Engine simpleEngine = simpleCar.getEngineData();
		String simplePower = simpleEngine.getPower();
		System.out.println(simplePower);
		//Using Object Graph Navigation
		System.out.println(simpleCar.getEngineData().getPower());
		System.out.println("=====================");
		
		Engine premiumEngine = new Engine("Diesel", "3600 CC");
		MusicSystem premiumMusicSystem = 
				new MusicSystem("Sony", "Dolby with 3D Sound");
		premiumCar = 
		new Car("Toyota Fortuner", 3425323, premiumEngine, premiumMusicSystem);
		System.out.println(premiumCar.getDescription());
		System.out.println(premiumCar.getPrice());
		//Print power of engine installed in premiumCar
		System.out.println(premiumCar.getEngineData().getPower());
		//Print sound effect of music system installed in premiumCar
		//System.out.println(simpleCar.getMusicSystemData().getSoundEffect());
		MusicSystem currentMusicSystem = premiumCar.getMusicSystemData();
		if(currentMusicSystem != null) {
			String currentSoundEffect =
			currentMusicSystem.getSoundEffect();
			System.out.println(currentSoundEffect);
		}
		else
			System.out.println("This car does not have any music system installed");
		
		
		
		
		

	}

}








