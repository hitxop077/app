package Je;

import android.view.View;
import android.view.animation.CycleInterpolator;
import android.view.animation.TranslateAnimation;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.deeplink.DeeplinkPaymentModel;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class LNd998w {
    public static final Ce.MY3jR aXYSYCVY() {
        return SvaBAkIt.aXYSYCVY.eszJ2B0a();
    }

    public static final boolean dUI84(PaymentBaseClass paymentBaseClass) {
        return (paymentBaseClass == null || (paymentBaseClass instanceof DeeplinkPaymentModel) || !(paymentBaseClass instanceof ScanPaymentModelClass)) ? false : true;
    }

    public static final void eLbhX59K(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final double eszJ2B0a(String str) {
        Double doubleOrNull;
        if (str == null || (doubleOrNull = StringsKt.toDoubleOrNull(str)) == null) {
            return 0.0d;
        }
        return doubleOrNull.doubleValue();
    }

    public static final boolean ivfTYNl(PaymentBaseClass paymentBaseClass) {
        return (paymentBaseClass == null || (paymentBaseClass instanceof ScanPaymentModelClass) || !(paymentBaseClass instanceof IntentPaymentModelClass)) ? false : true;
    }

    public static final int oZ7qYn(double d10) {
        return new BigDecimal(d10).setScale(0, RoundingMode.HALF_DOWN).intValue();
    }

    public static final boolean osx7Pl0E(PaymentBaseClass paymentBaseClass) {
        IntentPaymentModelClass intentPaymentModelClass = paymentBaseClass instanceof IntentPaymentModelClass ? (IntentPaymentModelClass) paymentBaseClass : null;
        return intentPaymentModelClass != null && intentPaymentModelClass.getIsReplayIntent();
    }

    public static final void rjljd6i(View view, long j10, float f10, float f11) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, f10, 0.0f, 0.0f);
        translateAnimation.setDuration(j10);
        translateAnimation.setInterpolator(new CycleInterpolator(f11));
        view.startAnimation(translateAnimation);
    }

    public static final boolean zDWsfFRp(PaymentBaseClass paymentBaseClass) {
        return paymentBaseClass != null && (paymentBaseClass instanceof CollectPaymentModelClass);
    }
}
