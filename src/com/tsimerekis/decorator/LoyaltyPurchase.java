package com.tsimerekis.decorator;

public class LoyaltyPurchase extends Topping implements Food {

	public LoyaltyPurchase(Food food) {
		super(food);
	}

	@Override
	public String getFoodName() {
		return food.getFoodName() + " - Loyalty Status Discount (90% off)";
	}

	@Override
	public float getPrice() {
		return food.getPrice() * .90F;
	}

}
