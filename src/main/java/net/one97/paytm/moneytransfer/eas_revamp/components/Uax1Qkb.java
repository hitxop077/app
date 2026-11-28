package net.one97.paytm.moneytransfer.eas_revamp.components;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class Uax1Qkb {
    public static final void eLbhX59K(androidx.compose.ui.JQAVH jqavh, final p291jf.VVpVRy tag, final boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        Pair pair;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh3;
        Intrinsics.checkNotNullParameter(tag, "tag");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-176136172);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(tag) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
            jqavh3 = jqavh2;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-176136172, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.InstrumentAccountTag (InstrumentAccountTag.kt:26)");
            }
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = null;
            if (z10) {
                pair = TuplesKt.to(null, Integer.valueOf(Kc.AAnYcst.textNeutralStrong));
            } else {
                String strAXYSYCVY = tag.aXYSYCVY();
                if (Intrinsics.areEqual(strAXYSYCVY, "CREDIT")) {
                    pair = TuplesKt.to(Integer.valueOf(Kc.AAnYcst.backgroundPrimaryWeak), Integer.valueOf(Kc.AAnYcst.textNeutralStrong));
                } else {
                    pair = Intrinsics.areEqual(strAXYSYCVY, SDKConstants.CURRENT) ? TuplesKt.to(Integer.valueOf(Kc.AAnYcst.backgroundPositiveWeak), Integer.valueOf(Kc.AAnYcst.textNeutralStrong)) : TuplesKt.to(null, Integer.valueOf(Kc.AAnYcst.textNeutralStrong));
                }
            }
            Integer num = (Integer) pair.component1();
            int iIntValue = ((Number) pair.component2()).intValue();
            String strEszJ2B0a = tag.eszJ2B0a();
            sFMiYaMK94T.rJCQt16(-1231408633);
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh4, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(64)));
            if (num != null) {
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-1231406919);
                if (num != null) {
                    int iIntValue2 = num.intValue();
                    androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR2 = androidx.compose.ui.graphics.BcXKTU.Companion;
                    Float fValueOf = Float.valueOf(0.0f);
                    int i14 = Kc.AAnYcst.iconNeutralInverse;
                    jqavhAXYSYCVY = androidx.compose.foundation.N1vNRFSd.aXYSYCVY(mY3jR, androidx.compose.ui.graphics.BcXKTU.MY3jR.zDWsfFRp(mY3jR2, new Pair[]{TuplesKt.to(fValueOf, androidx.compose.ui.graphics.ANa7XE.rjljd6i(C7hy1o.uYRSwDm(i14, sFMiYaMK94T, 0))), TuplesKt.to(Float.valueOf(0.1f), androidx.compose.ui.graphics.ANa7XE.rjljd6i(C7hy1o.uYRSwDm(iIntValue2, sFMiYaMK94T, 0))), TuplesKt.to(Float.valueOf(0.9f), androidx.compose.ui.graphics.ANa7XE.rjljd6i(C7hy1o.uYRSwDm(iIntValue2, sFMiYaMK94T, 0))), TuplesKt.to(Float.valueOf(1.0f), androidx.compose.ui.graphics.ANa7XE.rjljd6i(C7hy1o.uYRSwDm(i14, sFMiYaMK94T, 0)))}, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null);
                }
                sFMiYaMK94T.uYRSwDm();
                if (jqavhAXYSYCVY == null) {
                    jqavhAXYSYCVY = mY3jR;
                }
                jqavhEszJ2B0a = jqavhEszJ2B0a.ivfTYNl(jqavhAXYSYCVY);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.draw.MY3jR.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavhEszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(6), 0.0f, 2, null), z10 ? 0.3f : 1.0f);
            sFMiYaMK94T.rJCQt16(-1231383455);
            boolean z11 = (i12 & 112) == 32;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Pjwub
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Uax1Qkb.zDWsfFRp(tag, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavh5 = jqavh4;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strEszJ2B0a, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a2, false, (Function1) objSgXstV, 1, null), C7hy1o.uYRSwDm(iIntValue, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K(), sFMiYa2, 0, 3120, 55288);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh5;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.PUGL0nwi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Uax1Qkb.ivfTYNl(jqavh3, tag, z10, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(androidx.compose.ui.JQAVH jqavh, p291jf.VVpVRy vVpVRy, boolean z10, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        eLbhX59K(jqavh, vVpVRy, z10, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(p291jf.VVpVRy vVpVRy, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "instrument-account-tag");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, vVpVRy.eszJ2B0a());
        return Unit.INSTANCE;
    }
}
