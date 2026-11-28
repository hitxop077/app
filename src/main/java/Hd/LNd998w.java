package Hd;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public final RFQ3AA8 aXYSYCVY;
    public final String eLbhX59K;
    public final boolean eszJ2B0a;
    public final boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LNd998w aXYSYCVY(String str) {
            return new LNd998w(true, null, str, true);
        }

        public final LNd998w eLbhX59K(RFQ3AA8 reason, String str) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new LNd998w(false, reason, str, false, 8, null);
        }

        public final LNd998w eszJ2B0a(String str) {
            return new LNd998w(true, null, str, false, 8, null);
        }

        public MY3jR() {
        }
    }

    public LNd998w(boolean z10, RFQ3AA8 rfq3aa8, String str, boolean z11) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = rfq3aa8;
        this.eLbhX59K = str;
        this.zDWsfFRp = z11;
    }

    public final RFQ3AA8 aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final boolean eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return this.eszJ2B0a == lNd998w.eszJ2B0a && this.aXYSYCVY == lNd998w.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K) && this.zDWsfFRp == lNd998w.zDWsfFRp;
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.eszJ2B0a) * 31;
        RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (rfq3aa8 == null ? 0 : rfq3aa8.hashCode())) * 31;
        String str = this.eLbhX59K;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.zDWsfFRp);
    }

    public final boolean zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return lkIInf.CgkPR + this.eszJ2B0a + ", reason=" + this.aXYSYCVY + ", normalizedHost=" + this.eLbhX59K + ", isBypassed=" + this.zDWsfFRp + ")";
    }

    public /* synthetic */ LNd998w(boolean z10, RFQ3AA8 rfq3aa8, String str, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, rfq3aa8, str, (i10 & 8) != 0 ? false : z11);
    }
}
