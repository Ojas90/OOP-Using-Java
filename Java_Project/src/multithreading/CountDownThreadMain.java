package multithreading;

public class CountDownThreadMain {

	public static void main(String[] args) {
		Thread countDown = new CountDownThread();
		System.out.println("Countdown begins....");
		countDown.start();
		try {
			countDown.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Countdown ends....");
	}
}
