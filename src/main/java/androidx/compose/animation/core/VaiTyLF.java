package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VaiTyLF implements LNd998w {
    public final Wg91SLQ aXYSYCVY;
    public final Gyx10a dUI84;
    public Object eLbhX59K;
    public final Ctz0A eszJ2B0a;
    public Gyx10a ivfTYNl;
    public long oZ7qYn;
    public Gyx10a osx7Pl0E;
    public Gyx10a rjljd6i;
    public Object zDWsfFRp;

    public VaiTyLF(Ctz0A ctz0A, Wg91SLQ wg91SLQ, Object obj, Object obj2, Gyx10a gyx10a) {
        Gyx10a gyx10aIvfTYNl;
        this.eszJ2B0a = ctz0A;
        this.aXYSYCVY = wg91SLQ;
        this.eLbhX59K = obj2;
        this.zDWsfFRp = obj;
        this.ivfTYNl = (Gyx10a) zDWsfFRp().eszJ2B0a().invoke(obj);
        this.osx7Pl0E = (Gyx10a) zDWsfFRp().eszJ2B0a().invoke(obj2);
        this.dUI84 = (gyx10a == null || (gyx10aIvfTYNl = NUIvmoc.ivfTYNl(gyx10a)) == null) ? NUIvmoc.dUI84((Gyx10a) zDWsfFRp().eszJ2B0a().invoke(obj)) : gyx10aIvfTYNl;
        this.oZ7qYn = -1L;
    }

    @Override // androidx.compose.animation.core.LNd998w
    public Gyx10a dUI84(long j10) {
        return !aXYSYCVY(j10) ? this.eszJ2B0a.ivfTYNl(j10, this.ivfTYNl, this.osx7Pl0E, this.dUI84) : oZ7qYn();
    }

    @Override // androidx.compose.animation.core.LNd998w
    public long eLbhX59K() {
        if (this.oZ7qYn < 0) {
            this.oZ7qYn = this.eszJ2B0a.aXYSYCVY(this.ivfTYNl, this.osx7Pl0E, this.dUI84);
        }
        return this.oZ7qYn;
    }

    @Override // androidx.compose.animation.core.LNd998w
    public boolean eszJ2B0a() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    @Override // androidx.compose.animation.core.LNd998w
    public Object ivfTYNl(long j10) {
        if (aXYSYCVY(j10)) {
            return osx7Pl0E();
        }
        Gyx10a gyx10aOsx7Pl0E = this.eszJ2B0a.osx7Pl0E(j10, this.ivfTYNl, this.osx7Pl0E, this.dUI84);
        int iAXYSYCVY = gyx10aOsx7Pl0E.aXYSYCVY();
        for (int i10 = 0; i10 < iAXYSYCVY; i10++) {
            if (Float.isNaN(gyx10aOsx7Pl0E.eszJ2B0a(i10))) {
                AL02fFI.aXYSYCVY("AnimationVector cannot contain a NaN. " + gyx10aOsx7Pl0E + ". Animation: " + this + ", playTimeNanos: " + j10);
            }
        }
        return zDWsfFRp().aXYSYCVY().invoke(gyx10aOsx7Pl0E);
    }

    public final Gyx10a oZ7qYn() {
        Gyx10a gyx10a = this.rjljd6i;
        if (gyx10a != null) {
            return gyx10a;
        }
        Gyx10a gyx10aZDWsfFRp = this.eszJ2B0a.zDWsfFRp(this.ivfTYNl, this.osx7Pl0E, this.dUI84);
        this.rjljd6i = gyx10aZDWsfFRp;
        return gyx10aZDWsfFRp;
    }

    @Override // androidx.compose.animation.core.LNd998w
    public Object osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final Object rjljd6i() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "TargetBasedAnimation: " + rjljd6i() + " -> " + osx7Pl0E() + ",initial velocity: " + this.dUI84 + ", duration: " + XbU7b.aXYSYCVY(this) + " ms,animationSpec: " + this.eszJ2B0a;
    }

    @Override // androidx.compose.animation.core.LNd998w
    public Wg91SLQ zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public /* synthetic */ VaiTyLF(HicDZW hicDZW, Wg91SLQ wg91SLQ, Object obj, Object obj2, Gyx10a gyx10a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(hicDZW, wg91SLQ, obj, obj2, (i10 & 16) != 0 ? null : gyx10a);
    }

    public VaiTyLF(HicDZW hicDZW, Wg91SLQ wg91SLQ, Object obj, Object obj2, Gyx10a gyx10a) {
        this(hicDZW.eszJ2B0a(wg91SLQ), wg91SLQ, obj, obj2, gyx10a);
    }
}
