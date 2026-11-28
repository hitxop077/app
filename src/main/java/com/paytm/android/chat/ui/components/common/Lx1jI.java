package com.paytm.android.chat.ui.components.common;

import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import com.paytm.android.chat.utils.AppUtilKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class Lx1jI {
    /* JADX WARN: Code duplicated, block: B:44:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:47:0x0109  */
    /* JADX WARN: Code duplicated, block: B:50:0x0115  */
    /* JADX WARN: Code duplicated, block: B:51:0x0119  */
    /* JADX WARN: Code duplicated, block: B:56:0x0146  */
    /* JADX WARN: Code duplicated, block: B:59:0x016f  */
    /* JADX WARN: Code duplicated, block: B:62:0x01e7  */
    public static final void eLbhX59K(final String header, androidx.compose.ui.text.ZTkvew3 zTkvew3, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        final androidx.compose.ui.text.ZTkvew3 zTkvew4;
        androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        int i13;
        Intrinsics.checkNotNullParameter(header, "header");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1059061637);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = i10 | (sFMiYaMK94T.mTWLV(header) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                zTkvew4 = zTkvew3;
                if (sFMiYaMK94T.mTWLV(zTkvew4)) {
                    i13 = 32;
                }
                i12 |= i13;
            } else {
                zTkvew4 = zTkvew3;
            }
            i13 = 16;
            i12 |= i13;
        } else {
            zTkvew4 = zTkvew3;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) == 0 || sFMiYaMK94T.q1ORKN()) {
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                    zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(androidx.compose.material.AL02fFI.eszJ2B0a.eLbhX59K(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).osx7Pl0E(), 0L, fxz8mb.XR9Xco.rjljd6i(15), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.osx7Pl0E(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777209, null);
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1059061637, i12, -1, "com.paytm.android.chat.ui.components.common.Header (Header.kt:27)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhZPJpxWz = Db8eU7XV.zPJpxWz(Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(16));
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR2.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.HicDZW
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Lx1jI.zDWsfFRp((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.text.ZTkvew3 zTkvew5 = zTkvew3IvfTYNl;
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(header, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR, false, (Function1) objSgXstV, 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3IvfTYNl, AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa2, i12 & 14, 0, 65532);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                zTkvew4 = zTkvew5;
            } else {
                sFMiYaMK94T.qLLw0g();
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
            }
            zTkvew3IvfTYNl = zTkvew4;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1059061637, i12, -1, "com.paytm.android.chat.ui.components.common.Header (Header.kt:27)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhZPJpxWz2 = Db8eU7XV.zPJpxWz(Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(16));
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR4.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
            function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.HicDZW
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Lx1jI.zDWsfFRp((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.text.ZTkvew3 zTkvew6 = zTkvew3IvfTYNl;
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.aXYSYCVY(header, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR3, false, (Function1) objSgXstV, 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3IvfTYNl, AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa2, i12 & 14, 0, 65532);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            zTkvew4 = zTkvew6;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.JQAVH
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Lx1jI.ivfTYNl(header, zTkvew4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(String str, androidx.compose.ui.text.ZTkvew3 zTkvew3, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        eLbhX59K(str, zTkvew3, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.oyaOvpOs(semantics);
        return Unit.INSTANCE;
    }
}
