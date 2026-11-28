package androidx.compose.material3;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Db8eU7XV {
    public static final TPlO3 eLbhX59K;
    public static final TPlO3 zDWsfFRp;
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
        public final DrXCNOo9 invoke() {
            return new DrXCNOo9(0L, null, 3, null);
        }
    }

    static {
        fxz8mb.GU39Hcg.MY3jR mY3jR = fxz8mb.GU39Hcg.vo5p9AUA;
        float fELbhX59K = mY3jR.eLbhX59K();
        androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR2 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
        eLbhX59K = new TPlO3(true, fELbhX59K, mY3jR2.osx7Pl0E(), (DefaultConstructorMarker) null);
        zDWsfFRp = new TPlO3(false, mY3jR.eLbhX59K(), mY3jR2.osx7Pl0E(), (DefaultConstructorMarker) null);
    }

    public static final androidx.compose.foundation.Kuh1mAB7 aXYSYCVY(boolean z10, float f10, long j10) {
        if (fxz8mb.GU39Hcg.uTIfLNK0(f10, fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K()) && androidx.compose.ui.graphics.ANa7XE.yxejkub(j10, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E())) {
            return z10 ? eLbhX59K : zDWsfFRp;
        }
        return new TPlO3(z10, f10, j10, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ androidx.compose.foundation.Kuh1mAB7 eLbhX59K(boolean z10, float f10, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            f10 = fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K();
        }
        if ((i10 & 4) != 0) {
            j10 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E();
        }
        return aXYSYCVY(z10, f10, j10);
    }

    public static final androidx.compose.runtime.HUx1xD eszJ2B0a() {
        return aXYSYCVY;
    }

    public static final androidx.compose.foundation.QLaNltKD zDWsfFRp(boolean z10, float f10, long j10, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.foundation.QLaNltKD qLaNltKDAXYSYCVY;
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
            androidx.compose.runtime.Gyx10a.rrOpSI(-1315814667, i10, -1, "androidx.compose.material3.rippleOrFallbackImplementation (Ripple.kt:230)");
        }
        sFMiYa.rJCQt16(-1280632857);
        if (((Boolean) sFMiYa.gA0EO(eszJ2B0a)).booleanValue()) {
            sFMiYa2 = sFMiYa;
            qLaNltKDAXYSYCVY = androidx.compose.material.ripple.SFMiYa.osx7Pl0E(z11, f11, j11, sFMiYa2, i10 & 1022, 0);
        } else {
            sFMiYa2 = sFMiYa;
            qLaNltKDAXYSYCVY = aXYSYCVY(z11, f11, j11);
        }
        sFMiYa2.uYRSwDm();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return qLaNltKDAXYSYCVY;
    }
}
