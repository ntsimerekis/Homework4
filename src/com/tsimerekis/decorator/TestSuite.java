package com.tsimerekis.decorator;

public class TestSuite {
	
	private static boolean pass() {
		System.out.println("PASS");
		return true;
	}
	
	private static boolean fail() {
		System.out.println("FAIL");
		return false;
	}
	
	private static boolean testFood(Food food) {
		try {
			food.getFoodName();
			food.getPrice();
		} catch (Exception e) {
			return fail();
		}
		
		return pass();
	}
	
	private static boolean testTopping(Class<? extends Topping> clazz) {
		try {
			final Topping nullFood = clazz.getDeclaredConstructor(Food.class).newInstance(new Object[] {null});
			nullFood.getFoodName();
			nullFood.getPrice();
			
			final Topping nullFoodName = clazz.getDeclaredConstructor(Food.class).newInstance(new Food() {

				@Override
				public String getFoodName() {
					return null;
				}

				@Override
				public float getPrice() {
					return 0.0F;
				}	
			});
			
			nullFoodName.getFoodName();
	
		} catch (Exception e) {
			return fail();
		}
		
		return pass();
	}
	
	public static boolean testBurger() {
		return testFood(new Burger());
	}
	
	public static boolean testFries() {
		return testFood(new Fries());
	}
	
	public static boolean testHotDog() {
		return testFood(new HotDog());
	}
	
	public static boolean testCheese() {
		return testTopping(Cheese.class);
	}
	
	public static boolean testKetchup() {
		return testTopping(Ketchup.class);
	}
	
	public static boolean testLoyaltyPurchase() {
		return testTopping(LoyaltyPurchase.class);
	}
	
	public static boolean testOnion() {
		return testTopping(Onion.class);
	}
	
	public static void main(String[] args) {
		System.out.println("Test 1) Burger");
		testBurger();
		
		System.out.println("Test 2) Hot Dog");
		testHotDog();
		
		System.out.println("Test 3) Fries");
		testFries();
		
		System.out.println("Test 4) Cheese");
		testCheese();
		
		System.out.println("Test 5) Ketchup");
		testKetchup();
		
		System.out.println("Test 6) Loyalty Purchase");
		testLoyaltyPurchase();
		
		System.out.println("Test 7) Test Onion");
		testOnion();
	}

}
