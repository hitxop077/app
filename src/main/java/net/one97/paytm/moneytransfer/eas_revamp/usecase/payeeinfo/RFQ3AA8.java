package net.one97.paytm.moneytransfer.eas_revamp.usecase.payeeinfo;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {
    public final net.one97.paytm.moneytransfer.eas_revamp.repository.MY3jR eszJ2B0a;

    public RFQ3AA8(net.one97.paytm.moneytransfer.eas_revamp.repository.MY3jR cacheRepository) {
        Intrinsics.checkNotNullParameter(cacheRepository, "cacheRepository");
        this.eszJ2B0a = cacheRepository;
    }

    public final Object eszJ2B0a(PaymentBaseClass paymentBaseClass, Continuation continuation) {
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        String receiverVPA = instrumentData != null ? instrumentData.getReceiverVPA() : null;
        InstrumentData instrumentData2 = paymentBaseClass.getInstrumentData();
        String receiverMid = instrumentData2 != null ? instrumentData2.getReceiverMid() : null;
        if (receiverVPA != null && !StringsKt.isBlank(receiverVPA)) {
            return this.eszJ2B0a.aXYSYCVY(receiverVPA, continuation);
        }
        if (receiverMid == null || StringsKt.isBlank(receiverMid)) {
            return null;
        }
        return this.eszJ2B0a.eszJ2B0a(receiverMid, continuation);
    }
}
