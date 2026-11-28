package androidx.compose.material;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class D4KLUvX {
    public static final androidx.compose.material.ripple.W7Cnq5 dUI84;
    public static final KpPYc30 eLbhX59K;
    public static final androidx.compose.material.ripple.W7Cnq5 ivfTYNl;
    public static final androidx.compose.material.ripple.W7Cnq5 osx7Pl0E;
    public static final KpPYc30 zDWsfFRp;
    public static final androidx.compose.runtime.HUx1xD eszJ2B0a = androidx.compose.runtime.LksRT6.osx7Pl0E(AAnYcst.INSTANCE);
    public static final androidx.compose.runtime.HUx1xD aXYSYCVY = androidx.compose.runtime.LksRT6.zDWsfFRp(null, MY3jR.INSTANCE, 1, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CuakH3s9 invoke() {
            return new CuakH3s9(0L, null, 3, null);
        }
    }

    static {
        fxz8mb.GU39Hcg.MY3jR mY3jR = fxz8mb.GU39Hcg.vo5p9AUA;
        float fELbhX59K = mY3jR.eLbhX59K();
        androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR2 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
        eLbhX59K = new KpPYc30(true, fELbhX59K, mY3jR2.osx7Pl0E(), (DefaultConstructorMarker) null);
        zDWsfFRp = new KpPYc30(false, mY3jR.eLbhX59K(), mY3jR2.osx7Pl0E(), (DefaultConstructorMarker) null);
        ivfTYNl = new androidx.compose.material.ripple.W7Cnq5(0.16f, 0.24f, 0.08f, 0.24f);
        osx7Pl0E = new androidx.compose.material.ripple.W7Cnq5(0.08f, 0.12f, 0.04f, 0.12f);
        dUI84 = new androidx.compose.material.ripple.W7Cnq5(0.08f, 0.12f, 0.04f, 0.1f);
    }

    public static final androidx.compose.foundation.QLaNltKD dUI84(boolean z10, float f10, long j10, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        androidx.compose.foundation.QLaNltKD qLaNltKDIvfTYNl;
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        boolean z11 = z10;
        if ((i11 & 2) != 0) {
            f10 = fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K();
        }
        float f11 = f10;
        if ((i11 & 4) != 0) {
            j10 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E();
        }
        long j11 = j10;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-58830494, i10, -1, "androidx.compose.material.rippleOrFallbackImplementation (Ripple.kt:264)");
        }
        if (((Boolean) sFMiYa.gA0EO(eszJ2B0a)).booleanValue()) {
            sFMiYa.rJCQt16(96412190);
            qLaNltKDIvfTYNl = androidx.compose.material.ripple.SFMiYa.osx7Pl0E(z11, f11, j11, sFMiYa, i10 & 1022, 0);
            sFMiYa.uYRSwDm();
        } else {
            sFMiYa.rJCQt16(96503175);
            sFMiYa.uYRSwDm();
            qLaNltKDIvfTYNl = ivfTYNl(z11, f11, j11);
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return qLaNltKDIvfTYNl;
    }

    public static final androidx.compose.foundation.Kuh1mAB7 ivfTYNl(boolean z10, float f10, long j10) {
        if (fxz8mb.GU39Hcg.uTIfLNK0(f10, fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K()) && androidx.compose.ui.graphics.ANa7XE.yxejkub(j10, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E())) {
            return z10 ? eLbhX59K : zDWsfFRp;
        }
        return new KpPYc30(z10, f10, j10, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ androidx.compose.foundation.Kuh1mAB7 osx7Pl0E(boolean z10, float f10, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            f10 = fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K();
        }
        if ((i10 & 4) != 0) {
            j10 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E();
        }
        return ivfTYNl(z10, f10, j10);
    }

    public static final androidx.compose.runtime.HUx1xD zDWsfFRp() {
        return aXYSYCVY;
    }
}
