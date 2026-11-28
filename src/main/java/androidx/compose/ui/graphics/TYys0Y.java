package androidx.compose.ui.graphics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class TYys0Y {
    public final int eszJ2B0a;
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = dUI84(0);
    public static final int zDWsfFRp = dUI84(1);
    public static final int ivfTYNl = dUI84(2);
    public static final int osx7Pl0E = dUI84(3);
    public static final int dUI84 = dUI84(4);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return TYys0Y.eLbhX59K;
        }

        public final int eLbhX59K() {
            return TYys0Y.osx7Pl0E;
        }

        public final int eszJ2B0a() {
            return TYys0Y.zDWsfFRp;
        }

        public final int ivfTYNl() {
            return TYys0Y.ivfTYNl;
        }

        public final int zDWsfFRp() {
            return TYys0Y.dUI84;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ TYys0Y(int i10) {
        this.eszJ2B0a = i10;
    }

    public static boolean oZ7qYn(int i10, Object obj) {
        return (obj instanceof TYys0Y) && i10 == ((TYys0Y) obj).q1ORKN();
    }

    public static final /* synthetic */ TYys0Y osx7Pl0E(int i10) {
        return new TYys0Y(i10);
    }

    public static String qLLw0g(int i10) {
        if (rjljd6i(i10, eLbhX59K)) {
            return "Argb8888";
        }
        if (rjljd6i(i10, zDWsfFRp)) {
            return "Alpha8";
        }
        if (rjljd6i(i10, ivfTYNl)) {
            return "Rgb565";
        }
        if (rjljd6i(i10, osx7Pl0E)) {
            return "F16";
        }
        return rjljd6i(i10, dUI84) ? "Gpu" : SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN;
    }

    public static final boolean rjljd6i(int i10, int i11) {
        return i10 == i11;
    }

    public static int zPJpxWz(int i10) {
        return Integer.hashCode(i10);
    }

    public boolean equals(Object obj) {
        return oZ7qYn(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return zPJpxWz(this.eszJ2B0a);
    }

    public final /* synthetic */ int q1ORKN() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return qLLw0g(this.eszJ2B0a);
    }

    public static int dUI84(int i10) {
        return i10;
    }
}
