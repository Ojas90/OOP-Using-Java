
public class OuterMain {

	public static void main(String[] args) {
		Outer.StaticInner staticInnerRef = new Outer.StaticInner();
		staticInnerRef.print();
		System.out.println("---------------------");
		Outer outerRef = new Outer();
		Outer.Nested nestedRef = outerRef.new Nested();
		//Outer.Nested nestedRef = new Outer().new Nested();
		nestedRef.display();
		System.out.println("---------------------");
		outerRef.showMessage();
		System.out.println("---------------------");
		//Converting 10000 USD to INR
		CurrencyConverter forex;
		forex = new DollarToRupeeConverter();
		System.out.println(forex.doConvert(10000));
		System.out.println("---------------------");
		//Converting 10000000 INR to GBP
		forex = new RupeeToPoundConverter();
		System.out.println(forex.doConvert(10000000));
		System.out.println("---------------------");
		//Converting 5000 ZKW to INR  OuterMain$1.class
		forex = new CurrencyConverter() {
			
			@Override
			public float doConvert(float amountInKwatcha) {
				// TODO Auto-generated method stub
				return amountInKwatcha * 4.95f;
			}
		};
		System.out.println(forex.doConvert(5000));
		System.out.println("---------------------");
		//Converting 50000 JPY to INR OuterMain$2.class
		forex = new CurrencyConverter() {
			
			@Override
			public float doConvert(float amountInYen) {
				// TODO Auto-generated method stub
				return amountInYen / 1.7f;
			}
		};
		System.out.println(forex.doConvert(50000));

	}

}










