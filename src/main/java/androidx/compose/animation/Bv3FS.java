package androidx.compose.animation;

import androidx.compose.animation.core.GJpNs6;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Bv3FS {
    public static final long eszJ2B0a = fxz8mb.O5Z56VT6.eszJ2B0a(Integer.MIN_VALUE, Integer.MIN_VALUE);

    public static /* synthetic */ androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, androidx.compose.animation.core.EY5bX eY5bX, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eY5bX = androidx.compose.animation.core.JQAVH.q1ORKN(0.0f, 400.0f, fxz8mb.NUIvmoc.aXYSYCVY(GJpNs6.osx7Pl0E(fxz8mb.NUIvmoc.aXYSYCVY)), 1, null);
        }
        if ((i10 & 2) != 0) {
            function2 = null;
        }
        return eszJ2B0a(jqavh, eY5bX, function2);
    }

    public static final long eLbhX59K() {
        return eszJ2B0a;
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, androidx.compose.animation.core.EY5bX eY5bX, Function2 function2) {
        return androidx.compose.ui.draw.GU39Hcg.aXYSYCVY(jqavh).ivfTYNl(new SizeAnimationModifierElement(eY5bX, androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), function2));
    }

    public static final boolean zDWsfFRp(long j10) {
        return !fxz8mb.NUIvmoc.ivfTYNl(j10, eszJ2B0a);
    }
}
