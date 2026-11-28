package androidx.compose.ui.graphics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class DVb0tc {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final int aXYSYCVY = zDWsfFRp(0);
    public static final int eLbhX59K = zDWsfFRp(1);
    public static final int zDWsfFRp = zDWsfFRp(2);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return DVb0tc.eLbhX59K;
        }

        public final int eLbhX59K() {
            return DVb0tc.zDWsfFRp;
        }

        public final int eszJ2B0a() {
            return DVb0tc.aXYSYCVY;
        }

        public MY3jR() {
        }
    }

    public static String dUI84(int i10) {
        if (ivfTYNl(i10, aXYSYCVY)) {
            return "Butt";
        }
        if (ivfTYNl(i10, eLbhX59K)) {
            return "Round";
        }
        return ivfTYNl(i10, zDWsfFRp) ? "Square" : SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN;
    }

    public static final boolean ivfTYNl(int i10, int i11) {
        return i10 == i11;
    }

    public static int osx7Pl0E(int i10) {
        return Integer.hashCode(i10);
    }

    public static int zDWsfFRp(int i10) {
        return i10;
    }
}
