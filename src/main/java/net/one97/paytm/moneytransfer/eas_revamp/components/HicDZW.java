package net.one97.paytm.moneytransfer.eas_revamp.components;

import android.graphics.Color;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class HicDZW {
    public static final Unit mTWLV(String str, androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.text.ZTkvew3 zTkvew3, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        yxejkub(str, jqavh, zTkvew3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final void oZ7qYn(final p291jf.HicDZW paymentOption, final Function0 onClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(paymentOption, "paymentOption");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1074758422);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(paymentOption) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onClick) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1074758422, i11, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddCCItem (AddCCItem.kt:49)");
            }
            p291jf.U080F u080fN84TFkA9 = paymentOption.n84TFkA9();
            final String strELbhX59K = u080fN84TFkA9 != null ? u080fN84TFkA9.eLbhX59K() : null;
            sFMiYaMK94T.rJCQt16(331397274);
            if (strELbhX59K == null) {
                strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.add_card, sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 16;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.ivfTYNl(mY3jR, androidx.compose.foundation.Lx1jI.eszJ2B0a(fxz8mb.GU39Hcg.qLLw0g(1), C7hy1o.uYRSwDm(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0)), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(12)));
            sFMiYaMK94T.rJCQt16(331411363);
            boolean z10 = (i11 & 112) == 32;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AAnYcst
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HicDZW.rjljd6i(onClick);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhEszJ2B0a, false, null, null, (Function0) objSgXstV, 7, null);
            sFMiYaMK94T.rJCQt16(331413294);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(strELbhX59K);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HicDZW.uYRSwDm(strELbhX59K, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhZDWsfFRp, true, (Function1) objSgXstV2);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10));
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 54);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.moneytransfer.NUIvmoc.mt_ic_credit_card, sFMiYaMK94T, 0);
            androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl = mY3jR2.ivfTYNl();
            androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(44)), fxz8mb.GU39Hcg.qLLw0g(6));
            sFMiYaMK94T.rJCQt16(781692461);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV3 == mY3jR4.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HicDZW.q1ORKN((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, "Credit Card Icon", bcXKTU.eLbhX59K(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZPJpxWz, false, (Function1) objSgXstV3, 1, null), mY3jR2.q1ORKN()), rfq3aa8IvfTYNl, null, 0.0f, null, sFMiYaMK94T, 3120, 112);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavhELbhX59K2 = bcXKTU.eLbhX59K(mY3jR, mY3jR2.rjljd6i());
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K2);
            Function0 function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a2, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            sFMiYaMK94T.rJCQt16(1491204077);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR4.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HicDZW.zPJpxWz((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            yxejkub(paymentOption.zPJpxWz(), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR, false, (Function1) objSgXstV4, 1, null), ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYaMK94T, 0, 0);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYaMK94T, 6);
            sFMiYaMK94T.rJCQt16(1491213846);
            Object objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (objSgXstV5 == mY3jR4.eszJ2B0a()) {
                objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.XbU7b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HicDZW.qLLw0g((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR, false, (Function1) objSgXstV5, 1, null);
            p291jf.U080F u080fN84TFkA10 = paymentOption.n84TFkA9();
            String strELbhX59K2 = u080fN84TFkA10 != null ? u080fN84TFkA10.eLbhX59K() : null;
            sFMiYaMK94T.rJCQt16(1491215951);
            if (strELbhX59K2 == null) {
                strELbhX59K2 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.add_card, sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strELbhX59K2, jqavhZDWsfFRp2, C7hy1o.uYRSwDm(Kc.AAnYcst.textPrimaryMedium, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K(), sFMiYaMK94T, 0, 0, 65528);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.W7Cnq5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HicDZW.uTIfLNK0(paymentOption, onClick, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit q1ORKN(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "bank-icon");
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "action-cta-add-card");
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(p291jf.HicDZW hicDZW, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        oZ7qYn(hicDZW, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit uYRSwDm(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0183  */
    /* JADX WARN: Code duplicated, block: B:56:0x018f  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    public static final void yxejkub(final String text, androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.text.ZTkvew3 zTkvew3, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        androidx.compose.ui.text.ZTkvew3 zTkvew4;
        int i14;
        androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.ui.text.ZTkvew3 zTkvew3EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        final androidx.compose.ui.text.ZTkvew3 zTkvew5;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(text, "text");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1741916187);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(text) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & 384) == 0) {
                    zTkvew4 = zTkvew3;
                    if (sFMiYaMK94T.mTWLV(zTkvew4)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i12 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        zTkvew3EszJ2B0a = androidx.compose.ui.text.ZTkvew3.zDWsfFRp.eszJ2B0a();
                    } else {
                        zTkvew3EszJ2B0a = zTkvew4;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1741916187, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.GradientText (AddCCItem.kt:107)");
                    }
                    List listListOf = CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#ED594F"))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#FF9730"))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#6B3A94")))});
                    List listListOf2 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Float.valueOf(0.2489f), listListOf.get(0)), TuplesKt.to(Float.valueOf(0.4846f), listListOf.get(1)), TuplesKt.to(Float.valueOf(0.8572f), listListOf.get(2))});
                    int iAXYSYCVY = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
                    androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR = androidx.compose.ui.graphics.BcXKTU.Companion;
                    Pair[] pairArr = (Pair[]) listListOf2.toArray(new Pair[0]);
                    androidx.compose.ui.text.ZTkvew3 zTkvew6 = zTkvew3EszJ2B0a;
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(text, jqavh5, 0L, 0L, null, null, null, 0L, null, null, 0L, iAXYSYCVY, false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.eLbhX59K(zTkvew3EszJ2B0a, androidx.compose.ui.graphics.BcXKTU.MY3jR.zDWsfFRp(mY3jR, (Pair[]) Arrays.copyOf(pairArr, pairArr.length), 0.0f, 0.0f, androidx.compose.ui.graphics.RVhqXS.eszJ2B0a.eszJ2B0a(), 6, null), 0.0f, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 33554430, null), sFMiYa2, i12 & 126, 3120, 55292);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh5;
                    zTkvew5 = zTkvew6;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    sFMiYa2 = sFMiYaMK94T;
                    jqavh4 = jqavh2;
                    zTkvew5 = zTkvew4;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.GU39Hcg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return HicDZW.mTWLV(text, jqavh4, zTkvew5, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 384;
            zTkvew4 = zTkvew3;
            if ((i12 & 147) == 146) {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    zTkvew3EszJ2B0a = androidx.compose.ui.text.ZTkvew3.zDWsfFRp.eszJ2B0a();
                } else {
                    zTkvew3EszJ2B0a = zTkvew4;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1741916187, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.GradientText (AddCCItem.kt:107)");
                }
                List listListOf3 = CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#ED594F"))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#FF9730"))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#6B3A94")))});
                List listListOf4 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Float.valueOf(0.2489f), listListOf3.get(0)), TuplesKt.to(Float.valueOf(0.4846f), listListOf3.get(1)), TuplesKt.to(Float.valueOf(0.8572f), listListOf3.get(2))});
                int iAXYSYCVY2 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
                androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR2 = androidx.compose.ui.graphics.BcXKTU.Companion;
                Pair[] pairArr2 = (Pair[]) listListOf4.toArray(new Pair[0]);
                androidx.compose.ui.text.ZTkvew3 zTkvew7 = zTkvew3EszJ2B0a;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(text, jqavh6, 0L, 0L, null, null, null, 0L, null, null, 0L, iAXYSYCVY2, false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.eLbhX59K(zTkvew3EszJ2B0a, androidx.compose.ui.graphics.BcXKTU.MY3jR.zDWsfFRp(mY3jR2, (Pair[]) Arrays.copyOf(pairArr2, pairArr2.length), 0.0f, 0.0f, androidx.compose.ui.graphics.RVhqXS.eszJ2B0a.eszJ2B0a(), 6, null), 0.0f, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 33554430, null), sFMiYa2, i12 & 126, 3120, 55292);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh6;
                zTkvew5 = zTkvew7;
            } else {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    zTkvew3EszJ2B0a = androidx.compose.ui.text.ZTkvew3.zDWsfFRp.eszJ2B0a();
                } else {
                    zTkvew3EszJ2B0a = zTkvew4;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1741916187, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.GradientText (AddCCItem.kt:107)");
                }
                List listListOf5 = CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#ED594F"))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#FF9730"))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#6B3A94")))});
                List listListOf6 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Float.valueOf(0.2489f), listListOf5.get(0)), TuplesKt.to(Float.valueOf(0.4846f), listListOf5.get(1)), TuplesKt.to(Float.valueOf(0.8572f), listListOf5.get(2))});
                int iAXYSYCVY3 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
                androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR3 = androidx.compose.ui.graphics.BcXKTU.Companion;
                Pair[] pairArr3 = (Pair[]) listListOf6.toArray(new Pair[0]);
                androidx.compose.ui.text.ZTkvew3 zTkvew8 = zTkvew3EszJ2B0a;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavh7 = jqavh3;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(text, jqavh7, 0L, 0L, null, null, null, 0L, null, null, 0L, iAXYSYCVY3, false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.eLbhX59K(zTkvew3EszJ2B0a, androidx.compose.ui.graphics.BcXKTU.MY3jR.zDWsfFRp(mY3jR3, (Pair[]) Arrays.copyOf(pairArr3, pairArr3.length), 0.0f, 0.0f, androidx.compose.ui.graphics.RVhqXS.eszJ2B0a.eszJ2B0a(), 6, null), 0.0f, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 33554430, null), sFMiYa2, i12 & 126, 3120, 55292);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh7;
                zTkvew5 = zTkvew8;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.GU39Hcg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HicDZW.mTWLV(text, jqavh4, zTkvew5, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & 384) == 0) {
                zTkvew4 = zTkvew3;
                if (sFMiYaMK94T.mTWLV(zTkvew4)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i12 & 147) == 146) {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    zTkvew3EszJ2B0a = androidx.compose.ui.text.ZTkvew3.zDWsfFRp.eszJ2B0a();
                } else {
                    zTkvew3EszJ2B0a = zTkvew4;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1741916187, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.GradientText (AddCCItem.kt:107)");
                }
                List listListOf7 = CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#ED594F"))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#FF9730"))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#6B3A94")))});
                List listListOf8 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Float.valueOf(0.2489f), listListOf7.get(0)), TuplesKt.to(Float.valueOf(0.4846f), listListOf7.get(1)), TuplesKt.to(Float.valueOf(0.8572f), listListOf7.get(2))});
                int iAXYSYCVY4 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
                androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR4 = androidx.compose.ui.graphics.BcXKTU.Companion;
                Pair[] pairArr4 = (Pair[]) listListOf8.toArray(new Pair[0]);
                androidx.compose.ui.text.ZTkvew3 zTkvew9 = zTkvew3EszJ2B0a;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(text, jqavh8, 0L, 0L, null, null, null, 0L, null, null, 0L, iAXYSYCVY4, false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.eLbhX59K(zTkvew3EszJ2B0a, androidx.compose.ui.graphics.BcXKTU.MY3jR.zDWsfFRp(mY3jR4, (Pair[]) Arrays.copyOf(pairArr4, pairArr4.length), 0.0f, 0.0f, androidx.compose.ui.graphics.RVhqXS.eszJ2B0a.eszJ2B0a(), 6, null), 0.0f, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 33554430, null), sFMiYa2, i12 & 126, 3120, 55292);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh8;
                zTkvew5 = zTkvew9;
            } else {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    zTkvew3EszJ2B0a = androidx.compose.ui.text.ZTkvew3.zDWsfFRp.eszJ2B0a();
                } else {
                    zTkvew3EszJ2B0a = zTkvew4;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1741916187, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.GradientText (AddCCItem.kt:107)");
                }
                List listListOf9 = CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#ED594F"))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#FF9730"))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#6B3A94")))});
                List listListOf10 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Float.valueOf(0.2489f), listListOf9.get(0)), TuplesKt.to(Float.valueOf(0.4846f), listListOf9.get(1)), TuplesKt.to(Float.valueOf(0.8572f), listListOf9.get(2))});
                int iAXYSYCVY5 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
                androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR5 = androidx.compose.ui.graphics.BcXKTU.Companion;
                Pair[] pairArr5 = (Pair[]) listListOf10.toArray(new Pair[0]);
                androidx.compose.ui.text.ZTkvew3 zTkvew10 = zTkvew3EszJ2B0a;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(text, jqavh9, 0L, 0L, null, null, null, 0L, null, null, 0L, iAXYSYCVY5, false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.eLbhX59K(zTkvew3EszJ2B0a, androidx.compose.ui.graphics.BcXKTU.MY3jR.zDWsfFRp(mY3jR5, (Pair[]) Arrays.copyOf(pairArr5, pairArr5.length), 0.0f, 0.0f, androidx.compose.ui.graphics.RVhqXS.eszJ2B0a.eszJ2B0a(), 6, null), 0.0f, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 33554430, null), sFMiYa2, i12 & 126, 3120, 55292);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh9;
                zTkvew5 = zTkvew10;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.GU39Hcg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HicDZW.mTWLV(text, jqavh4, zTkvew5, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        zTkvew4 = zTkvew3;
        if ((i12 & 147) == 146) {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i13 != 0) {
                zTkvew3EszJ2B0a = androidx.compose.ui.text.ZTkvew3.zDWsfFRp.eszJ2B0a();
            } else {
                zTkvew3EszJ2B0a = zTkvew4;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1741916187, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.GradientText (AddCCItem.kt:107)");
            }
            List listListOf11 = CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#ED594F"))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#FF9730"))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#6B3A94")))});
            List listListOf12 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Float.valueOf(0.2489f), listListOf11.get(0)), TuplesKt.to(Float.valueOf(0.4846f), listListOf11.get(1)), TuplesKt.to(Float.valueOf(0.8572f), listListOf11.get(2))});
            int iAXYSYCVY6 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
            androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR6 = androidx.compose.ui.graphics.BcXKTU.Companion;
            Pair[] pairArr6 = (Pair[]) listListOf12.toArray(new Pair[0]);
            androidx.compose.ui.text.ZTkvew3 zTkvew11 = zTkvew3EszJ2B0a;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavh10 = jqavh3;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(text, jqavh10, 0L, 0L, null, null, null, 0L, null, null, 0L, iAXYSYCVY6, false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.eLbhX59K(zTkvew3EszJ2B0a, androidx.compose.ui.graphics.BcXKTU.MY3jR.zDWsfFRp(mY3jR6, (Pair[]) Arrays.copyOf(pairArr6, pairArr6.length), 0.0f, 0.0f, androidx.compose.ui.graphics.RVhqXS.eszJ2B0a.eszJ2B0a(), 6, null), 0.0f, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 33554430, null), sFMiYa2, i12 & 126, 3120, 55292);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh10;
            zTkvew5 = zTkvew11;
        } else {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i13 != 0) {
                zTkvew3EszJ2B0a = androidx.compose.ui.text.ZTkvew3.zDWsfFRp.eszJ2B0a();
            } else {
                zTkvew3EszJ2B0a = zTkvew4;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1741916187, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.GradientText (AddCCItem.kt:107)");
            }
            List listListOf13 = CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#ED594F"))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#FF9730"))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor("#6B3A94")))});
            List listListOf14 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Float.valueOf(0.2489f), listListOf13.get(0)), TuplesKt.to(Float.valueOf(0.4846f), listListOf13.get(1)), TuplesKt.to(Float.valueOf(0.8572f), listListOf13.get(2))});
            int iAXYSYCVY7 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
            androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR7 = androidx.compose.ui.graphics.BcXKTU.Companion;
            Pair[] pairArr7 = (Pair[]) listListOf14.toArray(new Pair[0]);
            androidx.compose.ui.text.ZTkvew3 zTkvew12 = zTkvew3EszJ2B0a;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavh11 = jqavh3;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(text, jqavh11, 0L, 0L, null, null, null, 0L, null, null, 0L, iAXYSYCVY7, false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.eLbhX59K(zTkvew3EszJ2B0a, androidx.compose.ui.graphics.BcXKTU.MY3jR.zDWsfFRp(mY3jR7, (Pair[]) Arrays.copyOf(pairArr7, pairArr7.length), 0.0f, 0.0f, androidx.compose.ui.graphics.RVhqXS.eszJ2B0a.eszJ2B0a(), 6, null), 0.0f, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 33554430, null), sFMiYa2, i12 & 126, 3120, 55292);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh11;
            zTkvew5 = zTkvew12;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.GU39Hcg
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HicDZW.mTWLV(text, jqavh4, zTkvew5, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit zPJpxWz(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "bank-title");
        return Unit.INSTANCE;
    }
}
