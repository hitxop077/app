package muq3905x;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RkdvoZ {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final Object eszJ2B0a;
    public final int ivfTYNl;
    public final long zDWsfFRp;

    public RkdvoZ(Object obj) {
        this(obj, -1L);
    }

    public boolean aXYSYCVY() {
        return this.aXYSYCVY != -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RkdvoZ)) {
            return false;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) obj;
        return this.eszJ2B0a.equals(rkdvoZ.eszJ2B0a) && this.aXYSYCVY == rkdvoZ.aXYSYCVY && this.eLbhX59K == rkdvoZ.eLbhX59K && this.zDWsfFRp == rkdvoZ.zDWsfFRp && this.ivfTYNl == rkdvoZ.ivfTYNl;
    }

    public RkdvoZ eszJ2B0a(Object obj) {
        return this.eszJ2B0a.equals(obj) ? this : new RkdvoZ(obj, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
    }

    public int hashCode() {
        return ((((((((527 + this.eszJ2B0a.hashCode()) * 31) + this.aXYSYCVY) * 31) + this.eLbhX59K) * 31) + ((int) this.zDWsfFRp)) * 31) + this.ivfTYNl;
    }

    public RkdvoZ(Object obj, long j10) {
        this(obj, -1, -1, j10, -1);
    }

    public RkdvoZ(Object obj, long j10, int i10) {
        this(obj, -1, -1, j10, i10);
    }

    public RkdvoZ(Object obj, int i10, int i11, long j10) {
        this(obj, i10, i11, j10, -1);
    }

    public RkdvoZ(RkdvoZ rkdvoZ) {
        this.eszJ2B0a = rkdvoZ.eszJ2B0a;
        this.aXYSYCVY = rkdvoZ.aXYSYCVY;
        this.eLbhX59K = rkdvoZ.eLbhX59K;
        this.zDWsfFRp = rkdvoZ.zDWsfFRp;
        this.ivfTYNl = rkdvoZ.ivfTYNl;
    }

    public RkdvoZ(Object obj, int i10, int i11, long j10, int i12) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = j10;
        this.ivfTYNl = i12;
    }
}
