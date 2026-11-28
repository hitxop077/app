package androidx.compose.ui.semantics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = zDWsfFRp(0);
    public static final int zDWsfFRp = zDWsfFRp(1);
    public final int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return N1vNRFSd.eLbhX59K;
        }

        public final int eszJ2B0a() {
            return N1vNRFSd.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ N1vNRFSd(int i10) {
        this.eszJ2B0a = i10;
    }

    public static int dUI84(int i10) {
        return Integer.hashCode(i10);
    }

    public static final /* synthetic */ N1vNRFSd eLbhX59K(int i10) {
        return new N1vNRFSd(i10);
    }

    public static boolean ivfTYNl(int i10, Object obj) {
        return (obj instanceof N1vNRFSd) && i10 == ((N1vNRFSd) obj).rjljd6i();
    }

    public static String oZ7qYn(int i10) {
        if (osx7Pl0E(i10, eLbhX59K)) {
            return "Polite";
        }
        return osx7Pl0E(i10, zDWsfFRp) ? "Assertive" : SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN;
    }

    public static final boolean osx7Pl0E(int i10, int i11) {
        return i10 == i11;
    }

    public boolean equals(Object obj) {
        return ivfTYNl(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return dUI84(this.eszJ2B0a);
    }

    public final /* synthetic */ int rjljd6i() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return oZ7qYn(this.eszJ2B0a);
    }

    public static int zDWsfFRp(int i10) {
        return i10;
    }
}
