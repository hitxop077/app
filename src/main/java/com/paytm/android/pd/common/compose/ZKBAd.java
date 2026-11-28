package com.paytm.android.pd.common.compose;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.OTtpwH;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ZKBAd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ Function2 vo5p9AUA;

        /* JADX INFO: renamed from: com.paytm.android.pd.common.compose.ZKBAd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1082MY3jR implements Function2 {
            public final /* synthetic */ Function2 njNibPNp;

            public C1082MY3jR(Function2 function2) {
                this.njNibPNp = function2;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(306551007, i10, -1, "com.paytm.android.pd.common.compose.PaytmThemeV3.<anonymous>.<anonymous> (PaytmThemeV3.kt:22)");
                }
                this.njNibPNp.invoke(sFMiYa, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public MY3jR(boolean z10, Function2 function2) {
            this.njNibPNp = z10;
            this.vo5p9AUA = function2;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1430981217, i10, -1, "com.paytm.android.pd.common.compose.PaytmThemeV3.<anonymous> (PaytmThemeV3.kt:19)");
            }
            androidx.compose.runtime.LksRT6.eszJ2B0a(com.paytm.android.pd.tobank.ui.IMpOqqn.ivfTYNl().zDWsfFRp(Boolean.valueOf(this.njNibPNp)), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(306551007, true, new C1082MY3jR(this.vo5p9AUA), sFMiYa, 54), sFMiYa, HTDmd.rjljd6i | 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void aXYSYCVY(final boolean z10, final Function2 content, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        Intrinsics.checkNotNullParameter(content, "content");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1976217579);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.rtsRj(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(content) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                z10 = false;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1976217579, i12, -1, "com.paytm.android.pd.common.compose.PaytmThemeV3 (PaytmThemeV3.kt:12)");
            }
            Xc.XbU7b.rjljd6i(z10 ? Uc.MY3jR.PAYTM_DARK_V3 : Uc.MY3jR.PAYTM_LIGHT_V3, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1430981217, true, new MY3jR(z10, content), sFMiYaMK94T, 54), sFMiYaMK94T, 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.common.compose.GMtmhHQ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ZKBAd.eLbhX59K(z10, content, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(boolean z10, Function2 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        aXYSYCVY(z10, function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
