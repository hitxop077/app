package androidx.compose.ui.graphics.colorspace;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {
    public static final long aXYSYCVY;
    public static final long eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final long ivfTYNl;
    public static final long zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long aXYSYCVY() {
            return AAnYcst.aXYSYCVY;
        }

        public final long eLbhX59K() {
            return AAnYcst.eLbhX59K;
        }

        public final long eszJ2B0a() {
            return AAnYcst.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    static {
        long j10 = 3;
        long j11 = j10 << 32;
        aXYSYCVY = zDWsfFRp((((long) 0) & 4294967295L) | j11);
        eLbhX59K = zDWsfFRp((((long) 1) & 4294967295L) | j11);
        zDWsfFRp = zDWsfFRp(j11 | (((long) 2) & 4294967295L));
        ivfTYNl = zDWsfFRp((j10 & 4294967295L) | (((long) 4) << 32));
    }

    public static int dUI84(long j10) {
        return Long.hashCode(j10);
    }

    public static final boolean ivfTYNl(long j10, long j11) {
        return j10 == j11;
    }

    public static String oZ7qYn(long j10) {
        if (ivfTYNl(j10, aXYSYCVY)) {
            return "Rgb";
        }
        if (ivfTYNl(j10, eLbhX59K)) {
            return "Xyz";
        }
        if (ivfTYNl(j10, zDWsfFRp)) {
            return "Lab";
        }
        return ivfTYNl(j10, ivfTYNl) ? "Cmyk" : SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN;
    }

    public static final int osx7Pl0E(long j10) {
        return (int) (j10 >> 32);
    }

    public static long zDWsfFRp(long j10) {
        return j10;
    }
}
