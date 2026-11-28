package fu36n3;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {
    public static final C1373MY3jR eszJ2B0a = new C1373MY3jR(null);
    public static final long aXYSYCVY = AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: fu36n3.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1373MY3jR {
        public /* synthetic */ C1373MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long eszJ2B0a() {
            return MY3jR.aXYSYCVY;
        }

        public C1373MY3jR() {
        }
    }

    public static String dUI84(long j10) {
        if (zDWsfFRp(j10) == ivfTYNl(j10)) {
            return "CornerRadius.circular(" + RFQ3AA8.eszJ2B0a(zDWsfFRp(j10), 1) + ')';
        }
        return "CornerRadius.elliptical(" + RFQ3AA8.eszJ2B0a(zDWsfFRp(j10), 1) + ", " + RFQ3AA8.eszJ2B0a(ivfTYNl(j10), 1) + ')';
    }

    public static final boolean eLbhX59K(long j10, long j11) {
        return j10 == j11;
    }

    public static final float ivfTYNl(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public static int osx7Pl0E(long j10) {
        return Long.hashCode(j10);
    }

    public static final float zDWsfFRp(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    public static long aXYSYCVY(long j10) {
        return j10;
    }
}
