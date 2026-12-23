
public class OnlineTraining extends Training {
	private String meetingLink;
	public OnlineTraining() {
		
	}
	public OnlineTraining(int duration, String moduleName, String meetingLink) {
		super(duration, moduleName);
		this.meetingLink = meetingLink;
	}
	public String getMeetingLink() {
		return meetingLink;
	}
	public void setMeetingLink(String meetingLink) {
		this.meetingLink = meetingLink;
	}	
	@Override
	public void conductTraining() {//This is an overridden method from Training class
		System.out.println("Conducting the training on " + getModuleName());
		System.out.println("for " + getDuration() + " days");
		System.out.println("using the link " + meetingLink);
	}
	@Override
	public String getDetails() {
		String details = super.getDetails();
		return details + "\nMeeting link: " + meetingLink; 
 	}
}
