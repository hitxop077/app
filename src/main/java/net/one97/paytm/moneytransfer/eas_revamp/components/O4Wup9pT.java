package net.one97.paytm.moneytransfer.eas_revamp.components;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class O4Wup9pT {
    public static final Unit dUI84(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.JmXmcSi.eszJ2B0a(semantics, true);
        return Unit.INSTANCE;
    }

    public static final Unit oZ7qYn(androidx.compose.ui.JQAVH jqavh, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        osx7Pl0E(jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void osx7Pl0E(final androidx.compose.ui.JQAVH modifier, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(633305051);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.mTWLV(modifier) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(633305051, i11, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.EasFullScreenShimmer (EasFullScreenShimmer.kt:39)");
            }
            sFMiYaMK94T.rJCQt16(-465342868);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.S9Hj6Bxi
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return O4Wup9pT.dUI84((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(modifier, false, (Function1) objSgXstV, 1, null), 0.0f, 1, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-56465545);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.KeEzd6Yp
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return O4Wup9pT.rjljd6i((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            float f10 = 24;
            androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR4, false, (Function1) objSgXstV2, 1, null), 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), mY3jR2.dUI84(), sFMiYaMK94T, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            float f11 = 60;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(C7hy1o.rJCQt16(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f11)), r11p5ikb.GU39Hcg.oZ7qYn()), null, 1, null), sFMiYaMK94T, 0);
            float f12 = 32;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavhDUI84 = androidx.compose.foundation.layout.Wg91SLQ.dUI84(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f10)), 0.7f);
            float f13 = 12;
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(C7hy1o.rJCQt16(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavhDUI84, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), null, 1, null), sFMiYaMK94T, 0);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
            float f14 = 16;
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(C7hy1o.rJCQt16(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.dUI84(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f14)), 0.5f), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), null, 1, null), sFMiYaMK94T, 0);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(40)), sFMiYaMK94T, 6);
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(C7hy1o.rJCQt16(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(68)), fxz8mb.GU39Hcg.qLLw0g(84)), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f14))), null, 1, null), sFMiYaMK94T, 0);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(18)), sFMiYaMK94T, 6);
            float f15 = 20;
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(C7hy1o.rJCQt16(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.dUI84(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f12)), 0.5f), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f15))), null, 1, null), sFMiYaMK94T, 0);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(30)), sFMiYaMK94T, 6);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY("Please wait while we fetch International merchant details", androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, 2, null), C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYaMK94T, 54, 0, 65016);
            sFMiYaMK94T = sFMiYaMK94T;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f15)), sFMiYaMK94T, 6);
            float f16 = 36;
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(C7hy1o.rJCQt16(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.dUI84(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f16)), 0.6f), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f14))), null, 1, null), sFMiYaMK94T, 0);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, mY3jR4, 1.0f, false, 2, null), sFMiYaMK94T, 0);
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(C7hy1o.rJCQt16(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR4, 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f16), 7, null), fxz8mb.GU39Hcg.qLLw0g(56)), 0.0f, 1, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(28))), null, 1, null), sFMiYaMK94T, 0);
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(-56356913);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.SvaBAkIt
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return O4Wup9pT.zPJpxWz();
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            Function0 function0 = (Function0) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(bv3FS.dUI84(mY3jR4, mY3jR2.yxejkub()), fxz8mb.GU39Hcg.qLLw0g(f14));
            PI2oT3rO pI2oT3rO = PI2oT3rO.eszJ2B0a;
            androidx.compose.material3.EY5bX.eszJ2B0a(function0, jqavhZPJpxWz, false, null, null, pI2oT3rO.eszJ2B0a(), sFMiYaMK94T, 196614, 28);
            sFMiYaMK94T.rJCQt16(-56343281);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.JnxaAci
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return O4Wup9pT.qLLw0g();
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.material3.EY5bX.eszJ2B0a((Function0) objSgXstV4, androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(bv3FS.dUI84(mY3jR4, mY3jR2.uYRSwDm()), fxz8mb.GU39Hcg.qLLw0g(f14)), false, null, null, pI2oT3rO.aXYSYCVY(), sFMiYaMK94T, 196614, 28);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.DfHk7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return O4Wup9pT.oZ7qYn(modifier, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit qLLw0g() {
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "eas-fullscreen-shimmer");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, "eas-fullscreen-shimmer");
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz() {
        return Unit.INSTANCE;
    }
}
