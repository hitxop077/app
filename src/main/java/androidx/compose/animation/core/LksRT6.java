package androidx.compose.animation.core;

import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LksRT6 implements LNd998w {
    public final Wg91SLQ aXYSYCVY;
    public final Object dUI84;
    public final Object eLbhX59K;
    public final MCUSO eszJ2B0a;
    public final Gyx10a ivfTYNl;
    public final long oZ7qYn;
    public final Gyx10a osx7Pl0E;
    public final boolean rjljd6i;
    public final Gyx10a zDWsfFRp;

    public LksRT6(MCUSO mcuso, Wg91SLQ wg91SLQ, Object obj, Gyx10a gyx10a) {
        this.eszJ2B0a = mcuso;
        this.aXYSYCVY = wg91SLQ;
        this.eLbhX59K = obj;
        Gyx10a gyx10a2 = (Gyx10a) zDWsfFRp().eszJ2B0a().invoke(obj);
        this.zDWsfFRp = gyx10a2;
        this.ivfTYNl = NUIvmoc.ivfTYNl(gyx10a);
        this.dUI84 = zDWsfFRp().aXYSYCVY().invoke(mcuso.zDWsfFRp(gyx10a2, gyx10a));
        this.oZ7qYn = mcuso.eLbhX59K(gyx10a2, gyx10a);
        Gyx10a gyx10aIvfTYNl = NUIvmoc.ivfTYNl(mcuso.aXYSYCVY(eLbhX59K(), gyx10a2, gyx10a));
        this.osx7Pl0E = gyx10aIvfTYNl;
        int iAXYSYCVY = gyx10aIvfTYNl.aXYSYCVY();
        for (int i10 = 0; i10 < iAXYSYCVY; i10++) {
            Gyx10a gyx10a3 = this.osx7Pl0E;
            gyx10a3.ivfTYNl(i10, RangesKt.coerceIn(gyx10a3.eszJ2B0a(i10), -this.eszJ2B0a.eszJ2B0a(), this.eszJ2B0a.eszJ2B0a()));
        }
    }

    @Override // androidx.compose.animation.core.LNd998w
    public Gyx10a dUI84(long j10) {
        return !aXYSYCVY(j10) ? this.eszJ2B0a.aXYSYCVY(j10, this.zDWsfFRp, this.ivfTYNl) : this.osx7Pl0E;
    }

    @Override // androidx.compose.animation.core.LNd998w
    public long eLbhX59K() {
        return this.oZ7qYn;
    }

    @Override // androidx.compose.animation.core.LNd998w
    public boolean eszJ2B0a() {
        return this.rjljd6i;
    }

    @Override // androidx.compose.animation.core.LNd998w
    public Object ivfTYNl(long j10) {
        return !aXYSYCVY(j10) ? zDWsfFRp().aXYSYCVY().invoke(this.eszJ2B0a.ivfTYNl(j10, this.zDWsfFRp, this.ivfTYNl)) : osx7Pl0E();
    }

    @Override // androidx.compose.animation.core.LNd998w
    public Object osx7Pl0E() {
        return this.dUI84;
    }

    @Override // androidx.compose.animation.core.LNd998w
    public Wg91SLQ zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public LksRT6(RkdvoZ rkdvoZ, Wg91SLQ wg91SLQ, Object obj, Gyx10a gyx10a) {
        this(rkdvoZ.eszJ2B0a(wg91SLQ), wg91SLQ, obj, gyx10a);
    }
}
