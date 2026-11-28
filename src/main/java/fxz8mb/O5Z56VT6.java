package fxz8mb;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class O5Z56VT6 {
    public static final long aXYSYCVY(long j10) {
        return SFMiYa.ivfTYNl((((j10 << 32) >> 33) & 4294967295L) | ((j10 >> 33) << 32));
    }

    public static final long eLbhX59K(long j10) {
        int iRound = Math.round(fu36n3.VVpVRy.rjljd6i(j10));
        return NUIvmoc.eLbhX59K((((long) Math.round(fu36n3.VVpVRy.dUI84(j10))) & 4294967295L) | (((long) iRound) << 32));
    }

    public static final long eszJ2B0a(int i10, int i11) {
        return NUIvmoc.eLbhX59K((((long) i11) & 4294967295L) | (((long) i10) << 32));
    }

    public static final long ivfTYNl(long j10) {
        return fu36n3.SFMiYa.eszJ2B0a(NUIvmoc.dUI84(j10), NUIvmoc.osx7Pl0E(j10));
    }

    public static final long zDWsfFRp(long j10) {
        int iRjljd6i = (int) fu36n3.VVpVRy.rjljd6i(j10);
        return NUIvmoc.eLbhX59K((((long) ((int) fu36n3.VVpVRy.dUI84(j10))) & 4294967295L) | (((long) iRjljd6i) << 32));
    }
}
