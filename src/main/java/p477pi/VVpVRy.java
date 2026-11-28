package p477pi;

import Mg.JmXmcSi;
import Mg.PaymentHistoryTransactionItems;
import Mg.U080F;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class VVpVRy implements Comparator {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public int compare(U080F u080f, U080F u080f2) {
        if (u080f != null && u080f2 != null) {
            JmXmcSi jmXmcSiELbhX59K = u080f.eLbhX59K();
            Intrinsics.checkNotNull(jmXmcSiELbhX59K, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionItems");
            PaymentHistoryTransactionItems paymentHistoryTransactionItems = (PaymentHistoryTransactionItems) jmXmcSiELbhX59K;
            JmXmcSi jmXmcSiELbhX59K2 = u080f2.eLbhX59K();
            Intrinsics.checkNotNull(jmXmcSiELbhX59K2, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionItems");
            PaymentHistoryTransactionItems paymentHistoryTransactionItems2 = (PaymentHistoryTransactionItems) jmXmcSiELbhX59K2;
            Long txnDate = paymentHistoryTransactionItems.getTxnDate();
            long jLongValue = txnDate != null ? txnDate.longValue() : 0L;
            Long txnDate2 = paymentHistoryTransactionItems2.getTxnDate();
            if (jLongValue > (txnDate2 != null ? txnDate2.longValue() : 0L)) {
                return -1;
            }
            Long txnDate3 = paymentHistoryTransactionItems.getTxnDate();
            long jLongValue2 = txnDate3 != null ? txnDate3.longValue() : 0L;
            Long txnDate4 = paymentHistoryTransactionItems2.getTxnDate();
            if (jLongValue2 < (txnDate4 != null ? txnDate4.longValue() : 0L)) {
                return 1;
            }
            Long txnDate5 = paymentHistoryTransactionItems.getTxnDate();
            long jLongValue3 = txnDate5 != null ? txnDate5.longValue() : 0L;
            Long txnDate6 = paymentHistoryTransactionItems2.getTxnDate();
            if (txnDate6 == null) {
                txnDate6 = 0L;
            }
            if (jLongValue3 == txnDate6.longValue() && paymentHistoryTransactionItems.getDocUpdatedDate() != null && paymentHistoryTransactionItems2.getDocUpdatedDate() != null) {
                Long docUpdatedDate = paymentHistoryTransactionItems.getDocUpdatedDate();
                long jLongValue4 = docUpdatedDate != null ? docUpdatedDate.longValue() : 0L;
                Long docUpdatedDate2 = paymentHistoryTransactionItems2.getDocUpdatedDate();
                if (jLongValue4 > (docUpdatedDate2 != null ? docUpdatedDate2.longValue() : 0L)) {
                    return -1;
                }
                Long docUpdatedDate3 = paymentHistoryTransactionItems.getDocUpdatedDate();
                long jLongValue5 = docUpdatedDate3 != null ? docUpdatedDate3.longValue() : 0L;
                Long docUpdatedDate4 = paymentHistoryTransactionItems2.getDocUpdatedDate();
                if (jLongValue5 < (docUpdatedDate4 != null ? docUpdatedDate4.longValue() : 0L)) {
                    return 1;
                }
            }
        }
        return 0;
    }
}
