package androidx.compose.ui.semantics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 {
    public final int eszJ2B0a;
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = rjljd6i(0);
    public static final int zDWsfFRp = rjljd6i(1);
    public static final int ivfTYNl = rjljd6i(2);
    public static final int osx7Pl0E = rjljd6i(3);
    public static final int dUI84 = rjljd6i(4);
    public static final int oZ7qYn = rjljd6i(5);
    public static final int rjljd6i = rjljd6i(6);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return W7Cnq5.zDWsfFRp;
        }

        public final int dUI84() {
            return W7Cnq5.dUI84;
        }

        public final int eLbhX59K() {
            return W7Cnq5.rjljd6i;
        }

        public final int eszJ2B0a() {
            return W7Cnq5.eLbhX59K;
        }

        public final int ivfTYNl() {
            return W7Cnq5.osx7Pl0E;
        }

        public final int osx7Pl0E() {
            return W7Cnq5.ivfTYNl;
        }

        public final int zDWsfFRp() {
            return W7Cnq5.oZ7qYn;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ W7Cnq5(int i10) {
        this.eszJ2B0a = i10;
    }

    public static final /* synthetic */ W7Cnq5 oZ7qYn(int i10) {
        return new W7Cnq5(i10);
    }

    public static int q1ORKN(int i10) {
        return Integer.hashCode(i10);
    }

    public static final boolean qLLw0g(int i10, int i11) {
        return i10 == i11;
    }

    public static String uTIfLNK0(int i10) {
        if (qLLw0g(i10, eLbhX59K)) {
            return "Button";
        }
        if (qLLw0g(i10, zDWsfFRp)) {
            return "Checkbox";
        }
        if (qLLw0g(i10, ivfTYNl)) {
            return "Switch";
        }
        if (qLLw0g(i10, osx7Pl0E)) {
            return "RadioButton";
        }
        if (qLLw0g(i10, dUI84)) {
            return p497q7.SFMiYa.PARAM_TAB_NAME;
        }
        if (qLLw0g(i10, oZ7qYn)) {
            return SFConstants.IMAGE;
        }
        return qLLw0g(i10, rjljd6i) ? "DropdownList" : SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN;
    }

    public static boolean zPJpxWz(int i10, Object obj) {
        return (obj instanceof W7Cnq5) && i10 == ((W7Cnq5) obj).uYRSwDm();
    }

    public boolean equals(Object obj) {
        return zPJpxWz(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return q1ORKN(this.eszJ2B0a);
    }

    public String toString() {
        return uTIfLNK0(this.eszJ2B0a);
    }

    public final /* synthetic */ int uYRSwDm() {
        return this.eszJ2B0a;
    }

    public static int rjljd6i(int i10) {
        return i10;
    }
}
