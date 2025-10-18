package com.tsimerekis.bridge;

public class PushChannel implements Channel {

	@Override
	public String publishMessage(String message) {
		if (message == null) {
			message = "";
		}
		
		final String output = "Push Message: " + message;
		System.out.println(output);
		return output;
	}

}
