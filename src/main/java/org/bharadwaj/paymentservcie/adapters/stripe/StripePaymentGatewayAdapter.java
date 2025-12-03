package org.bharadwaj.paymentservcie.adapters.stripe;


import com.stripe.StripeClient;
import com.stripe.model.PaymentLink;
import com.stripe.param.PaymentLinkCreateParams;
import org.bharadwaj.paymentservcie.adapters.PaymentGatewayAdapter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StripePaymentGatewayAdapter implements PaymentGatewayAdapter {
    private final StripeClient stripeClient;

    @Autowired
    public StripePaymentGatewayAdapter(StripeClient stripeClient) {
        this.stripeClient = stripeClient;
    }

    @Override
    public String createPaymentLink(Long price) throws Exception {
        PaymentLinkCreateParams params =
            PaymentLinkCreateParams.builder()
                .setCurrency("inr")
                .addLineItem(
                PaymentLinkCreateParams.LineItem.builder()
                    .setPrice(String.valueOf(price))
                    .setQuantity(1L)
                    .build()
                )
                .setAfterCompletion(
                PaymentLinkCreateParams.AfterCompletion.builder()
                    .setType(PaymentLinkCreateParams.AfterCompletion.Type.REDIRECT)
                    .setRedirect(
                    PaymentLinkCreateParams.AfterCompletion.Redirect.builder()
                        .setUrl("https://bharadwaj.com")
                        .build()
                    )
                    .build()
                )
                .setInvoiceCreation(
                PaymentLinkCreateParams.InvoiceCreation.builder().setEnabled(true).build()
                )
                .setPhoneNumberCollection(
                PaymentLinkCreateParams.PhoneNumberCollection.builder().setEnabled(false).build()
                )
                .build();

        PaymentLink paymentLink = PaymentLink.create(params);

        return paymentLink.getUrl();
    }

}
