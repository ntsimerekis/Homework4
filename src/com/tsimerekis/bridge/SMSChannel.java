package com.tsimerekis.bridge;

public class SMSChannel implements Channel {

	final String phoneNumber;
	
	public SMSChannel(String phoneNumber) {
		if (phoneNumber == null)
			phoneNumber = "";
		
		this.phoneNumber = phoneNumber;
	}
	
	@Override
	public String publishMessage(String message) {
		if (message == null) {
			message = "";
		}
		
		final String output = "SMS Message: " + message;
		System.out.println(output);
		return output;
	}

}
