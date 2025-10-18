package com.tsimerekis.decorator;

public class HotDog implements Food {

	@Override
	public String getFoodName() {
		return "Hot Dog";
	}

	@Override
	public float getPrice() {
		return 20.00F;
	}

}
