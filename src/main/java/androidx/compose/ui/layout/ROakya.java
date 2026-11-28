package androidx.compose.ui.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ROakya {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final long aXYSYCVY = CPitRVD.eszJ2B0a(Float.NaN, Float.NaN);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public static final float aXYSYCVY(long j10) {
        if (!(j10 != aXYSYCVY)) {
            hery3p.MY3jR.aXYSYCVY("ScaleFactor is unspecified");
        }
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    public static final float eLbhX59K(long j10) {
        if (!(j10 != aXYSYCVY)) {
            hery3p.MY3jR.aXYSYCVY("ScaleFactor is unspecified");
        }
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public static long eszJ2B0a(long j10) {
        return j10;
    }
}
