package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IGmZk implements LzHtV {
    public final HUwff aXYSYCVY;
    public final VX4rr eLbhX59K;
    public final int eszJ2B0a;
    public final long ivfTYNl;
    public final long zDWsfFRp;

    public /* synthetic */ IGmZk(int i10, HUwff hUwff, VX4rr vX4rr, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, hUwff, vX4rr, j10);
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public long aXYSYCVY(Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        return (((long) this.eszJ2B0a) * this.zDWsfFRp) - this.ivfTYNl;
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public Gyx10a ivfTYNl(long j10, Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        return this.aXYSYCVY.ivfTYNl(oZ7qYn(j10), gyx10a, gyx10a2, rjljd6i(j10, gyx10a, gyx10a3, gyx10a2));
    }

    public final long oZ7qYn(long j10) {
        long j11 = this.ivfTYNl;
        if (j10 + j11 <= 0) {
            return 0L;
        }
        long j12 = j10 + j11;
        long jMin = Math.min(j12 / this.zDWsfFRp, ((long) this.eszJ2B0a) - 1);
        return (this.eLbhX59K == VX4rr.Restart || jMin % ((long) 2) == 0) ? j12 - (jMin * this.zDWsfFRp) : ((jMin + 1) * this.zDWsfFRp) - j12;
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public Gyx10a osx7Pl0E(long j10, Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        return this.aXYSYCVY.osx7Pl0E(oZ7qYn(j10), gyx10a, gyx10a2, rjljd6i(j10, gyx10a, gyx10a3, gyx10a2));
    }

    public final Gyx10a rjljd6i(long j10, Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        long j11 = this.ivfTYNl;
        long j12 = j10 + j11;
        long j13 = this.zDWsfFRp;
        return j12 > j13 ? ivfTYNl(j13 - j11, gyx10a, gyx10a2, gyx10a3) : gyx10a2;
    }

    public IGmZk(int i10, HUwff hUwff, VX4rr vX4rr, long j10) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = hUwff;
        this.eLbhX59K = vX4rr;
        if (i10 < 1) {
            throw new IllegalArgumentException("Iterations count can't be less than 1");
        }
        this.zDWsfFRp = ((long) (hUwff.dUI84() + hUwff.eLbhX59K())) * 1000000;
        this.ivfTYNl = j10 * 1000000;
    }
}
