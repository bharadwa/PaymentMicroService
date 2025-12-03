package org.bharadwaj.paymentservcie.adapters;

import com.razorpay.RazorpayClient;
import com.stripe.Stripe;
import com.stripe.StripeClient;
import org.bharadwaj.paymentservcie.adapters.razorpay.RazorpayPaymentGatewayAdapter;
import org.bharadwaj.paymentservcie.adapters.stripe.StripePaymentGatewayAdapter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class PaymentGatewayStrategy {

    private static Random random = new Random();

    private final StripeClient stripeClient;

    private final RazorpayClient razorpayClient;

    @Autowired
    PaymentGatewayStrategy(StripeClient stripeClient,RazorpayClient razorpayClient) {
        this.stripeClient = stripeClient;
        this.razorpayClient = razorpayClient;
    }

    public PaymentGatewayAdapter getPaymentGateway() {

        int isEven = random.nextInt(100);
        if (isEven % 2 == 0) {
            return new RazorpayPaymentGatewayAdapter(razorpayClient);
        } else {
            return new StripePaymentGatewayAdapter(stripeClient);
        }
    }
}
