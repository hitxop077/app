package net.one97.paytm.moneytransfer.eas_revamp.components;

import java.util.Arrays;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class B7egvu {
    public static final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(16);

    public static final Unit dUI84(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "bio-auth-inline-active-promo-banner");
        return Unit.INSTANCE;
    }

    public static final void ivfTYNl(androidx.compose.ui.JQAVH jqavh, String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        final androidx.compose.ui.JQAVH jqavh2;
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final String displayText = str;
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(435877268);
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
            i12 |= sFMiYaMK94T.mTWLV(displayText) ? 32 : 16;
        }
        int i14 = i12;
        if ((i14 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            androidx.compose.ui.JQAVH jqavh3 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(435877268, i14, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.BioAuthActiveInlinePromoBanner (BioAuthActiveInlinePromoBanner.kt:41)");
            }
            float f10 = eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, f10, f10, 3, null));
            sFMiYaMK94T.rJCQt16(1589547213);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AL02fFI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return B7egvu.osx7Pl0E((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.ui.draw.Lx1jI.aXYSYCVY(jqavhEszJ2B0a, (Function1) objSgXstV);
            float f11 = 12;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhAXYSYCVY, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 8, null);
            sFMiYaMK94T.rJCQt16(1589561021);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VX4rr
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return B7egvu.dUI84((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm, false, (Function1) objSgXstV2, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.moneytransfer.NUIvmoc.ic_fingerprint, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(20)), null, null, 0.0f, null, sFMiYaMK94T, 432, 120);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
            androidx.compose.ui.text.ZTkvew3 zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
            long jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0);
            int iEszJ2B0a2 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
            int iAXYSYCVY = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
            androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(bcXKTU.eszJ2B0a(mY3jR3, 1.0f, false), 0.0f, fxz8mb.GU39Hcg.qLLw0g(10), 1, null);
            sFMiYaMK94T.rJCQt16(935075258);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZnYtB8l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return B7egvu.oZ7qYn((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            int i15 = (i14 >> 3) & 14;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavh4 = jqavh3;
            displayText = str;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(displayText, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, false, (Function1) objSgXstV3, 1, null), jUYRSwDm, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a2), 0L, iAXYSYCVY, false, 2, 0, null, zTkvew3ELbhX59K, sFMiYa2, i15, 3120, 54776);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh4;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.DrXCNOo9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return B7egvu.rjljd6i(jqavh2, displayText, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit oZ7qYn(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "bio-auth-inline-active-promo-text");
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(androidx.compose.ui.graphics.drawscope.XbU7b drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        Pair pairZPJpxWz = zPJpxWz(fu36n3.VVpVRy.rjljd6i(drawBehind.eszJ2B0a()), fu36n3.VVpVRy.dUI84(drawBehind.eszJ2B0a()));
        androidx.compose.ui.graphics.BcXKTU bcXKTU = (androidx.compose.ui.graphics.BcXKTU) pairZPJpxWz.component1();
        androidx.compose.ui.graphics.BcXKTU bcXKTU2 = (androidx.compose.ui.graphics.BcXKTU) pairZPJpxWz.component2();
        androidx.compose.ui.graphics.drawscope.XbU7b.iQPti(drawBehind, bcXKTU, 0L, 0L, 0.0f, null, null, 0, 126, null);
        androidx.compose.ui.graphics.drawscope.XbU7b.iQPti(drawBehind, bcXKTU2, 0L, 0L, 0.5f, null, null, 0, 118, null);
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.graphics.BcXKTU qLLw0g(float f10, float f11, float f12, float f13, float f14, float f15, Pair[] pairArr) {
        float fCoerceAtLeast = RangesKt.coerceAtLeast(f11, 1.0f);
        return androidx.compose.ui.graphics.BcXKTU.Companion.osx7Pl0E((Pair[]) Arrays.copyOf(pairArr, pairArr.length), fu36n3.GU39Hcg.eszJ2B0a(f12 * f10, f13 * fCoerceAtLeast), fu36n3.GU39Hcg.eszJ2B0a(f14 * f10, f15 * fCoerceAtLeast), androidx.compose.ui.graphics.RVhqXS.eszJ2B0a.eszJ2B0a());
    }

    public static final Unit rjljd6i(androidx.compose.ui.JQAVH jqavh, String str, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        ivfTYNl(jqavh, str, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Pair zPJpxWz(float f10, float f11) {
        Float fValueOf = Float.valueOf(0.0f);
        Pair pair = TuplesKt.to(fValueOf, androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292865535L)));
        Float fValueOf2 = Float.valueOf(1.0f);
        androidx.compose.ui.graphics.BcXKTU bcXKTUQLLw0g = qLLw0g(f10, f11, 0.4999999f, 0.5880282f, 0.4999999f, 1.5422535f, new Pair[]{pair, TuplesKt.to(fValueOf2, androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4280464372L)))});
        androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
        return TuplesKt.to(bcXKTUQLLw0g, qLLw0g(f10, f11, 0.1122159f, 0.3767606f, 0.9701705f, 1.3239437f, new Pair[]{TuplesKt.to(fValueOf, androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(mY3jR.dUI84(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null))), TuplesKt.to(Float.valueOf(0.4601f), androidx.compose.ui.graphics.ANa7XE.rjljd6i(mY3jR.dUI84())), TuplesKt.to(fValueOf2, androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(mY3jR.dUI84(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null)))}));
    }
}
