package androidx.compose.ui.input.pointer;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class O0DWnU {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final int aXYSYCVY = osx7Pl0E(0);
    public static final int eLbhX59K = osx7Pl0E(1);
    public static final int zDWsfFRp = osx7Pl0E(2);
    public static final int ivfTYNl = osx7Pl0E(3);
    public static final int osx7Pl0E = osx7Pl0E(4);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return O0DWnU.zDWsfFRp;
        }

        public final int eLbhX59K() {
            return O0DWnU.ivfTYNl;
        }

        public final int eszJ2B0a() {
            return O0DWnU.osx7Pl0E;
        }

        public final int ivfTYNl() {
            return O0DWnU.aXYSYCVY;
        }

        public final int zDWsfFRp() {
            return O0DWnU.eLbhX59K;
        }

        public MY3jR() {
        }
    }

    public static final boolean dUI84(int i10, int i11) {
        return i10 == i11;
    }

    public static int oZ7qYn(int i10) {
        return Integer.hashCode(i10);
    }

    public static String rjljd6i(int i10) {
        if (i10 == 1) {
            return "Touch";
        }
        if (i10 == 2) {
            return "Mouse";
        }
        if (i10 != 3) {
            return i10 != 4 ? SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN : "Eraser";
        }
        return "Stylus";
    }

    public static int osx7Pl0E(int i10) {
        return i10;
    }
}
