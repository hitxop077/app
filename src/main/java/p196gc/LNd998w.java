package p196gc;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import p656vg.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final boolean aXYSYCVY;
        public final boolean eLbhX59K;
        public final boolean eszJ2B0a;

        public MY3jR(boolean z10, boolean z11, boolean z12) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = z11;
            this.eLbhX59K = z12;
        }

        public final boolean aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final boolean eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K;
        }

        public final boolean eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "Resolved(upsConsentProvided=" + this.eszJ2B0a + ", upsConsentBoxVisible=" + this.aXYSYCVY + ", tncCreditConsentProvided=" + this.eLbhX59K + ")";
        }
    }

    public final MY3jR eszJ2B0a(Bundle h5Bundle) {
        Intrinsics.checkNotNullParameter(h5Bundle, "h5Bundle");
        N1vNRFSd n1vNRFSdAXYSYCVY = p656vg.LNd998w.eszJ2B0a.aXYSYCVY();
        return n1vNRFSdAXYSYCVY != null ? new MY3jR(n1vNRFSdAXYSYCVY.eLbhX59K(), n1vNRFSdAXYSYCVY.aXYSYCVY(), n1vNRFSdAXYSYCVY.eszJ2B0a()) : new MY3jR(h5Bundle.getBoolean("ups_consent", p261ig.LNd998w.bsO5Vo().tF6en9aP()), h5Bundle.getBoolean("ups_consent_box_visible", p261ig.LNd998w.bsO5Vo().leZeY()), h5Bundle.getBoolean("tnc_credit_consent", false));
    }
}
