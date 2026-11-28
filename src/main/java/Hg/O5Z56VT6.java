package Hg;

import Mg.PaymentHistoryTransactionItems;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class O5Z56VT6 {
    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    public static final PBSelectedTransaction eszJ2B0a(PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        String name;
        String str;
        Intrinsics.checkNotNullParameter(paymentHistoryTransactionItems, "<this>");
        Mg.Jg4Z0Io9 uthLocal = paymentHistoryTransactionItems.getUthLocal();
        String strRjljd6i = uthLocal != null ? uthLocal.rjljd6i() : null;
        if (strRjljd6i == null || strRjljd6i.length() == 0) {
            SecondPartyInfo secondPartyInfo = paymentHistoryTransactionItems.getSecondPartyInfo();
            if (secondPartyInfo != null) {
                name = secondPartyInfo.getName();
                str = name;
            } else {
                str = null;
            }
        } else {
            Mg.Jg4Z0Io9 uthLocal2 = paymentHistoryTransactionItems.getUthLocal();
            if (uthLocal2 != null) {
                name = uthLocal2.rjljd6i();
                str = name;
            } else {
                str = null;
            }
        }
        String sourceTxnId = paymentHistoryTransactionItems.getSourceTxnId();
        String txnId = paymentHistoryTransactionItems.getTxnId();
        Double amount = paymentHistoryTransactionItems.getAmount();
        Long txnDate = paymentHistoryTransactionItems.getTxnDate();
        Mg.Jg4Z0Io9 uthLocal3 = paymentHistoryTransactionItems.getUthLocal();
        String strQLLw0g = uthLocal3 != null ? uthLocal3.qLLw0g() : null;
        Mg.Jg4Z0Io9 uthLocal4 = paymentHistoryTransactionItems.getUthLocal();
        Object objQ1ORKN = uthLocal4 != null ? uthLocal4.q1ORKN() : null;
        return new PBSelectedTransaction(sourceTxnId, txnId, amount, txnDate, str, strQLLw0g, objQ1ORKN instanceof String ? (String) objQ1ORKN : null);
    }
}
