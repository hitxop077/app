package So;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class N1vNRFSd {
    public final String eszJ2B0a;

    public N1vNRFSd(String ipoPaymentHistoryTitle) {
        Intrinsics.checkNotNullParameter(ipoPaymentHistoryTitle, "ipoPaymentHistoryTitle");
        this.eszJ2B0a = ipoPaymentHistoryTitle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof N1vNRFSd) && Intrinsics.areEqual(this.eszJ2B0a, ((N1vNRFSd) obj).eszJ2B0a);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "IPOPaymentHistoryHeaderModel(ipoPaymentHistoryTitle=" + this.eszJ2B0a + ")";
    }
}
