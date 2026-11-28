package androidx.compose.foundation.lazy.layout;

import android.os.Build;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AL02fFI {
    public static final MY3jR eszJ2B0a;

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        eszJ2B0a = Intrinsics.areEqual(lowerCase, "robolectric") ? new MY3jR() : null;
    }

    public static final ZQB7k eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1141871251, i10, -1, "androidx.compose.foundation.lazy.layout.rememberDefaultPrefetchScheduler (PrefetchScheduler.android.kt:32)");
        }
        ZQB7k zQB7k = eszJ2B0a;
        if (zQB7k != null) {
            sFMiYa.rJCQt16(1213893039);
            sFMiYa.uYRSwDm();
        } else {
            sFMiYa.rJCQt16(1213931944);
            View view = (View) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.qLLw0g());
            boolean zMTWLV = sFMiYa.mTWLV(view);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new androidx.compose.foundation.lazy.layout.MY3jR(view);
                sFMiYa.z3luKc(objSgXstV);
            }
            zQB7k = (androidx.compose.foundation.lazy.layout.MY3jR) objSgXstV;
            sFMiYa.uYRSwDm();
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return zQB7k;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements ZQB7k {
        @Override // androidx.compose.foundation.lazy.layout.ZQB7k
        public void eszJ2B0a(ECK8f eCK8f) {
        }
    }
}
