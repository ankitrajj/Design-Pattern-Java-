package paymentgateway;

public class Flipcart {

	private PaymentGateway pyamentGateway;
	
	public Flipcart(PaymentGateway pyamentGateway) {
		this.pyamentGateway = pyamentGateway;
	}
	
	public void makePaymentViaCCC() {
		pyamentGateway.payViaCC(null, 0, 0);
	}
	
	public void getTheStatus() {
		pyamentGateway.getStatus(null);
	}
	
}
