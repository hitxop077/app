package bcbyb2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AliKj1I {
    public final String aXYSYCVY;
    public final long dUI84;
    public final long eLbhX59K;
    public final String eszJ2B0a;
    public final long ivfTYNl;
    public final Long oZ7qYn;
    public final long osx7Pl0E;
    public final Boolean qLLw0g;
    public final Long rjljd6i;
    public final long zDWsfFRp;
    public final Long zPJpxWz;

    public AliKj1I(String str, String str2, long j10, long j11, long j12, long j13, Long l10, Long l11, Long l12, Boolean bool) {
        this(str, str2, 0L, 0L, 0L, j12, 0L, null, null, null, null);
    }

    public final AliKj1I aXYSYCVY(long j10, long j11) {
        return new AliKj1I(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, j10, Long.valueOf(j11), this.rjljd6i, this.zPJpxWz, this.qLLw0g);
    }

    public final AliKj1I eLbhX59K(Long l10, Long l11, Boolean bool) {
        return new AliKj1I(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, l10, l11, (bool == null || bool.booleanValue()) ? bool : null);
    }

    public final AliKj1I eszJ2B0a(long j10) {
        return new AliKj1I(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, j10, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g);
    }

    public AliKj1I(String str, String str2, long j10, long j11, long j12, long j13, long j14, Long l10, Long l11, Long l12, Boolean bool) {
        f5zilcb.VVpVRy.dUI84(str);
        f5zilcb.VVpVRy.dUI84(str2);
        f5zilcb.VVpVRy.eszJ2B0a(j10 >= 0);
        f5zilcb.VVpVRy.eszJ2B0a(j11 >= 0);
        f5zilcb.VVpVRy.eszJ2B0a(j12 >= 0);
        f5zilcb.VVpVRy.eszJ2B0a(j14 >= 0);
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = j10;
        this.zDWsfFRp = j11;
        this.ivfTYNl = j12;
        this.osx7Pl0E = j13;
        this.dUI84 = j14;
        this.oZ7qYn = l10;
        this.rjljd6i = l11;
        this.zPJpxWz = l12;
        this.qLLw0g = bool;
    }
}
