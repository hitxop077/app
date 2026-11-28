package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RNKsLmd implements Qq2TyU2J {
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final float eszJ2B0a;
    public final TPlO3 zDWsfFRp;

    public RNKsLmd(float f10, float f11, float f12) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
        TPlO3 tPlO3 = new TPlO3(1.0f);
        tPlO3.zDWsfFRp(f10);
        tPlO3.osx7Pl0E(f11);
        this.zDWsfFRp = tPlO3;
    }

    @Override // androidx.compose.animation.core.Qq2TyU2J
    public float aXYSYCVY(long j10, float f10, float f11, float f12) {
        this.zDWsfFRp.ivfTYNl(f11);
        return FsJiNjAN.eLbhX59K(this.zDWsfFRp.dUI84(f10, f12, j10 / 1000000));
    }

    @Override // androidx.compose.animation.core.Qq2TyU2J
    public long eLbhX59K(float f10, float f11, float f12) {
        float fAXYSYCVY = this.zDWsfFRp.aXYSYCVY();
        float fEszJ2B0a = this.zDWsfFRp.eszJ2B0a();
        float f13 = f10 - f11;
        float f14 = this.eLbhX59K;
        return Db8eU7XV.aXYSYCVY(fAXYSYCVY, fEszJ2B0a, f12 / f14, f13 / f14, 1.0f) * 1000000;
    }

    @Override // androidx.compose.animation.core.Qq2TyU2J
    public float ivfTYNl(long j10, float f10, float f11, float f12) {
        this.zDWsfFRp.ivfTYNl(f11);
        return FsJiNjAN.aXYSYCVY(this.zDWsfFRp.dUI84(f10, f12, j10 / 1000000));
    }

    @Override // androidx.compose.animation.core.Qq2TyU2J
    public float zDWsfFRp(float f10, float f11, float f12) {
        return 0.0f;
    }

    public /* synthetic */ RNKsLmd(float f10, float f11, float f12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 1.0f : f10, (i10 & 2) != 0 ? 1500.0f : f11, (i10 & 4) != 0 ? 0.01f : f12);
    }
}
