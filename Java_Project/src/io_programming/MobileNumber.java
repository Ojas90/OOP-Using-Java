package io_programming;

public class MobileNumber {
	private String countryCode;
	private String mobileNo;
	public MobileNumber() {
		super();
		// TODO Auto-generated constructor stub
	}
	public MobileNumber(String countryCode, String mobileNo) {
		super();
		this.countryCode = countryCode;
		this.mobileNo = mobileNo;
	}
	public String getCountryCode() {
		return countryCode;
	}
	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	@Override
	public String toString() {
		return "MobileNumber [countryCode=" + countryCode + ", mobileNo=" + mobileNo + "]";
	}
	
	
}
