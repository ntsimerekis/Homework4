package com.tsimerekis.bridge;

public abstract class Payment {
	protected final Channel channel;
	
	protected Payment(Channel channel) {
		this.channel = channel;
	};
	
	public abstract String pay(float amount);
	
	protected void checkAmount(float amount) {
		if (amount < 0) {
			throw new IllegalArgumentException();
		}
	}
}
