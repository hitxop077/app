package Y2;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd implements com.paytm.android.chat.base.JQAVH {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final N1vNRFSd osx7Pl0E = new N1vNRFSd("", "", false, false, 8, null);
    public final String aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final N1vNRFSd eszJ2B0a() {
            return N1vNRFSd.osx7Pl0E;
        }

        public MY3jR() {
        }
    }

    public N1vNRFSd(String accNumber, String ifscCode, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(accNumber, "accNumber");
        Intrinsics.checkNotNullParameter(ifscCode, "ifscCode");
        this.eszJ2B0a = accNumber;
        this.aXYSYCVY = ifscCode;
        this.eLbhX59K = z10;
        this.zDWsfFRp = z11;
    }

    public static /* synthetic */ N1vNRFSd eLbhX59K(N1vNRFSd n1vNRFSd, String str, String str2, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = n1vNRFSd.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            str2 = n1vNRFSd.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            z10 = n1vNRFSd.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            z11 = n1vNRFSd.zDWsfFRp;
        }
        return n1vNRFSd.aXYSYCVY(str, str2, z10, z11);
    }

    public final N1vNRFSd aXYSYCVY(String accNumber, String ifscCode, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(accNumber, "accNumber");
        Intrinsics.checkNotNullParameter(ifscCode, "ifscCode");
        return new N1vNRFSd(accNumber, ifscCode, z10, z11);
    }

    public final boolean dUI84() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && this.eLbhX59K == n1vNRFSd.eLbhX59K && this.zDWsfFRp == n1vNRFSd.zDWsfFRp;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp);
    }

    public final boolean ivfTYNl() {
        return this.eLbhX59K;
    }

    public final String osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "BankDetailsUIData(accNumber=" + this.eszJ2B0a + ", ifscCode=" + this.aXYSYCVY + ", copyFeatureEnabled=" + this.eLbhX59K + ", isExpanded=" + this.zDWsfFRp + ")";
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ N1vNRFSd(String str, String str2, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z10, (i10 & 8) != 0 ? false : z11);
    }
}
