package net.one97.paytm.moneytransfer.eas_revamp.components;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class HUx1xD {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {
        public final /* synthetic */ nozcevf.LNd998w njNibPNp;
        public final /* synthetic */ Function2 vo5p9AUA;

        /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas_revamp.components.HUx1xD$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1655MY3jR implements Function2 {
            public final /* synthetic */ Function2 njNibPNp;

            public C1655MY3jR(Function2 function2) {
                this.njNibPNp = function2;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(913317695, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.ComposeBasePreview.<anonymous>.<anonymous> (ComposeBasePreview.kt:32)");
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

        public MY3jR(nozcevf.LNd998w lNd998w, Function2 function2) {
            this.njNibPNp = lNd998w;
            this.vo5p9AUA = function2;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1805067265, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.ComposeBasePreview.<anonymous> (ComposeBasePreview.kt:24)");
            }
            Xc.W7Cnq5 w7Cnq5 = (Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm());
            sFMiYa.rJCQt16(1459657067);
            boolean zMTWLV = sFMiYa.mTWLV(w7Cnq5);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = XVd5q.aXYSYCVY(w7Cnq5);
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Xc.XbU7b.uYRSwDm().zDWsfFRp((Xc.W7Cnq5) objSgXstV), androidx.compose.ui.platform.CuakH3s9.ivfTYNl().zDWsfFRp(fxz8mb.XbU7b.eszJ2B0a(((fxz8mb.LNd998w) sFMiYa.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).getDensity(), RangesKt.coerceAtMost(((fxz8mb.LNd998w) sFMiYa.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).hdY4U1I(), 1.275f))), AndroidCompositionLocals_androidKt.dUI84().zDWsfFRp(this.njNibPNp)}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(913317695, true, new C1655MY3jR(this.vo5p9AUA), sFMiYa, 54), sFMiYa, androidx.compose.runtime.HTDmd.rjljd6i | 48);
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
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1427212661);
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
                androidx.compose.runtime.Gyx10a.rrOpSI(1427212661, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.ComposeBasePreview (ComposeBasePreview.kt:15)");
            }
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            sFMiYaMK94T.rJCQt16(1064293973);
            boolean z11 = (i12 & 14) == 4;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new nozcevf.LNd998w(context, z10 ? net.one97.paytm.moneytransfer.H8UuVVi.MTSupportedDarkMode : net.one97.paytm.moneytransfer.H8UuVVi.MTSupportedLightMode);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            nozcevf.LNd998w lNd998w = (nozcevf.LNd998w) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Xc.XbU7b.rjljd6i(z10 ? Uc.MY3jR.PAYTM_DARK_V3 : Uc.MY3jR.PAYTM_LIGHT_V3, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1805067265, true, new MY3jR(lNd998w, content), sFMiYaMK94T, 54), sFMiYaMK94T, 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FtzTzIH2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HUx1xD.eLbhX59K(z10, content, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(boolean z10, Function2 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        aXYSYCVY(z10, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
