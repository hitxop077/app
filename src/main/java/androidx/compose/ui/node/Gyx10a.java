package androidx.compose.ui.node;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Gyx10a {
    public static final float eLbhX59K(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    public static final int eszJ2B0a(long j10, long j11) {
        boolean zZDWsfFRp = zDWsfFRp(j10);
        if (zZDWsfFRp != zDWsfFRp(j11)) {
            return zZDWsfFRp ? -1 : 1;
        }
        return (int) Math.signum(eLbhX59K(j10) - eLbhX59K(j11));
    }

    public static final boolean zDWsfFRp(long j10) {
        return ((int) (j10 & 4294967295L)) != 0;
    }

    public static long aXYSYCVY(long j10) {
        return j10;
    }
}
