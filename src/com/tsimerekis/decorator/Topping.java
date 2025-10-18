package com.tsimerekis.decorator;

public abstract class Topping implements Food {

	protected Food food;
	
	public Topping(Food food) {
		//Case if food is null
		if (food == null) {
			food = new Food() {
				@Override
				public String getFoodName() {
					return "";
				}

				@Override
				public float getPrice() {
					return 0;
				}
			};
		}
		
		//Case if foodName null
		if (food.getFoodName() == null) {
			final float originalPrice = food.getPrice();
			
			food = new Food() {
				@Override
				public String getFoodName() {
					return "";
				}

				@Override
				public float getPrice() {
					return originalPrice;
				}
			};
		}
		
		this.food = food;
	}
	
	public abstract String getFoodName();

	public abstract float getPrice();

}
