package fxz8mb;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class U080F {
    public static final long aXYSYCVY(long j10, long j11) {
        return fu36n3.GU39Hcg.eszJ2B0a(fu36n3.W7Cnq5.uTIfLNK0(j10) - SFMiYa.zPJpxWz(j11), fu36n3.W7Cnq5.uYRSwDm(j10) - SFMiYa.qLLw0g(j11));
    }

    public static final long eLbhX59K(long j10, long j11) {
        return fu36n3.GU39Hcg.eszJ2B0a(fu36n3.W7Cnq5.uTIfLNK0(j10) + SFMiYa.zPJpxWz(j11), fu36n3.W7Cnq5.uYRSwDm(j10) + SFMiYa.qLLw0g(j11));
    }

    public static final long eszJ2B0a(int i10, int i11) {
        return SFMiYa.ivfTYNl((((long) i11) & 4294967295L) | (((long) i10) << 32));
    }

    public static final long zDWsfFRp(long j10) {
        int iRound = Math.round(fu36n3.W7Cnq5.uTIfLNK0(j10));
        return SFMiYa.ivfTYNl((((long) Math.round(fu36n3.W7Cnq5.uYRSwDm(j10))) & 4294967295L) | (((long) iRound) << 32));
    }
}
