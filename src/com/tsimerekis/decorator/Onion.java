package com.tsimerekis.decorator;

public class Onion extends Topping implements Food {

	public Onion(Food food) {
		super(food);
	}

	@Override
	public String getFoodName() {
		return food.getFoodName() + " with Onion ($0.35)";
	}

	@Override
	public float getPrice() {
		// TODO Auto-generated method stub
		return food.getPrice() + 0.35F;
	}

}
