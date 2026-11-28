package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IvVqPzQ implements Ctz0A {
    public final VX4rr aXYSYCVY;
    public final long eLbhX59K;
    public final HUwff eszJ2B0a;
    public final long zDWsfFRp;

    public /* synthetic */ IvVqPzQ(HUwff hUwff, VX4rr vX4rr, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(hUwff, vX4rr, j10);
    }

    private final long oZ7qYn(long j10) {
        long j11 = this.zDWsfFRp;
        if (j10 + j11 <= 0) {
            return 0L;
        }
        long j12 = j10 + j11;
        long j13 = this.eLbhX59K;
        long j14 = j12 / j13;
        return (this.aXYSYCVY == VX4rr.Restart || j14 % ((long) 2) == 0) ? j12 - (j14 * j13) : ((j14 + 1) * j13) - j12;
    }

    private final Gyx10a rjljd6i(long j10, Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        long j11 = this.zDWsfFRp;
        long j12 = j10 + j11;
        long j13 = this.eLbhX59K;
        return j12 > j13 ? this.eszJ2B0a.ivfTYNl(j13 - j11, gyx10a, gyx10a3, gyx10a2) : gyx10a2;
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public long aXYSYCVY(Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        return LongCompanionObject.MAX_VALUE;
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public boolean eszJ2B0a() {
        return true;
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public Gyx10a ivfTYNl(long j10, Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        return this.eszJ2B0a.ivfTYNl(oZ7qYn(j10), gyx10a, gyx10a2, rjljd6i(j10, gyx10a, gyx10a3, gyx10a2));
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public Gyx10a osx7Pl0E(long j10, Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        return this.eszJ2B0a.osx7Pl0E(oZ7qYn(j10), gyx10a, gyx10a2, rjljd6i(j10, gyx10a, gyx10a3, gyx10a2));
    }

    public IvVqPzQ(HUwff hUwff, VX4rr vX4rr, long j10) {
        this.eszJ2B0a = hUwff;
        this.aXYSYCVY = vX4rr;
        this.eLbhX59K = ((long) (hUwff.dUI84() + hUwff.eLbhX59K())) * 1000000;
        this.zDWsfFRp = j10 * 1000000;
    }
}
