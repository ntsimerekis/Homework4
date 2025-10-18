package com.tsimerekis.decorator;

public class Ketchup extends Topping implements Food {

	public Ketchup(Food food) {
		super(food);
	}

	@Override
	public String getFoodName() {
		// TODO Auto-generated method stub
		return food.getFoodName() + " with Ketchup ($0.05)";
	}

	@Override
	public float getPrice() {
		// TODO Auto-generated method stub
		return food.getPrice() + .05F;
	}

}
