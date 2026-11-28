package net.one97.paytm.passbook.common.compose;

import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class Wg91SLQ {
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:44:0x0086  */
    /* JADX WARN: Code duplicated, block: B:45:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:76:0x0106  */
    /* JADX WARN: Code duplicated, block: B:78:0x010c  */
    /* JADX WARN: Code duplicated, block: B:81:0x016c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0178  */
    /* JADX WARN: Code duplicated, block: B:85:0x017c  */
    /* JADX WARN: Code duplicated, block: B:88:0x019b  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:93:0x026c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0276  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    public static final void eLbhX59K(final p202gi.LNd998w item, final long j10, final long j11, final Function0 onClick, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        long j12;
        int i13;
        int i14;
        androidx.compose.ui.JQAVH jqavh2;
        int i15;
        int i16;
        androidx.compose.ui.JQAVH jqavh3;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        final String strAXYSYCVY;
        boolean zMTWLV;
        Object objSgXstV2;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1447729571);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(item) : sFMiYaMK94T.aNB31q(item) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            j12 = j10;
        } else {
            j12 = j10;
            if ((i10 & 48) == 0) {
                i12 |= sFMiYaMK94T.bsO5Vo(j12) ? 32 : 16;
            }
        }
        if ((i11 & 4) == 0) {
            if ((i10 & 384) == 0) {
                i12 |= sFMiYaMK94T.bsO5Vo(j11) ? 256 : 128;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(onClick)) {
                    i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i13 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i13;
            }
            i14 = i11 & 16;
            if (i14 != 0) {
                if ((i10 & 24576) == 0) {
                    jqavh2 = jqavh;
                    if (sFMiYaMK94T.mTWLV(jqavh2)) {
                        i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i15 = 8192;
                    }
                    i12 |= i15;
                }
                i16 = i12;
                if ((i16 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i14 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1447729571, i16, -1, "net.one97.paytm.passbook.common.compose.SwipeActionButton (SwipeActionButton.kt:35)");
                    }
                    sFMiYaMK94T.rJCQt16(867055638);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(item.eszJ2B0a(), sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(867060429);
                    zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.BcXKTU
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Wg91SLQ.zDWsfFRp(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                    float f10 = 8;
                    androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.SFMiYa.aXYSYCVY(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh3, false, (Function1) objSgXstV2, 1, null), vVpVRy, null, false, null, null, onClick, 28, null), fxz8mb.GU39Hcg.qLLw0g(f10));
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 54);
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                    function2AXYSYCVY = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(item.aXYSYCVY(), sFMiYaMK94T, 0);
                    androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, j12, 0, 2, null);
                    androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, strAXYSYCVY, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(20)), null, null, 0.0f, cpUzyAXYSYCVY, sFMiYaMK94T, 384, 56);
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.ui.text.ZTkvew3 zTkvew3N84TFkA9 = ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9();
                    int iEszJ2B0a2 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null), "net.one97.paytm:id/swipe-action-" + strAXYSYCVY), j11, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a2), 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 2, 0, null, zTkvew3N84TFkA9, sFMiYa2, i16 & 896, 3120, 54776);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh5;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    jqavh4 = jqavh2;
                    sFMiYa2 = sFMiYaMK94T;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.AjKBk
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Wg91SLQ.ivfTYNl(item, j10, j11, onClick, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 24576;
            jqavh2 = jqavh;
            i16 = i12;
            if ((i16 & 9363) == 9362) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1447729571, i16, -1, "net.one97.paytm.passbook.common.compose.SwipeActionButton (SwipeActionButton.kt:35)");
                }
                sFMiYaMK94T.rJCQt16(867055638);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy2 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(item.eszJ2B0a(), sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(867060429);
                zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.BcXKTU
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Wg91SLQ.zDWsfFRp(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.BcXKTU
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Wg91SLQ.zDWsfFRp(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                float f11 = 8;
                androidx.compose.ui.JQAVH jqavhZPJpxWz2 = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.SFMiYa.aXYSYCVY(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh3, false, (Function1) objSgXstV2, 1, null), vVpVRy2, null, false, null, null, onClick, 28, null), fxz8mb.GU39Hcg.qLLw0g(f11));
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 54);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR4.ivfTYNl());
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
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K2 = yse280u.N1vNRFSd.eLbhX59K(item.aXYSYCVY(), sFMiYaMK94T, 0);
                androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY2 = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, j12, 0, 2, null);
                androidx.compose.ui.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K2, strAXYSYCVY, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(20)), null, null, 0.0f, cpUzyAXYSYCVY2, sFMiYaMK94T, 384, 56);
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.text.ZTkvew3 zTkvew3N84TFkA10 = ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9();
                int iEszJ2B0a3 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR5, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, 13, null), "net.one97.paytm:id/swipe-action-" + strAXYSYCVY), j11, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a3), 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 2, 0, null, zTkvew3N84TFkA10, sFMiYa2, i16 & 896, 3120, 54776);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh6;
            } else {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1447729571, i16, -1, "net.one97.paytm.passbook.common.compose.SwipeActionButton (SwipeActionButton.kt:35)");
                }
                sFMiYaMK94T.rJCQt16(867055638);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(item.eszJ2B0a(), sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(867060429);
                zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.BcXKTU
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Wg91SLQ.zDWsfFRp(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.BcXKTU
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Wg91SLQ.zDWsfFRp(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh7 = jqavh3;
                float f12 = 8;
                androidx.compose.ui.JQAVH jqavhZPJpxWz3 = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.SFMiYa.aXYSYCVY(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh3, false, (Function1) objSgXstV2, 1, null), vVpVRy3, null, false, null, null, onClick, 28, null), fxz8mb.GU39Hcg.qLLw0g(f12));
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR6.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR6.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR6.dUI84());
                function2AXYSYCVY = mY3jR6.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR6.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K3 = yse280u.N1vNRFSd.eLbhX59K(item.aXYSYCVY(), sFMiYaMK94T, 0);
                androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY3 = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, j12, 0, 2, null);
                androidx.compose.ui.JQAVH.MY3jR mY3jR7 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K3, strAXYSYCVY, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR7, fxz8mb.GU39Hcg.qLLw0g(20)), null, null, 0.0f, cpUzyAXYSYCVY3, sFMiYaMK94T, 384, 56);
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.text.ZTkvew3 zTkvew3N84TFkA11 = ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9();
                int iEszJ2B0a4 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR7, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 0.0f, 0.0f, 13, null), "net.one97.paytm:id/swipe-action-" + strAXYSYCVY), j11, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a4), 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 2, 0, null, zTkvew3N84TFkA11, sFMiYa2, i16 & 896, 3120, 54776);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh7;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.AjKBk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Wg91SLQ.ivfTYNl(item, j10, j11, onClick, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(onClick)) {
                i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i13 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i13;
        }
        i14 = i11 & 16;
        if (i14 != 0) {
            if ((i10 & 24576) == 0) {
                jqavh2 = jqavh;
                if (sFMiYaMK94T.mTWLV(jqavh2)) {
                    i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i15 = 8192;
                }
                i12 |= i15;
            }
            i16 = i12;
            if ((i16 & 9363) == 9362) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1447729571, i16, -1, "net.one97.paytm.passbook.common.compose.SwipeActionButton (SwipeActionButton.kt:35)");
                }
                sFMiYaMK94T.rJCQt16(867055638);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy4 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(item.eszJ2B0a(), sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(867060429);
                zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.BcXKTU
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Wg91SLQ.zDWsfFRp(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.BcXKTU
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Wg91SLQ.zDWsfFRp(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                float f13 = 8;
                androidx.compose.ui.JQAVH jqavhZPJpxWz4 = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.SFMiYa.aXYSYCVY(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh3, false, (Function1) objSgXstV2, 1, null), vVpVRy4, null, false, null, null, onClick, 28, null), fxz8mb.GU39Hcg.qLLw0g(f13));
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz4);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR8.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a4, mY3jR8.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR8.dUI84());
                function2AXYSYCVY = mY3jR8.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR8.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K4 = yse280u.N1vNRFSd.eLbhX59K(item.aXYSYCVY(), sFMiYaMK94T, 0);
                androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY4 = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, j12, 0, 2, null);
                androidx.compose.ui.JQAVH.MY3jR mY3jR9 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K4, strAXYSYCVY, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR9, fxz8mb.GU39Hcg.qLLw0g(20)), null, null, 0.0f, cpUzyAXYSYCVY4, sFMiYaMK94T, 384, 56);
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.text.ZTkvew3 zTkvew3N84TFkA12 = ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9();
                int iEszJ2B0a5 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR9, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, 0.0f, 13, null), "net.one97.paytm:id/swipe-action-" + strAXYSYCVY), j11, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a5), 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 2, 0, null, zTkvew3N84TFkA12, sFMiYa2, i16 & 896, 3120, 54776);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh8;
            } else {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1447729571, i16, -1, "net.one97.paytm.passbook.common.compose.SwipeActionButton (SwipeActionButton.kt:35)");
                }
                sFMiYaMK94T.rJCQt16(867055638);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy5 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(item.eszJ2B0a(), sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(867060429);
                zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.BcXKTU
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Wg91SLQ.zDWsfFRp(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.BcXKTU
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Wg91SLQ.zDWsfFRp(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                float f14 = 8;
                androidx.compose.ui.JQAVH jqavhZPJpxWz5 = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.SFMiYa.aXYSYCVY(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh3, false, (Function1) objSgXstV2, 1, null), vVpVRy5, null, false, null, null, onClick, 28, null), fxz8mb.GU39Hcg.qLLw0g(f14));
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz5);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR10 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR10.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a5, mY3jR10.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR10.dUI84());
                function2AXYSYCVY = mY3jR10.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR10.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt10 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K5 = yse280u.N1vNRFSd.eLbhX59K(item.aXYSYCVY(), sFMiYaMK94T, 0);
                androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY5 = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, j12, 0, 2, null);
                androidx.compose.ui.JQAVH.MY3jR mY3jR11 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K5, strAXYSYCVY, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR11, fxz8mb.GU39Hcg.qLLw0g(20)), null, null, 0.0f, cpUzyAXYSYCVY5, sFMiYaMK94T, 384, 56);
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.text.ZTkvew3 zTkvew3N84TFkA13 = ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9();
                int iEszJ2B0a6 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR11, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f14), 0.0f, 0.0f, 13, null), "net.one97.paytm:id/swipe-action-" + strAXYSYCVY), j11, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a6), 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 2, 0, null, zTkvew3N84TFkA13, sFMiYa2, i16 & 896, 3120, 54776);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh9;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.AjKBk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Wg91SLQ.ivfTYNl(item, j10, j11, onClick, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 24576;
        jqavh2 = jqavh;
        i16 = i12;
        if ((i16 & 9363) == 9362) {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1447729571, i16, -1, "net.one97.paytm.passbook.common.compose.SwipeActionButton (SwipeActionButton.kt:35)");
            }
            sFMiYaMK94T.rJCQt16(867055638);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy6 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(item.eszJ2B0a(), sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(867060429);
            zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.BcXKTU
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Wg91SLQ.zDWsfFRp(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.BcXKTU
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Wg91SLQ.zDWsfFRp(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavh10 = jqavh3;
            float f15 = 8;
            androidx.compose.ui.JQAVH jqavhZPJpxWz6 = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.SFMiYa.aXYSYCVY(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh3, false, (Function1) objSgXstV2, 1, null), vVpVRy6, null, false, null, null, onClick, 28, null), fxz8mb.GU39Hcg.qLLw0g(f15));
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz6);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR12 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR12.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a6, mY3jR12.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR12.dUI84());
            function2AXYSYCVY = mY3jR12.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR12.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt11 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K6 = yse280u.N1vNRFSd.eLbhX59K(item.aXYSYCVY(), sFMiYaMK94T, 0);
            androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY6 = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, j12, 0, 2, null);
            androidx.compose.ui.JQAVH.MY3jR mY3jR13 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K6, strAXYSYCVY, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR13, fxz8mb.GU39Hcg.qLLw0g(20)), null, null, 0.0f, cpUzyAXYSYCVY6, sFMiYaMK94T, 384, 56);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.text.ZTkvew3 zTkvew3N84TFkA14 = ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9();
            int iEszJ2B0a7 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR13, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f15), 0.0f, 0.0f, 13, null), "net.one97.paytm:id/swipe-action-" + strAXYSYCVY), j11, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a7), 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 2, 0, null, zTkvew3N84TFkA14, sFMiYa2, i16 & 896, 3120, 54776);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh10;
        } else {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1447729571, i16, -1, "net.one97.paytm.passbook.common.compose.SwipeActionButton (SwipeActionButton.kt:35)");
            }
            sFMiYaMK94T.rJCQt16(867055638);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy7 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(item.eszJ2B0a(), sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(867060429);
            zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.BcXKTU
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Wg91SLQ.zDWsfFRp(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.BcXKTU
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Wg91SLQ.zDWsfFRp(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavh11 = jqavh3;
            float f16 = 8;
            androidx.compose.ui.JQAVH jqavhZPJpxWz7 = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.SFMiYa.aXYSYCVY(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh3, false, (Function1) objSgXstV2, 1, null), vVpVRy7, null, false, null, null, onClick, 28, null), fxz8mb.GU39Hcg.qLLw0g(f16));
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a7 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz7);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR14 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR14.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a7, mY3jR14.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR14.dUI84());
            function2AXYSYCVY = mY3jR14.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR14.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt12 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K7 = yse280u.N1vNRFSd.eLbhX59K(item.aXYSYCVY(), sFMiYaMK94T, 0);
            androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY7 = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, j12, 0, 2, null);
            androidx.compose.ui.JQAVH.MY3jR mY3jR15 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K7, strAXYSYCVY, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR15, fxz8mb.GU39Hcg.qLLw0g(20)), null, null, 0.0f, cpUzyAXYSYCVY7, sFMiYaMK94T, 384, 56);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.text.ZTkvew3 zTkvew3N84TFkA15 = ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9();
            int iEszJ2B0a8 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR15, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f16), 0.0f, 0.0f, 13, null), "net.one97.paytm:id/swipe-action-" + strAXYSYCVY), j11, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a8), 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 2, 0, null, zTkvew3N84TFkA15, sFMiYa2, i16 & 896, 3120, 54776);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh11;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.AjKBk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Wg91SLQ.ivfTYNl(item, j10, j11, onClick, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(p202gi.LNd998w lNd998w, long j10, long j11, Function0 function0, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        eLbhX59K(lNd998w, j10, j11, function0, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }
}
