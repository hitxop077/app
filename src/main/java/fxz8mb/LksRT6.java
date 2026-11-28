package fxz8mb;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LksRT6 {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final long eLbhX59K = eLbhX59K(0);
    public final long eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long eszJ2B0a() {
            return LksRT6.eLbhX59K;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ LksRT6(long j10) {
        this.eszJ2B0a = j10;
    }

    public static final /* synthetic */ LksRT6 aXYSYCVY(long j10) {
        return new LksRT6(j10);
    }

    public static final boolean dUI84(long j10, long j11) {
        return j10 == j11;
    }

    public static /* synthetic */ long ivfTYNl(long j10, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = Float.intBitsToFloat((int) (j10 >> 32));
        }
        if ((i10 & 2) != 0) {
            f11 = Float.intBitsToFloat((int) (4294967295L & j10));
        }
        return zDWsfFRp(j10, f10, f11);
    }

    public static final float oZ7qYn(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    public static boolean osx7Pl0E(long j10, Object obj) {
        return (obj instanceof LksRT6) && j10 == ((LksRT6) obj).yxejkub();
    }

    public static final long q1ORKN(long j10, long j11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) + Float.intBitsToFloat((int) (j11 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) + Float.intBitsToFloat((int) (j11 & 4294967295L));
        return eLbhX59K((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
    }

    public static final long qLLw0g(long j10, long j11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) - Float.intBitsToFloat((int) (j11 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) - Float.intBitsToFloat((int) (j11 & 4294967295L));
        return eLbhX59K((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
    }

    public static final float rjljd6i(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public static final long uTIfLNK0(long j10, float f10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) * f10;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) * f10;
        return eLbhX59K((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
    }

    public static String uYRSwDm(long j10) {
        return '(' + oZ7qYn(j10) + ", " + rjljd6i(j10) + ") px/sec";
    }

    public static final long zDWsfFRp(long j10, float f10, float f11) {
        return eLbhX59K((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
    }

    public static int zPJpxWz(long j10) {
        return Long.hashCode(j10);
    }

    public boolean equals(Object obj) {
        return osx7Pl0E(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return zPJpxWz(this.eszJ2B0a);
    }

    public String toString() {
        return uYRSwDm(this.eszJ2B0a);
    }

    public final /* synthetic */ long yxejkub() {
        return this.eszJ2B0a;
    }

    public static long eLbhX59K(long j10) {
        return j10;
    }
}
