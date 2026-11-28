package Mg;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class U080F {
    public JmXmcSi aXYSYCVY;
    public final int eszJ2B0a;

    public U080F(int i10, JmXmcSi item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = item;
    }

    public static /* synthetic */ U080F aXYSYCVY(U080F u080f, int i10, JmXmcSi jmXmcSi, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = u080f.eszJ2B0a;
        }
        if ((i11 & 2) != 0) {
            jmXmcSi = u080f.aXYSYCVY;
        }
        return u080f.eszJ2B0a(i10, jmXmcSi);
    }

    public final JmXmcSi eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U080F)) {
            return false;
        }
        int i10 = this.eszJ2B0a;
        if (i10 == 1) {
            JmXmcSi jmXmcSi = this.aXYSYCVY;
            if (jmXmcSi instanceof PaymentHistoryTransactionItems) {
                U080F u080f = (U080F) obj;
                if (i10 == u080f.eszJ2B0a) {
                    Intrinsics.checkNotNull(jmXmcSi, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionItems");
                    String sourceTxnId = ((PaymentHistoryTransactionItems) jmXmcSi).getSourceTxnId();
                    JmXmcSi jmXmcSi2 = u080f.aXYSYCVY;
                    Intrinsics.checkNotNull(jmXmcSi2, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionItems");
                    if (Intrinsics.areEqual(sourceTxnId, ((PaymentHistoryTransactionItems) jmXmcSi2).getSourceTxnId())) {
                        return true;
                    }
                }
                return false;
            }
        }
        U080F u080f2 = (U080F) obj;
        return i10 == u080f2.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, u080f2.aXYSYCVY);
    }

    public final U080F eszJ2B0a(int i10, JmXmcSi item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return new U080F(i10, item);
    }

    public int hashCode() {
        int i10 = this.eszJ2B0a;
        if (i10 != 1) {
            return Integer.hashCode(i10) + this.aXYSYCVY.hashCode();
        }
        try {
            int iHashCode = Integer.hashCode(i10);
            JmXmcSi jmXmcSi = this.aXYSYCVY;
            Intrinsics.checkNotNull(jmXmcSi, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionItems");
            return iHashCode + ((PaymentHistoryTransactionItems) jmXmcSi).getSourceTxnId().hashCode();
        } catch (Exception e10) {
            Ac.HicDZW.aXYSYCVY(6, "UTHBaseModelHashcodeException", this.eszJ2B0a + " " + this.aXYSYCVY + " " + e10.getMessage());
            return Integer.hashCode(this.eszJ2B0a) + this.aXYSYCVY.hashCode();
        }
    }

    public final void ivfTYNl(JmXmcSi jmXmcSi) {
        Intrinsics.checkNotNullParameter(jmXmcSi, "<set-?>");
        this.aXYSYCVY = jmXmcSi;
    }

    public String toString() {
        return "UTHBaseModel(type=" + this.eszJ2B0a + ", item=" + this.aXYSYCVY + ")";
    }

    public final int zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
