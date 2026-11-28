package androidx.compose.animation.core;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HUx1xD implements LzHtV {
    public final float aXYSYCVY;
    public final /* synthetic */ ANa7XE eLbhX59K;
    public final float eszJ2B0a;

    public HUx1xD(float f10, float f11, O5Z56VT6 o5z56vt6) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = new ANa7XE(o5z56vt6);
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public long aXYSYCVY(Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        return this.eLbhX59K.aXYSYCVY(gyx10a, gyx10a2, gyx10a3);
    }

    @Override // androidx.compose.animation.core.LzHtV, androidx.compose.animation.core.Ctz0A
    public boolean eszJ2B0a() {
        return this.eLbhX59K.eszJ2B0a();
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public Gyx10a ivfTYNl(long j10, Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        return this.eLbhX59K.ivfTYNl(j10, gyx10a, gyx10a2, gyx10a3);
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public Gyx10a osx7Pl0E(long j10, Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        return this.eLbhX59K.osx7Pl0E(j10, gyx10a, gyx10a2, gyx10a3);
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public Gyx10a zDWsfFRp(Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        return this.eLbhX59K.zDWsfFRp(gyx10a, gyx10a2, gyx10a3);
    }

    public HUx1xD(float f10, float f11, Gyx10a gyx10a) {
        this(f10, f11, OhhnIqrf.eLbhX59K(gyx10a, f10, f11));
    }
}
