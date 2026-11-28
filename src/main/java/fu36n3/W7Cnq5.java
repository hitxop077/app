package fu36n3;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 {
    public final long eszJ2B0a;
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final long eLbhX59K = ivfTYNl(0);
    public static final long zDWsfFRp = ivfTYNl(9187343241974906880L);
    public static final long ivfTYNl = ivfTYNl(9205357640488583168L);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long aXYSYCVY() {
            return W7Cnq5.ivfTYNl;
        }

        public final long eLbhX59K() {
            return W7Cnq5.eLbhX59K;
        }

        public final long eszJ2B0a() {
            return W7Cnq5.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ W7Cnq5(long j10) {
        this.eszJ2B0a = j10;
    }

    public static /* synthetic */ long dUI84(long j10, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = Float.intBitsToFloat((int) (j10 >> 32));
        }
        if ((i10 & 2) != 0) {
            f11 = Float.intBitsToFloat((int) (4294967295L & j10));
        }
        return osx7Pl0E(j10, f10, f11);
    }

    public static final long jAM6dcNA(long j10, long j11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) + Float.intBitsToFloat((int) (j11 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) + Float.intBitsToFloat((int) (j11 & 4294967295L));
        return ivfTYNl((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
    }

    public static final boolean mTWLV(long j10) {
        long j11 = j10 & 9223372034707292159L;
        return (((~j11) & (j11 - 9187343246269874177L)) & (-9223372034707292160L)) == -9223372034707292160L;
    }

    public static final long n84TFkA9(long j10) {
        return ivfTYNl(j10 ^ (-9223372034707292160L));
    }

    public static final long oZ7qYn(long j10, float f10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) / f10;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) / f10;
        return ivfTYNl((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
    }

    public static final long osx7Pl0E(long j10, float f10, float f11) {
        return ivfTYNl((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
    }

    public static String oyaOvpOs(long j10) {
        if (!GU39Hcg.eLbhX59K(j10)) {
            return "Offset.Unspecified";
        }
        return "Offset(" + RFQ3AA8.eszJ2B0a(uTIfLNK0(j10), 1) + ", " + RFQ3AA8.eszJ2B0a(uYRSwDm(j10), 1) + ')';
    }

    public static final float q1ORKN(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return (fIntBitsToFloat * fIntBitsToFloat) + (fIntBitsToFloat2 * fIntBitsToFloat2);
    }

    public static final float qLLw0g(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return (float) Math.sqrt((fIntBitsToFloat * fIntBitsToFloat) + (fIntBitsToFloat2 * fIntBitsToFloat2));
    }

    public static final long rJCQt16(long j10, long j11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) - Float.intBitsToFloat((int) (j11 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) - Float.intBitsToFloat((int) (j11 & 4294967295L));
        return ivfTYNl((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
    }

    public static boolean rjljd6i(long j10, Object obj) {
        return (obj instanceof W7Cnq5) && j10 == ((W7Cnq5) obj).bsO5Vo();
    }

    public static final long rtsRj(long j10, float f10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) * f10;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) * f10;
        return ivfTYNl((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
    }

    public static final float uTIfLNK0(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    public static final float uYRSwDm(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public static int yxejkub(long j10) {
        return Long.hashCode(j10);
    }

    public static final /* synthetic */ W7Cnq5 zDWsfFRp(long j10) {
        return new W7Cnq5(j10);
    }

    public static final boolean zPJpxWz(long j10, long j11) {
        return j10 == j11;
    }

    public final /* synthetic */ long bsO5Vo() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        return rjljd6i(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return yxejkub(this.eszJ2B0a);
    }

    public String toString() {
        return oyaOvpOs(this.eszJ2B0a);
    }

    public static long ivfTYNl(long j10) {
        return j10;
    }
}
