package com.paytm.android.pd.common.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class O5Z56VT6 {
    public static final O5Z56VT6 eszJ2B0a = new O5Z56VT6();
    public static Function3 aXYSYCVY = androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1180163922, false, MY3jR.njNibPNp);
    public static Function3 eLbhX59K = androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1543568591, false, AAnYcst.njNibPNp);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function3 {
        public static final AAnYcst njNibPNp = new AAnYcst();

        public final void eszJ2B0a(androidx.compose.foundation.layout.Lx1jI Bitmap, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(Bitmap, "$this$Bitmap");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1543568591, i10, -1, "com.paytm.android.pd.common.compose.ComposableSingletons$CollapsingToolbarKt.lambda-2.<anonymous> (CollapsingToolbar.kt:172)");
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.Lx1jI) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public static final MY3jR njNibPNp = new MY3jR();

        public final void eszJ2B0a(androidx.compose.foundation.layout.Lx1jI Bitmap, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(Bitmap, "$this$Bitmap");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1180163922, i10, -1, "com.paytm.android.pd.common.compose.ComposableSingletons$CollapsingToolbarKt.lambda-1.<anonymous> (CollapsingToolbar.kt:171)");
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.Lx1jI) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public final Function3 aXYSYCVY() {
        return eLbhX59K;
    }

    public final Function3 eszJ2B0a() {
        return aXYSYCVY;
    }
}
