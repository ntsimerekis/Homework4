package com.tsimerekis.decorator;

public class Driver {

	public static void main(String[] args) {
		final Food myFood = new LoyaltyPurchase(new Onion(new Ketchup(new Burger())));
		System.out.println(myFood.getFoodName());
		System.out.println(myFood.getPrice());
		
		System.out.println();
		
		final Food myFood2 = new Ketchup(new Cheese(new Fries()));
		System.out.println(myFood2.getFoodName());
		System.out.println(myFood2.getPrice());
		
		System.out.println();

		final Food myFood3 = new Onion(new HotDog());
		System.out.println(myFood3.getFoodName());
		System.out.println(myFood3.getPrice());
		
	}
}
