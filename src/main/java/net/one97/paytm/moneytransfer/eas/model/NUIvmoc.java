package net.one97.paytm.moneytransfer.eas.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class NUIvmoc {
    public String aXYSYCVY;
    public String eLbhX59K;
    public boolean eszJ2B0a;

    public NUIvmoc(boolean z10, String txnSnackBarMessage, String txnSnackBarHeader) {
        Intrinsics.checkNotNullParameter(txnSnackBarMessage, "txnSnackBarMessage");
        Intrinsics.checkNotNullParameter(txnSnackBarHeader, "txnSnackBarHeader");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = txnSnackBarMessage;
        this.eLbhX59K = txnSnackBarHeader;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NUIvmoc)) {
            return false;
        }
        NUIvmoc nUIvmoc = (NUIvmoc) obj;
        return this.eszJ2B0a == nUIvmoc.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, nUIvmoc.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, nUIvmoc.eLbhX59K);
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "TxnSnackBarCollect(isShowTxnSnackBar=" + this.eszJ2B0a + ", txnSnackBarMessage=" + this.aXYSYCVY + ", txnSnackBarHeader=" + this.eLbhX59K + ")";
    }
}
