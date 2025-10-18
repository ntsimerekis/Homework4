package com.tsimerekis.bridge;

public class EmailChannel implements Channel {

	public final String email;
	
	public EmailChannel(String email) {
		if (email == null)
			email = "";
		this.email = email;
	}
	
	@Override
	public String publishMessage(String message) {
		if (message == null) {
			message = "";
		}
		
		final String output = "Email Message " + email + ": " + message;
		System.out.println(output);
		return output;
	}

}
