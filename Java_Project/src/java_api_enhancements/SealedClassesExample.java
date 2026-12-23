package java_api_enhancements;

public class SealedClassesExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

sealed class Messenger permits FacebookMessenger, YahooMessenger {
	
}
non-sealed class FacebookMessenger extends Messenger {
	
}
final class YahooMessenger extends Messenger {
	
}
