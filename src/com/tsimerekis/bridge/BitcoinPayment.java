package com.tsimerekis.bridge;

public class BitcoinPayment extends Payment {

	protected BitcoinPayment(Channel channel) {
		super(channel);
	}

	@Override
	public String pay(float amount) {	
		checkAmount(amount);
		
		return channel.publishMessage("Bitcoin Payment of: " + amount + " BTC");
	}

}
