package fu36n3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class SFMiYa {
    public static final long aXYSYCVY(long j10) {
        if (j10 == 9205357640488583168L) {
            LNd998w.eszJ2B0a("Size is unspecified");
        }
        return GU39Hcg.eszJ2B0a(Float.intBitsToFloat((int) (j10 >> 32)) / 2.0f, Float.intBitsToFloat((int) (j10 & 4294967295L)) / 2.0f);
    }

    public static final HicDZW eLbhX59K(long j10) {
        return JQAVH.aXYSYCVY(W7Cnq5.aXYSYCVY.eLbhX59K(), j10);
    }

    public static final long eszJ2B0a(float f10, float f11) {
        return VVpVRy.zDWsfFRp((((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
    }
}
