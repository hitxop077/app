package net.one97.paytm.moneytransfer.eas.view.fragment;

import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.deeplink.DeeplinkPaymentModel;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.UpiMerchantIntentPaymentModelClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public interface MY3jR {
    Ke.MY3jR aXYSYCVY(PaymentBaseClass paymentBaseClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg gU39Hcg, boolean z10);

    Ke.MY3jR eLbhX59K(PaymentBaseClass paymentBaseClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg gU39Hcg, boolean z10);

    Ke.MY3jR eszJ2B0a(UpiMerchantIntentPaymentModelClass upiMerchantIntentPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg gU39Hcg);

    Ke.MY3jR ivfTYNl(IntentPaymentModelClass intentPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg gU39Hcg);

    Ke.MY3jR osx7Pl0E(CollectPaymentModelClass collectPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg gU39Hcg);

    Ke.MY3jR zDWsfFRp(DeeplinkPaymentModel deeplinkPaymentModel, net.one97.paytm.upi.transaction.common.models.GU39Hcg gU39Hcg);
}
