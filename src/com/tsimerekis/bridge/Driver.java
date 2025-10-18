package com.tsimerekis.bridge;

public class Driver {

	public static void main(String[] args) {
		final OnlinePayment onlineEmail = new OnlinePayment(new EmailChannel("rfeynman@caltech.edu"));
		onlineEmail.pay(50.00F);
		
		final OnlinePayment onlineSMS = new OnlinePayment(new SMSChannel("626-395-6811"));
		onlineSMS.pay(20.00F);
		
		final CashOnDeliveryPayment cashEmail = new CashOnDeliveryPayment(new EmailChannel("rmillikan@caltech.edu"));
		cashEmail.pay(25.00F);
		
		final CashOnDeliveryPayment cashSMS = new CashOnDeliveryPayment(new SMSChannel("949-323-1000"));
		cashSMS.pay(25.00F);
		
		final BitcoinPayment bitcoin = new BitcoinPayment(new EmailChannel("aeinstein@zurich.edu"));
		bitcoin.pay(30.00F);
		
		final OnlinePayment onlinePush = new OnlinePayment(new PushChannel());
		onlinePush.pay(30.0F);
		
		final BitcoinPayment bitcoinPush = new BitcoinPayment(new PushChannel());
		bitcoinPush.pay(30.00F);
	}
}
