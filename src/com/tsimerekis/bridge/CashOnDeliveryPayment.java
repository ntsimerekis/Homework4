package com.tsimerekis.bridge;

public class CashOnDeliveryPayment extends Payment {

	protected CashOnDeliveryPayment(Channel channel) {
		super(channel);
	}

	@Override
	public String pay(float amount) {
		checkAmount(amount);

		return channel.publishMessage("Cash Payment: " + amount);
	}

}
