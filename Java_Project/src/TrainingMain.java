
public class TrainingMain {

	public static void main(String[] args) {
		OfflineTraining offlineTrg = 
		new OfflineTraining("OOP using Java", 9, "CDAC, Nashik");
		OnlineTraining onlineTrg =
		new OnlineTraining(5, "SQL", "https://meet.google.com/1325");
		
		offlineTrg.conductTraining();
		onlineTrg.conductTraining();
		
		System.out.println("=======================");
		System.out.println(offlineTrg.getDetails());
		System.out.println(onlineTrg.getDetails());
		
		/*Training trg = 
		new OfflineTraining("Angular", 5, "BKC, Engg Bldg, 2nd floor, Classroom: 1");
		//trg.setVenueDetails("Some New Venue");Error
		//Type Conversion
		OfflineTraining offTrg = (OfflineTraining)trg;
		offTrg.setVenueDetails("Some new venue");*/
		
		
		

	}

}











