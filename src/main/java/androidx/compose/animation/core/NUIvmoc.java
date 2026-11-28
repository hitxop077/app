package androidx.compose.animation.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class NUIvmoc {
    public static final SFMiYa aXYSYCVY(float f10, float f11) {
        return new SFMiYa(f10, f11);
    }

    public static final Gyx10a dUI84(Gyx10a gyx10a) {
        Gyx10a gyx10aELbhX59K = gyx10a.eLbhX59K();
        Intrinsics.checkNotNull(gyx10aELbhX59K, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
        return gyx10aELbhX59K;
    }

    public static final U080F eLbhX59K(float f10, float f11, float f12) {
        return new U080F(f10, f11, f12);
    }

    public static final VVpVRy eszJ2B0a(float f10) {
        return new VVpVRy(f10);
    }

    public static final Gyx10a ivfTYNl(Gyx10a gyx10a) {
        Gyx10a gyx10aDUI84 = dUI84(gyx10a);
        int iAXYSYCVY = gyx10aDUI84.aXYSYCVY();
        for (int i10 = 0; i10 < iAXYSYCVY; i10++) {
            gyx10aDUI84.ivfTYNl(i10, gyx10a.eszJ2B0a(i10));
        }
        return gyx10aDUI84;
    }

    public static final void osx7Pl0E(Gyx10a gyx10a, Gyx10a gyx10a2) {
        int iAXYSYCVY = gyx10a.aXYSYCVY();
        for (int i10 = 0; i10 < iAXYSYCVY; i10++) {
            gyx10a.ivfTYNl(i10, gyx10a2.eszJ2B0a(i10));
        }
    }

    public static final VI3TfJlk zDWsfFRp(float f10, float f11, float f12, float f13) {
        return new VI3TfJlk(f10, f11, f12, f13);
    }
}
