package net.one97.paytm.passbook.v2.home.ui.card;

import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material.FsJiNjAN;
import androidx.compose.material3.IvVqPzQ;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.S9Hj6Bxi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RkdvoZ {
    /* JADX WARN: Code duplicated, block: B:40:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x009d  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:63:0x011b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0129  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public static final void aXYSYCVY(boolean z10, final String str, boolean z11, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        boolean z12;
        int i12;
        boolean z13;
        boolean z14;
        boolean z15;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        androidx.compose.ui.JQAVH jqavhAXYSYCVY;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        final boolean z16;
        final boolean z17;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1967971398);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            z12 = z10;
        } else if ((i10 & 6) == 0) {
            z12 = z10;
            i12 = (sFMiYaMK94T.rtsRj(z12) ? 4 : 2) | i10;
        } else {
            z12 = z10;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 == 0) {
            if ((i10 & 384) == 0) {
                z13 = z11;
                i12 |= sFMiYaMK94T.rtsRj(z13) ? 256 : 128;
            }
            if ((i12 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i13 != 0) {
                    z14 = true;
                } else {
                    z14 = z12;
                }
                if (i14 != 0) {
                    z15 = false;
                } else {
                    z15 = z13;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1967971398, i12, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAddAccountFallbackCard (PBAddAccountFallbackCard.kt:28)");
                }
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null);
                sFMiYaMK94T.rJCQt16(317115845);
                if (z14) {
                    jqavhAXYSYCVY = net.one97.paytm.passbook.v2.util.HicDZW.aXYSYCVY(mY3jR, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_1dp, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_16dp, sFMiYaMK94T, 0), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.borderNeutralMedium, sFMiYaMK94T, 0));
                } else {
                    jqavhAXYSYCVY = mY3jR;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(jqavhOsx7Pl0E.ivfTYNl(jqavhAXYSYCVY), "net.one97.paytm:id/add-account-fallback");
                UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.add, sFMiYaMK94T, 0), null, S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/add-account-fallback-icon"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.iconPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 432, 0);
                IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a.zDWsfFRp(str, z15), sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(Db8eU7XV.q1ORKN(mY3jR, fxz8mb.GU39Hcg.qLLw0g(5), 0.0f, 2, null), "net.one97.paytm:id/add-account-fallback-text"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), sFMiYaMK94T, 48, 0, 65016);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z16 = z15;
                z17 = z14;
            } else {
                sFMiYaMK94T.qLLw0g();
                z17 = z12;
                z16 = z13;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.LksRT6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RkdvoZ.eLbhX59K(z17, str, z16, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        z13 = z11;
        if ((i12 & 147) == 146) {
            if (i13 != 0) {
                z14 = true;
            } else {
                z14 = z12;
            }
            if (i14 != 0) {
                z15 = false;
            } else {
                z15 = z13;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1967971398, i12, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAddAccountFallbackCard (PBAddAccountFallbackCard.kt:28)");
            }
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null);
            sFMiYaMK94T.rJCQt16(317115845);
            if (z14) {
                jqavhAXYSYCVY = net.one97.paytm.passbook.v2.util.HicDZW.aXYSYCVY(mY3jR, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_1dp, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_16dp, sFMiYaMK94T, 0), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.borderNeutralMedium, sFMiYaMK94T, 0));
            } else {
                jqavhAXYSYCVY = mY3jR;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(jqavhOsx7Pl0E3.ivfTYNl(jqavhAXYSYCVY), "net.one97.paytm:id/add-account-fallback");
            UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.add, sFMiYaMK94T, 0), null, S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/add-account-fallback-icon"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.iconPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 432, 0);
            IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a.zDWsfFRp(str, z15), sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(Db8eU7XV.q1ORKN(mY3jR, fxz8mb.GU39Hcg.qLLw0g(5), 0.0f, 2, null), "net.one97.paytm:id/add-account-fallback-text"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), sFMiYaMK94T, 48, 0, 65016);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z16 = z15;
            z17 = z14;
        } else {
            if (i13 != 0) {
                z14 = true;
            } else {
                z14 = z12;
            }
            if (i14 != 0) {
                z15 = false;
            } else {
                z15 = z13;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1967971398, i12, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAddAccountFallbackCard (PBAddAccountFallbackCard.kt:28)");
            }
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null);
            sFMiYaMK94T.rJCQt16(317115845);
            if (z14) {
                jqavhAXYSYCVY = net.one97.paytm.passbook.v2.util.HicDZW.aXYSYCVY(mY3jR, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_1dp, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_16dp, sFMiYaMK94T, 0), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.borderNeutralMedium, sFMiYaMK94T, 0));
            } else {
                jqavhAXYSYCVY = mY3jR;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(jqavhOsx7Pl0E5.ivfTYNl(jqavhAXYSYCVY), "net.one97.paytm:id/add-account-fallback");
            UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a3);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
            function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.add, sFMiYaMK94T, 0), null, S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/add-account-fallback-icon"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.iconPrimaryStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 432, 0);
            IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a.zDWsfFRp(str, z15), sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(Db8eU7XV.q1ORKN(mY3jR, fxz8mb.GU39Hcg.qLLw0g(5), 0.0f, 2, null), "net.one97.paytm:id/add-account-fallback-text"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), sFMiYaMK94T, 48, 0, 65016);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z16 = z15;
            z17 = z14;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.LksRT6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RkdvoZ.eLbhX59K(z17, str, z16, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(boolean z10, String str, boolean z11, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        aXYSYCVY(z10, str, z11, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
