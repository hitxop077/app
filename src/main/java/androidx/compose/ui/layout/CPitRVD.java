package androidx.compose.ui.layout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class CPitRVD {
    public static final long aXYSYCVY(long j10, long j11) {
        return fu36n3.SFMiYa.eszJ2B0a(fu36n3.VVpVRy.rjljd6i(j10) * ROakya.aXYSYCVY(j11), fu36n3.VVpVRy.dUI84(j10) * ROakya.eLbhX59K(j11));
    }

    public static final long eLbhX59K(long j10, long j11) {
        return aXYSYCVY(j11, j10);
    }

    public static final long eszJ2B0a(float f10, float f11) {
        return ROakya.eszJ2B0a((((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
    }
}
