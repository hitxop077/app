package fu36n3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class GU39Hcg {
    public static final boolean aXYSYCVY(long j10) {
        long j11 = (j10 & 9187343241974906880L) ^ 9187343241974906880L;
        return (((~j11) & (j11 - 4294967297L)) & (-9223372034707292160L)) == 0;
    }

    public static final boolean eLbhX59K(long j10) {
        return (j10 & 9223372034707292159L) != 9205357640488583168L;
    }

    public static final long eszJ2B0a(float f10, float f11) {
        return W7Cnq5.ivfTYNl((((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
    }

    public static final long ivfTYNl(long j10, long j11, float f10) {
        float fAXYSYCVY = bz1me5.AAnYcst.aXYSYCVY(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j11 >> 32)), f10);
        float fAXYSYCVY2 = bz1me5.AAnYcst.aXYSYCVY(Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j11 & 4294967295L)), f10);
        return W7Cnq5.ivfTYNl((((long) Float.floatToRawIntBits(fAXYSYCVY)) << 32) | (((long) Float.floatToRawIntBits(fAXYSYCVY2)) & 4294967295L));
    }

    public static final boolean zDWsfFRp(long j10) {
        return (j10 & 9223372034707292159L) == 9205357640488583168L;
    }
}
