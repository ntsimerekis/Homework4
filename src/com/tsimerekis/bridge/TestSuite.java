package com.tsimerekis.bridge;

public class TestSuite {
	
	private static Channel createChannel() {
		return new EmailChannel(null);
	}
	
	private static boolean pass() {
		System.out.println("PASS");
		return true;
	}
	
	private static boolean fail() {
		System.out.println("FAIL");
		return false;
	}
	
	private static boolean testPayment(Payment payment) {
		try {
			payment.pay(-50.0F);
		} catch (IllegalArgumentException e) {
			return pass();
		}
		
		return fail();
	}
	
	private static boolean testChannel(Channel channel) {
		try {
			channel.publishMessage(null);
		} catch (NullPointerException e) {
			return fail();
		}
		
		return pass();
	}

	public static boolean testBitcoinPayment() {
		return testPayment(new BitcoinPayment(createChannel()));
	}
	
	public static boolean testCashPayment( ) {
		return testPayment(new CashOnDeliveryPayment(createChannel()));
	}
	
	public static boolean testOnlinePayment() {
		return testPayment(new OnlinePayment(createChannel()));
	}
	
	public static boolean testEmailChannel() {
		return testChannel(new EmailChannel(null));
		
	}
	
	public static boolean testSMSChannel() {
		return testChannel(new SMSChannel(null));
	}
	
	public static boolean testPushChannel() {
		return testChannel(new PushChannel());
	}

	public static void main(String[] args) {
		System.out.println("Test 1) Bitcoin Payment");
		testBitcoinPayment();
		
		System.out.println("Test 2) CashOnDelivery Payment");
		testCashPayment();
		
		System.out.println("Test 3) Online Payment");
		testOnlinePayment();
		
		System.out.println("Test 4) Email Channel");
		testEmailChannel();
		
		System.out.println("Test 5) SMS Channel");
		testSMSChannel();
		
		System.out.println("Test 5) Push Channel");
		
	}

}
