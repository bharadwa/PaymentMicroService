package org.bharadwaj.paymentservcie.services;

import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;
import org.bharadwaj.paymentservcie.adapters.PaymentGatewayAdapter;
import org.bharadwaj.paymentservcie.adapters.PaymentGatewayStrategy;
import org.bharadwaj.paymentservcie.models.Payment;
import org.bharadwaj.paymentservcie.models.PaymentStatus;
import org.bharadwaj.paymentservcie.repositories.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements  PaymentService {

    private final PaymentGatewayStrategy paymentGatewayStrategy;
    private final PaymentRepository paymentRepository;

    @Autowired
    PaymentServiceImpl(PaymentGatewayStrategy paymentGatewayStrategy, PaymentRepository paymentRepository) {
        this.paymentGatewayStrategy = paymentGatewayStrategy;
        this.paymentRepository = paymentRepository;
    }

    @Override
    public String generatePaymentLink(Long orderId) throws RazorpayException, StripeException {
        Long price = 123L;
        // Logic to choose payment gateway based on strategy
        // Call the selected payment gateway to create a payment link

        // 2. Get a payment gateway based upon a `strategy`
        PaymentGatewayAdapter paymentGatewayAdapter = paymentGatewayStrategy.getPaymentGateway();


        String url = "";

        // 3. Call the payment gateway to create a payment link
        try {
            url = paymentGatewayAdapter.createPaymentLink(price);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 4. Persist payment details (link, amount, status)
        try {
            Payment payment = new Payment();
            payment.setAmount(price);
            payment.setPaymentLink(url);
            // When a link is created it's usually PENDING
            payment.setPaymentStatus(PaymentStatus.PENDING);

            // Optionally set reference id if adapter returns one (adapter currently returns only url)
            // payment.setPaymentGatewayReferenceId(...);

            paymentRepository.save(payment);
        } catch (Exception e) {
            // Log and continue - don't fail link generation if DB save fails
            e.printStackTrace();
        }

        // 4. Return the payment link
        return url;

    }
}
