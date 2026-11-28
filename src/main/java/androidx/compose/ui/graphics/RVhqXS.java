package androidx.compose.ui.graphics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RVhqXS {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final int aXYSYCVY = ivfTYNl(0);
    public static final int eLbhX59K = ivfTYNl(1);
    public static final int zDWsfFRp = ivfTYNl(2);
    public static final int ivfTYNl = ivfTYNl(3);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return RVhqXS.ivfTYNl;
        }

        public final int eLbhX59K() {
            return RVhqXS.zDWsfFRp;
        }

        public final int eszJ2B0a() {
            return RVhqXS.aXYSYCVY;
        }

        public final int zDWsfFRp() {
            return RVhqXS.eLbhX59K;
        }

        public MY3jR() {
        }
    }

    public static int dUI84(int i10) {
        return Integer.hashCode(i10);
    }

    public static String oZ7qYn(int i10) {
        if (osx7Pl0E(i10, aXYSYCVY)) {
            return "Clamp";
        }
        if (osx7Pl0E(i10, eLbhX59K)) {
            return "Repeated";
        }
        if (osx7Pl0E(i10, zDWsfFRp)) {
            return "Mirror";
        }
        return osx7Pl0E(i10, ivfTYNl) ? "Decal" : SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN;
    }

    public static final boolean osx7Pl0E(int i10, int i11) {
        return i10 == i11;
    }

    public static int ivfTYNl(int i10) {
        return i10;
    }
}
