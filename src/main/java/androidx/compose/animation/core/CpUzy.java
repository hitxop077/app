package androidx.compose.animation.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CpUzy implements MCUSO {
    public Gyx10a aXYSYCVY;
    public Gyx10a eLbhX59K;
    public final AfGFIA eszJ2B0a;
    public final float ivfTYNl;
    public Gyx10a zDWsfFRp;

    public CpUzy(AfGFIA afGFIA) {
        this.eszJ2B0a = afGFIA;
        this.ivfTYNl = afGFIA.eszJ2B0a();
    }

    @Override // androidx.compose.animation.core.MCUSO
    public Gyx10a aXYSYCVY(long j10, Gyx10a gyx10a, Gyx10a gyx10a2) {
        if (this.eLbhX59K == null) {
            this.eLbhX59K = NUIvmoc.dUI84(gyx10a);
        }
        Gyx10a gyx10a3 = this.eLbhX59K;
        if (gyx10a3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
            gyx10a3 = null;
        }
        int iAXYSYCVY = gyx10a3.aXYSYCVY();
        for (int i10 = 0; i10 < iAXYSYCVY; i10++) {
            Gyx10a gyx10a4 = this.eLbhX59K;
            if (gyx10a4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
                gyx10a4 = null;
            }
            gyx10a4.ivfTYNl(i10, this.eszJ2B0a.aXYSYCVY(j10, gyx10a.eszJ2B0a(i10), gyx10a2.eszJ2B0a(i10)));
        }
        Gyx10a gyx10a5 = this.eLbhX59K;
        if (gyx10a5 != null) {
            return gyx10a5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
        return null;
    }

    @Override // androidx.compose.animation.core.MCUSO
    public long eLbhX59K(Gyx10a gyx10a, Gyx10a gyx10a2) {
        if (this.eLbhX59K == null) {
            this.eLbhX59K = NUIvmoc.dUI84(gyx10a);
        }
        Gyx10a gyx10a3 = this.eLbhX59K;
        if (gyx10a3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
            gyx10a3 = null;
        }
        int iAXYSYCVY = gyx10a3.aXYSYCVY();
        long jMax = 0;
        for (int i10 = 0; i10 < iAXYSYCVY; i10++) {
            jMax = Math.max(jMax, this.eszJ2B0a.eLbhX59K(gyx10a.eszJ2B0a(i10), gyx10a2.eszJ2B0a(i10)));
        }
        return jMax;
    }

    @Override // androidx.compose.animation.core.MCUSO
    public float eszJ2B0a() {
        return this.ivfTYNl;
    }

    @Override // androidx.compose.animation.core.MCUSO
    public Gyx10a ivfTYNl(long j10, Gyx10a gyx10a, Gyx10a gyx10a2) {
        if (this.aXYSYCVY == null) {
            this.aXYSYCVY = NUIvmoc.dUI84(gyx10a);
        }
        Gyx10a gyx10a3 = this.aXYSYCVY;
        if (gyx10a3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("valueVector");
            gyx10a3 = null;
        }
        int iAXYSYCVY = gyx10a3.aXYSYCVY();
        for (int i10 = 0; i10 < iAXYSYCVY; i10++) {
            Gyx10a gyx10a4 = this.aXYSYCVY;
            if (gyx10a4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("valueVector");
                gyx10a4 = null;
            }
            gyx10a4.ivfTYNl(i10, this.eszJ2B0a.ivfTYNl(j10, gyx10a.eszJ2B0a(i10), gyx10a2.eszJ2B0a(i10)));
        }
        Gyx10a gyx10a5 = this.aXYSYCVY;
        if (gyx10a5 != null) {
            return gyx10a5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("valueVector");
        return null;
    }

    @Override // androidx.compose.animation.core.MCUSO
    public Gyx10a zDWsfFRp(Gyx10a gyx10a, Gyx10a gyx10a2) {
        if (this.zDWsfFRp == null) {
            this.zDWsfFRp = NUIvmoc.dUI84(gyx10a);
        }
        Gyx10a gyx10a3 = this.zDWsfFRp;
        if (gyx10a3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("targetVector");
            gyx10a3 = null;
        }
        int iAXYSYCVY = gyx10a3.aXYSYCVY();
        for (int i10 = 0; i10 < iAXYSYCVY; i10++) {
            Gyx10a gyx10a4 = this.zDWsfFRp;
            if (gyx10a4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("targetVector");
                gyx10a4 = null;
            }
            gyx10a4.ivfTYNl(i10, this.eszJ2B0a.zDWsfFRp(gyx10a.eszJ2B0a(i10), gyx10a2.eszJ2B0a(i10)));
        }
        Gyx10a gyx10a5 = this.zDWsfFRp;
        if (gyx10a5 != null) {
            return gyx10a5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("targetVector");
        return null;
    }
}
