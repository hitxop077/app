package com.paytm.android.receivemoney.viewholders.composables.qrsection;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class HUx1xD {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {
        public final /* synthetic */ Function1 gmzPK;
        public final /* synthetic */ fxz8mb.LNd998w njNibPNp;
        public final /* synthetic */ D4.XbU7b vo5p9AUA;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N zYD7SXW6;

        public MY3jR(fxz8mb.LNd998w lNd998w, D4.XbU7b xbU7b, Function1 function1, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            this.njNibPNp = lNd998w;
            this.vo5p9AUA = xbU7b;
            this.gmzPK = function1;
            this.zYD7SXW6 = fjjWA4N;
        }

        public static final Unit eLbhX59K(fxz8mb.LNd998w lNd998w, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.layout.Jg4Z0Io9 it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            HUx1xD.dUI84(fjjWA4N, lNd998w.u4hrVG5i(androidx.compose.ui.layout.XR9Xco.eLbhX59K(it2).oZ7qYn()));
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-784287762, i10, -1, "com.paytm.android.receivemoney.viewholders.composables.qrsection.PaytmQRHolder.<anonymous> (QRHolders.kt:38)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            sFMiYa.rJCQt16(289187611);
            boolean zMTWLV = sFMiYa.mTWLV(this.njNibPNp);
            final fxz8mb.LNd998w lNd998w = this.njNibPNp;
            final androidx.compose.runtime.FjjWA4N fjjWA4N = this.zYD7SXW6;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.FtzTzIH2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HUx1xD.MY3jR.eLbhX59K(lNd998w, fjjWA4N, (androidx.compose.ui.layout.Jg4Z0Io9) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            IDClkQ0.z3luKc(this.vo5p9AUA, androidx.compose.ui.layout.AL02fFI.eszJ2B0a(mY3jR, (Function1) objSgXstV), this.gmzPK, sFMiYa, 0, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            aXYSYCVY((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void dUI84(androidx.compose.runtime.FjjWA4N fjjWA4N, float f10) {
        fjjWA4N.setValue(fxz8mb.GU39Hcg.oZ7qYn(f10));
    }

    public static final void eLbhX59K(final D4.XbU7b data, androidx.compose.ui.JQAVH jqavh, final com.paytm.android.receivemoney.flippable.AAnYcst flipController, final Function1 onQRDetailEvent, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        final androidx.compose.ui.JQAVH jqavh2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(flipController, "flipController");
        Intrinsics.checkNotNullParameter(onQRDetailEvent, "onQRDetailEvent");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(842187816);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(data) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(jqavh) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(flipController) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onQRDetailEvent) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh2 = jqavh;
        } else {
            androidx.compose.ui.JQAVH jqavh3 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(842187816, i12, -1, "com.paytm.android.receivemoney.viewholders.composables.qrsection.GoldenQRHolder (QRHolders.kt:56)");
            }
            IDClkQ0.rtsRj(data, S9Hj6Bxi.eszJ2B0a(jqavh3, "goldenQRHolder"), onQRDetailEvent, flipController, sFMiYaMK94T, ((i12 << 3) & 7168) | (i12 & 14) | ((i12 >> 3) & 896), 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh3;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.IGmZk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HUx1xD.zDWsfFRp(data, jqavh2, flipController, onQRDetailEvent, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void ivfTYNl(final D4.XbU7b data, androidx.compose.ui.JQAVH jqavh, final com.paytm.android.receivemoney.flippable.AAnYcst flipController, final Function1 onQRDetailEvent, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(flipController, "flipController");
        Intrinsics.checkNotNullParameter(onQRDetailEvent, "onQRDetailEvent");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1430962348);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(data) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(jqavh) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(flipController) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onQRDetailEvent) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1430962348, i12, -1, "com.paytm.android.receivemoney.viewholders.composables.qrsection.PaytmQRHolder (QRHolders.kt:24)");
            }
            sFMiYaMK94T.rJCQt16(813299877);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0)), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            int i14 = i12;
            IDClkQ0.nyeBEo(data, S9Hj6Bxi.eszJ2B0a(jqavh, "paytmQRHolder"), onQRDetailEvent, flipController, osx7Pl0E(fjjWA4N), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-784287762, true, new MY3jR((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl()), data, onQRDetailEvent, fjjWA4N), sFMiYaMK94T, 54), sFMiYaMK94T, (i14 & 14) | 196608 | ((i14 >> 3) & 896) | ((i14 << 3) & 7168), 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        final androidx.compose.ui.JQAVH jqavh2 = jqavh;
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.PI2oT3rO
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HUx1xD.oZ7qYn(data, jqavh2, flipController, onQRDetailEvent, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit oZ7qYn(D4.XbU7b xbU7b, androidx.compose.ui.JQAVH jqavh, com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst, Function1 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        ivfTYNl(xbU7b, jqavh, aAnYcst, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final float osx7Pl0E(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((fxz8mb.GU39Hcg) fjjWA4N.getValue()).rJCQt16();
    }

    public static final Unit zDWsfFRp(D4.XbU7b xbU7b, androidx.compose.ui.JQAVH jqavh, com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst, Function1 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        eLbhX59K(xbU7b, jqavh, aAnYcst, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
