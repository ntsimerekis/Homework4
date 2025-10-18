package com.tsimerekis.decorator;

public class Cheese extends Topping implements Food {

	public Cheese(Food food) {
		super(food);
	}

	@Override
	public String getFoodName() {
		return food.getFoodName() + " with Cheese ($0.50)";
	}

	@Override
	public float getPrice() {
		// TODO Auto-generated method stub
		return food.getPrice() + 0.50F;
	}

}
