package com.tsimerekis.bridge;

public class OnlinePayment extends Payment {

	public OnlinePayment(Channel channel) {
		super(channel);
	}

	@Override
	public String pay(float amount) {
		checkAmount(amount);

		return channel.publishMessage("Onlne Payment of: " + amount);
	}

}
