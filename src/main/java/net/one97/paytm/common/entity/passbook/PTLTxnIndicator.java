package net.one97.paytm.common.entity.passbook;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/common/entity/passbook/PTLTxnIndicator;", "", "txnIndicator", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTxnIndicator", "()Ljava/lang/String;", "TXN_INDICATOR_CREDIT", "TXN_INDICATOR_DEBIT", "TXN_INDICATOR_ALL", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum PTLTxnIndicator {
    TXN_INDICATOR_CREDIT("1"),
    TXN_INDICATOR_DEBIT("2"),
    TXN_INDICATOR_ALL(null);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String txnIndicator;

    PTLTxnIndicator(String str) {
        this.txnIndicator = str;
    }

    public static EnumEntries<PTLTxnIndicator> getEntries() {
        return $ENTRIES;
    }

    public final String getTxnIndicator() {
        return this.txnIndicator;
    }
}
