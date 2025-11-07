package paymentgateway;

public interface PaymentGateway {

	Long payViaCC(String cardNo, int cvv, int expiryYear);
	paymentStatus getStatus(Long id);
}
