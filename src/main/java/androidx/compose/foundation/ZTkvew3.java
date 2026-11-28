package androidx.compose.foundation;

import android.os.Build;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ZTkvew3 {
    public static final androidx.compose.ui.semantics.Jg4Z0Io9 eszJ2B0a = new androidx.compose.ui.semantics.Jg4Z0Io9("MagnifierPositionInRoot", null, 2, null);

    public static final androidx.compose.ui.semantics.Jg4Z0Io9 aXYSYCVY() {
        return eszJ2B0a;
    }

    public static final boolean eLbhX59K(int i10) {
        return i10 >= 28;
    }

    public static final boolean eszJ2B0a(float f10, float f11) {
        return (Float.isNaN(f10) && Float.isNaN(f11)) || f10 == f11;
    }

    public static final androidx.compose.ui.JQAVH ivfTYNl(androidx.compose.ui.JQAVH jqavh, Function1 function1, Function1 function2, Function1 function3, float f10, boolean z10, long j10, float f11, float f12, boolean z11, IJQvNt iJQvNt) {
        if (zDWsfFRp(0, 1, null)) {
            return jqavh.ivfTYNl(new MagnifierElement(function1, function2, function3, f10, z10, j10, f11, f12, z11, iJQvNt == null ? IJQvNt.eszJ2B0a.eszJ2B0a() : iJQvNt, null));
        }
        return jqavh;
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH osx7Pl0E(androidx.compose.ui.JQAVH jqavh, Function1 function1, Function1 function2, Function1 function3, float f10, boolean z10, long j10, float f11, float f12, boolean z11, IJQvNt iJQvNt, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function2 = null;
        }
        if ((i10 & 4) != 0) {
            function3 = null;
        }
        if ((i10 & 8) != 0) {
            f10 = Float.NaN;
        }
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        if ((i10 & 32) != 0) {
            j10 = fxz8mb.Lx1jI.aXYSYCVY.eszJ2B0a();
        }
        if ((i10 & 64) != 0) {
            f11 = fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K();
        }
        if ((i10 & 128) != 0) {
            f12 = fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K();
        }
        if ((i10 & 256) != 0) {
            z11 = true;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            iJQvNt = null;
        }
        return ivfTYNl(jqavh, function1, function2, function3, f10, z10, j10, f11, f12, z11, iJQvNt);
    }

    public static /* synthetic */ boolean zDWsfFRp(int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = Build.VERSION.SDK_INT;
        }
        return eLbhX59K(i10);
    }
}
