package net.one97.paytm.moneytransfer.eas_revamp.usecase.payeeinfo;

import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class N1vNRFSd {
    public final PaymentBaseClass eszJ2B0a(PaymentBaseClass base, Te.MY3jR mY3jR) {
        Boolean boolDUI84;
        PaymentData paymentData;
        String userVerifiedName;
        Intrinsics.checkNotNullParameter(base, "base");
        Objects.toString(mY3jR);
        if (mY3jR == null) {
            ReceiverData receiverData = base.getReceiverData();
            if (receiverData != null) {
                receiverData.bsO5Vo(Boolean.FALSE);
            }
            return base;
        }
        ReceiverData receiverData2 = base.getReceiverData();
        if (receiverData2 != null) {
            String strZDWsfFRp = mY3jR.zDWsfFRp();
            receiverData2.wtGiK9b((strZDWsfFRp == null || StringsKt.isBlank(strZDWsfFRp)) ? receiverData2.getName() : mY3jR.zDWsfFRp());
            String strIvfTYNl = mY3jR.ivfTYNl();
            receiverData2.aNB31q((strIvfTYNl == null || StringsKt.isBlank(strIvfTYNl) || !((userVerifiedName = receiverData2.getUserVerifiedName()) == null || StringsKt.isBlank(userVerifiedName))) ? receiverData2.getUserVerifiedName() : mY3jR.ivfTYNl());
            InstrumentData instrumentData = base.getInstrumentData();
            if (instrumentData == null || !instrumentData.oyaOvpOs()) {
                receiverData2.jdF33N(mY3jR.osx7Pl0E());
            }
            receiverData2.bsO5Vo(Boolean.TRUE);
        }
        if (base.getPaymentData() == null) {
            base.bzHsCEa(new PaymentData(null, null, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217727, null));
        }
        String strAXYSYCVY = mY3jR.aXYSYCVY();
        if (strAXYSYCVY != null && (paymentData = base.getPaymentData()) != null) {
            paymentData.f4bPf(strAXYSYCVY);
        }
        if ((base instanceof IntentPaymentModelClass) && (boolDUI84 = mY3jR.dUI84()) != null) {
            ((IntentPaymentModelClass) base).tF6en9aP(boolDUI84.booleanValue());
        }
        InstrumentData instrumentData2 = base.getInstrumentData();
        if (instrumentData2 != null) {
            instrumentData2.wtGiK9b(mY3jR.eLbhX59K());
        }
        InstrumentData instrumentData3 = base.getInstrumentData();
        if (instrumentData3 != null) {
            instrumentData3.gA0EO(mY3jR.osx7Pl0E());
        }
        return base;
    }
}
