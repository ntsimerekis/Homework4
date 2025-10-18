package com.tsimerekis.decorator;

public class Fries implements Food {

	@Override
	public String getFoodName() {
		return "Fries";
	}

	@Override
	public float getPrice() {
		return 30.00F;
	}

}
