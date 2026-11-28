package androidx.compose.foundation.text.modifiers;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {
    public static final C0418MY3jR eszJ2B0a = new C0418MY3jR(null);
    public static final long aXYSYCVY = aXYSYCVY(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: androidx.compose.foundation.text.modifiers.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0418MY3jR {
        public /* synthetic */ C0418MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long eszJ2B0a() {
            return MY3jR.aXYSYCVY;
        }

        public C0418MY3jR() {
        }
    }

    public static long aXYSYCVY(float f10, float f11) {
        return eLbhX59K((((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
    }

    public static final float dUI84(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public static final boolean ivfTYNl(long j10, long j11) {
        return j10 == j11;
    }

    public static String oZ7qYn(long j10) {
        return "InlineDensity(density=" + osx7Pl0E(j10) + ", fontScale=" + dUI84(j10) + ')';
    }

    public static final float osx7Pl0E(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    public static long zDWsfFRp(fxz8mb.LNd998w lNd998w) {
        return aXYSYCVY(lNd998w.getDensity(), lNd998w.hdY4U1I());
    }

    public static long eLbhX59K(long j10) {
        return j10;
    }
}
