
public class PlayerMain {

	public static void main(String[] args) {
		CricketPlayer crPlayer = new CricketPlayer();
		crPlayer.setName("Sachin Tendulkar");
		crPlayer.setAge(53);
		crPlayer.setRuns(18754);
		
		System.out.println(crPlayer.getName());
		System.out.println(crPlayer.getAge());
		System.out.println(crPlayer.getRuns());
		System.out.println("=========================");
		CricketPlayer crPlayer2 = new CricketPlayer("Virat", 38, 14655);
		System.out.println(crPlayer2.getName());
		System.out.println(crPlayer2.getAge());
		System.out.println(crPlayer2.getRuns());
		

	}

}
