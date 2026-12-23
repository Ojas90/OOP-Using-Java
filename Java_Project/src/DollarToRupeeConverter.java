
public class DollarToRupeeConverter implements CurrencyConverter {

	@Override
	public float doConvert(float amountInUsDollars) {
		// TODO Auto-generated method stub
		float amountInIndianRupees = amountInUsDollars * DOLLAR_TO_RUPEE;
		return amountInIndianRupees;
	}

}
