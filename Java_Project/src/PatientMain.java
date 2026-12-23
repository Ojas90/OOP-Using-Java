
public class PatientMain {

	public static void main(String[] args) {
		Patient pt = new Patient();
		pt.setPatientId("P1");
		pt.setName("Rajeev Arora","Mr");
		pt.setBloodGroup("A+ve");
		pt.setHeight(175);
		pt.setWeight(89.65f);
		pt.setDiabetic(true);
		
		String ptName = pt.getName();
		boolean diabetic = pt.isDiabetic();
		
		if(diabetic)
			System.out.println("Hello " + ptName + ", you need to start walking");
		else
			System.out.println("Hi " + ptName + ", enjoy your sweets..");

	}

}






