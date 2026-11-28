package Wg;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class N1vNRFSd {
    public final String aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;

    public N1vNRFSd(String tag, String amountInput, boolean z10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(amountInput, "amountInput");
        this.eszJ2B0a = tag;
        this.aXYSYCVY = amountInput;
        this.eLbhX59K = z10;
    }

    public static /* synthetic */ N1vNRFSd aXYSYCVY(N1vNRFSd n1vNRFSd, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = n1vNRFSd.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            str2 = n1vNRFSd.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            z10 = n1vNRFSd.eLbhX59K;
        }
        return n1vNRFSd.eszJ2B0a(str, str2, z10);
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && this.eLbhX59K == n1vNRFSd.eLbhX59K;
    }

    public final N1vNRFSd eszJ2B0a(String tag, String amountInput, boolean z10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(amountInput, "amountInput");
        return new N1vNRFSd(tag, amountInput, z10);
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K);
    }

    public final boolean ivfTYNl() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "CategoryBudgetUiState(tag=" + this.eszJ2B0a + ", amountInput=" + this.aXYSYCVY + ", isSubmitting=" + this.eLbhX59K + ")";
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ N1vNRFSd(String str, String str2, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? false : z10);
    }
}
