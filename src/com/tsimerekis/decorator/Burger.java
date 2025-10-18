package com.tsimerekis.decorator;

public class Burger implements Food {

	@Override
	public String getFoodName() {
		return "Burger";
	}

	@Override
	public float getPrice() {
		return 20.00F;
	}

}
