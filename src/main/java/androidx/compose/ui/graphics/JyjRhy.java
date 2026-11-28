package androidx.compose.ui.graphics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JyjRhy {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final int aXYSYCVY = eLbhX59K(0);
    public static final int eLbhX59K = eLbhX59K(1);
    public static final int zDWsfFRp = eLbhX59K(2);
    public static final int ivfTYNl = eLbhX59K(3);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return JyjRhy.aXYSYCVY;
        }

        public final int eszJ2B0a() {
            return JyjRhy.eLbhX59K;
        }

        public MY3jR() {
        }
    }

    public static int ivfTYNl(int i10) {
        return Integer.hashCode(i10);
    }

    public static String osx7Pl0E(int i10) {
        if (zDWsfFRp(i10, aXYSYCVY)) {
            return "None";
        }
        if (zDWsfFRp(i10, eLbhX59K)) {
            return "Low";
        }
        if (zDWsfFRp(i10, zDWsfFRp)) {
            return "Medium";
        }
        return zDWsfFRp(i10, ivfTYNl) ? "High" : SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN;
    }

    public static final boolean zDWsfFRp(int i10, int i11) {
        return i10 == i11;
    }

    public static int eLbhX59K(int i10) {
        return i10;
    }
}
