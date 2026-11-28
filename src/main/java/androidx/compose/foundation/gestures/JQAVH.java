package androidx.compose.foundation.gestures;

import android.content.Context;
import androidx.compose.runtime.HUx1xD;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JQAVH {
    public static final HUx1xD eszJ2B0a = androidx.compose.runtime.LksRT6.ivfTYNl(MY3jR.INSTANCE);
    public static final HicDZW aXYSYCVY = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements HicDZW {
        public final float eLbhX59K;
        public final float aXYSYCVY = 0.3f;
        public final androidx.compose.animation.core.HicDZW zDWsfFRp = androidx.compose.animation.core.JQAVH.uYRSwDm(125, 0, new androidx.compose.animation.core.H8UuVVi(0.25f, 0.1f, 0.25f, 1.0f), 2, null);

        @Override // androidx.compose.foundation.gestures.HicDZW
        public float aXYSYCVY(float f10, float f11, float f12) {
            float fAbs = Math.abs((f11 + f10) - f10);
            boolean z10 = fAbs <= f12;
            float f13 = (this.aXYSYCVY * f12) - (this.eLbhX59K * fAbs);
            float f14 = f12 - f13;
            if (z10 && f14 < fAbs) {
                f13 = f12 - fAbs;
            }
            return f10 - f13;
        }

        @Override // androidx.compose.foundation.gestures.HicDZW
        public androidx.compose.animation.core.HicDZW eszJ2B0a() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final HicDZW invoke(androidx.compose.runtime.H8UuVVi h8UuVVi) {
            return !((Context) h8UuVVi.aXYSYCVY(AndroidCompositionLocals_androidKt.dUI84())).getPackageManager().hasSystemFeature("android.software.leanback") ? HicDZW.eszJ2B0a.aXYSYCVY() : JQAVH.aXYSYCVY();
        }
    }

    public static final HicDZW aXYSYCVY() {
        return aXYSYCVY;
    }

    public static final HUx1xD eszJ2B0a() {
        return eszJ2B0a;
    }
}
