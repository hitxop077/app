package net.one97.paytm.moneytransfer.eas_revamp.components;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class GMtmhHQ {
    public static final void eLbhX59K(androidx.compose.ui.JQAVH jqavh, final String text, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        final androidx.compose.ui.JQAVH jqavh2;
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Intrinsics.checkNotNullParameter(text, "text");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1523652094);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = i10 | (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2);
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(text) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            androidx.compose.ui.JQAVH jqavh3 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1523652094, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AmountInWords (AmountInWords.kt:22)");
            }
            androidx.compose.ui.text.ZTkvew3 zTkvew3RtsRj = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj();
            long jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
            sFMiYaMK94T.rJCQt16(-1559354645);
            boolean z10 = (i12 & 112) == 32;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AliKj1I
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GMtmhHQ.zDWsfFRp(text, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavh4 = jqavh3;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(text, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh3, false, (Function1) objSgXstV, 1, null), jUYRSwDm, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a), 0L, 0, false, 2, 0, null, zTkvew3RtsRj, sFMiYa2, (i12 >> 3) & 14, 3072, 56824);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh4;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ItX6BnZf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GMtmhHQ.ivfTYNl(jqavh2, text, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(androidx.compose.ui.JQAVH jqavh, String str, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        eLbhX59K(jqavh, str, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }
}
