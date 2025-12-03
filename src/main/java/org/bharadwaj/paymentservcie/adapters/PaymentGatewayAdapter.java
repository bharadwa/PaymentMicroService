package org.bharadwaj.paymentservcie.adapters;

public interface PaymentGatewayAdapter {

    String createPaymentLink(Long price) throws Exception;
}
