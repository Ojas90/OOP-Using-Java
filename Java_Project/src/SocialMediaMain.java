
public class SocialMediaMain {

	public static void main(String[] args) {
		SocialMedia fb = new SocialMedia();
		fb.assignValues("Facebook", 125);
		String fbDetails = fb.retrieveValues();
		System.out.println(fbDetails);
		System.out.println("-------");
		System.out.println(fb.retrieveValues());
		
	}

}
