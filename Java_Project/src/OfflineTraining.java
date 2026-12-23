
public class OfflineTraining extends Training {
	private String venueDetails;
	public OfflineTraining() {
		
	}
	public OfflineTraining(String moduleName, int duration, String venueDetails) {
		super(moduleName, duration);
		this.venueDetails = venueDetails;
	}
	public String getVenueDetails() {
		return venueDetails;
	}
	public void setVenueDetails(String venueDetails) {
		this.venueDetails = venueDetails;
	}	
	@Override
	public void conductTraining() {//This is an overridden method from Training class
		System.out.println("Conducting the training on " + getModuleName());
		System.out.println("for " + getDuration() + " days");
		System.out.println("at " + venueDetails);
	}
	@Override
	public String getDetails() {
		String details = super.getDetails();
		return details + "\nVenue: "+venueDetails;
	}
}



