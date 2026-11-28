package p444of;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.eas.model.XbU7b;
import net.one97.paytm.pluginupi.common.model.LksRT6;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final List eszJ2B0a(List instruments, PaymentBaseClass paymentBaseClass, ArrayList mccBlockList) {
        Boolean isDataUpdatedByClientCache;
        Intrinsics.checkNotNullParameter(instruments, "instruments");
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        Intrinsics.checkNotNullParameter(mccBlockList, "mccBlockList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z10 = (paymentBaseClass instanceof IntentPaymentModelClass) || (paymentBaseClass instanceof CollectPaymentModelClass);
        PaymentData paymentData = paymentBaseClass.getPaymentData();
        String mcc = paymentData != null ? paymentData.getMcc() : null;
        Iterator it2 = instruments.iterator();
        while (it2.hasNext()) {
            XbU7b xbU7b = (XbU7b) it2.next();
            if (Intrinsics.areEqual(xbU7b.getAccountType(), "CREDIT") || Intrinsics.areEqual(Boolean.TRUE, xbU7b.isUpiCreditLine())) {
                if (z10 && mcc != null && (!StringsKt.isBlank(mcc)) && !mccBlockList.isEmpty() && !mccBlockList.contains(mcc)) {
                    xbU7b.setPaymentMode(Intrinsics.areEqual(xbU7b.getAccountType(), "CREDIT") ? LksRT6.MY3jR.UPI_CC : LksRT6.MY3jR.UPI_MPIN);
                    ReceiverData receiverData = paymentBaseClass.getReceiverData();
                    xbU7b.setLoading((receiverData == null || (isDataUpdatedByClientCache = receiverData.getIsDataUpdatedByClientCache()) == null || !(isDataUpdatedByClientCache.booleanValue() ^ true)) ? false : true);
                }
            } else if (xbU7b.getPaymentMode() == LksRT6.MY3jR.UPI) {
                xbU7b.setPaymentMode(LksRT6.MY3jR.UPI_MPIN);
            }
            linkedHashMap.put(xbU7b.getPrefferedAccRefId() + xbU7b.getPaymentMode(), xbU7b);
        }
        Collection collectionValues = linkedHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues);
    }
}
