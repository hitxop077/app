package net.one97.paytm.passbook.v3.uth.ui;

import android.content.Context;
import androidx.compose.foundation.O0DWnU;
import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.foundation.layout.O5Z56VT6;
import androidx.compose.foundation.layout.VI3TfJlk;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.S9Hj6Bxi;
import androidx.compose.ui.semantics.AXWzg4r;
import androidx.compose.ui.semantics.JmXmcSi;
import androidx.compose.ui.semantics.XR9Xco;
import androidx.compose.ui.text.ZTkvew3;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.common.compose.CuakH3s9;
import net.one97.paytm.passbook.utility.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class JQAVH {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Mg.JQAVH.values().length];
            try {
                iArr[Mg.JQAVH.REFRESHING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Mg.JQAVH.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Mg.JQAVH.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Mg.JQAVH.FAILED_WITH_RETRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final Unit jAM6dcNA(String str, XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:103:0x034b  */
    /* JADX WARN: Code duplicated, block: B:105:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:106:0x03be  */
    /* JADX WARN: Code duplicated, block: B:109:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:113:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:115:0x041e  */
    /* JADX WARN: Code duplicated, block: B:118:0x042c  */
    /* JADX WARN: Code duplicated, block: B:122:0x0437  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:69:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x010e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0111 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x011e  */
    /* JADX WARN: Code duplicated, block: B:75:0x012d  */
    /* JADX WARN: Code duplicated, block: B:76:0x013c  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:82:0x01af  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:91:0x0202  */
    /* JADX WARN: Code duplicated, block: B:93:0x0205  */
    /* JADX WARN: Code duplicated, block: B:94:0x0251  */
    /* JADX WARN: Code duplicated, block: B:95:0x028a  */
    /* JADX WARN: Code duplicated, block: B:98:0x02f2  */
    public static final void mTWLV(final Mg.JQAVH jqavh, final Function0 function0, float f10, SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        float fQLLw0g;
        Context context;
        long jZDWsfFRp;
        long jZDWsfFRp2;
        long jZDWsfFRp3;
        long jZDWsfFRp4;
        int iDUI84;
        int iDUI85;
        Mg.JQAVH jqavh2;
        Object objSgXstV;
        SFMiYa.MY3jR mY3jR;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy;
        int i13;
        Pair pair;
        String str;
        androidx.compose.ui.JQAVH.MY3jR mY3jR2;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int i14;
        int i15;
        final String str2;
        androidx.compose.ui.JQAVH.MY3jR mY3jR3;
        Object obj;
        float f11;
        boolean zMTWLV;
        Object objSgXstV2;
        long j10;
        final Function0 function1;
        boolean z10;
        Object objSgXstV3;
        OTtpwH oTtpwHNyeBEo;
        OTtpwH oTtpwHNyeBEo2;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1880038072);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        int i16 = i11 & 4;
        if (i16 == 0) {
            if ((i10 & 384) == 0) {
                fQLLw0g = f10;
                i12 |= sFMiYaMK94T.oyaOvpOs(fQLLw0g) ? 256 : 128;
            }
            if ((i12 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i16 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(12);
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(1880038072, i12, -1, "net.one97.paytm.passbook.v3.uth.ui.RefreshStrip (PaymentHistoryHeaderCompose.kt:182)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundPositiveWeak, sFMiYaMK94T, 0);
                jZDWsfFRp2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundNegativeWeak, sFMiYaMK94T, 0);
                int i17 = net.one97.paytm.passbook.Bv3FS.textPositiveStrong;
                jZDWsfFRp3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i17, sFMiYaMK94T, 0);
                jZDWsfFRp4 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralMedium, sFMiYaMK94T, 0);
                iDUI84 = UvR31Td.dUI84(context, i17);
                iDUI85 = UvR31Td.dUI84(context, net.one97.paytm.passbook.Bv3FS.iconNeutralModerate);
                jqavh2 = Mg.JQAVH.REFRESHING;
                if (jqavh != jqavh2 && jqavh != Mg.JQAVH.SUCCESS) {
                    jZDWsfFRp3 = jZDWsfFRp4;
                }
                if (jqavh != jqavh2) {
                    iDUI84 = iDUI85;
                }
                if (jqavh == Mg.JQAVH.IDLE) {
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final float f12 = fQLLw0g;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v3.uth.ui.XbU7b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return JQAVH.rJCQt16(jqavh, function0, f12, i10, i11, (SFMiYa) obj2, ((Integer) obj3).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                float f13 = fQLLw0g;
                sFMiYaMK94T.rJCQt16(-1618631468);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                int[] iArr = MY3jR.eszJ2B0a;
                i13 = iArr[jqavh.ordinal()];
                if (i13 == 1) {
                    pair = TuplesKt.to(ANa7XE.rjljd6i(jZDWsfFRp), context.getString(net.one97.paytm.passbook.Gyx10a.passbook_refreshing));
                } else if (i13 == 2) {
                    pair = TuplesKt.to(ANa7XE.rjljd6i(jZDWsfFRp), context.getString(net.one97.paytm.passbook.Gyx10a.passbook_refreshed));
                } else if (i13 != 3 || i13 == 4) {
                    pair = TuplesKt.to(ANa7XE.rjljd6i(jZDWsfFRp2), context.getString(net.one97.paytm.passbook.Gyx10a.passbook_refresh_failed));
                } else {
                    pair = TuplesKt.to(ANa7XE.rjljd6i(jZDWsfFRp), "");
                }
                ((ANa7XE) pair.component1()).sMxPLer();
                Object objComponent2 = pair.component2();
                Intrinsics.checkNotNullExpressionValue(objComponent2, "component2(...)");
                str = (String) objComponent2;
                mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhQ1ORKN = Db8eU7XV.q1ORKN(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(24)).ivfTYNl(mY3jR2), f13, 0.0f, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
                function2AXYSYCVY = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
                BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                i14 = iArr[jqavh.ordinal()];
                if (i14 == 1) {
                    i15 = i12;
                    str2 = str;
                    mY3jR3 = mY3jR2;
                    obj = null;
                    sFMiYaMK94T.rJCQt16(-1486296753);
                    net.one97.paytm.passbook.common.compose.Bv3FS.zDWsfFRp("pb_refresh_arrow_anim.lottie", null, false, false, 0, true, 0, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(16)), "net.one97.paytm:id/payment_history_header_refresh_anim"), null, Integer.valueOf(iDUI84), null, sFMiYaMK94T, 12779526, 0, 1374);
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit = Unit.INSTANCE;
                } else if (i14 != 2) {
                    sFMiYaMK94T.rJCQt16(-1485569555);
                    str2 = str;
                    mY3jR3 = mY3jR2;
                    obj = null;
                    i15 = i12;
                    net.one97.paytm.passbook.common.compose.Bv3FS.zDWsfFRp("pb_refresh_arrow_anim.lottie", null, false, true, 0, false, 0, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(16)), "net.one97.paytm:id/payment_history_header_refresh_anim"), null, Integer.valueOf(iDUI84), null, sFMiYaMK94T, 12585990, 0, 1398);
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    i15 = i12;
                    str2 = str;
                    mY3jR3 = mY3jR2;
                    obj = null;
                    sFMiYaMK94T.rJCQt16(-1485899519);
                    net.one97.paytm.passbook.common.compose.Bv3FS.zDWsfFRp("pb_cb_success.lottie", null, false, false, 0, false, 0, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(16)), "net.one97.paytm:id/payment_history_header_refresh_anim"), null, null, null, sFMiYaMK94T, 12779526, 0, 1886);
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit3 = Unit.INSTANCE;
                }
                f11 = 8;
                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
                ZTkvew3 zTkvew3RtsRj = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj();
                sFMiYaMK94T.rJCQt16(-463544503);
                zMTWLV = sFMiYaMK94T.mTWLV(str2);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.v3.uth.ui.W7Cnq5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return JQAVH.jAM6dcNA(str2, (XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR3, false, (Function1) objSgXstV2, 1, obj), "net.one97.paytm:id/payment_history_header_refresh_text");
                j10 = jZDWsfFRp3;
                HTDmd.aXYSYCVY(str2, jqavhEszJ2B0a, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3RtsRj, sFMiYaMK94T, 0, 0, 65528);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.rJCQt16(-463540283);
                if (jqavh == Mg.JQAVH.FAILED_WITH_RETRY) {
                    FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
                    String string = context.getString(net.one97.paytm.passbook.Gyx10a.passbook_retry_strip);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    ZTkvew3 zTkvew3IvfTYNl = ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16773119, null);
                    sFMiYaMK94T.rJCQt16(-463523550);
                    if ((i15 & 112) == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (!z10 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                        function1 = function0;
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v3.uth.ui.GU39Hcg
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return JQAVH.rtsRj(function1);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        function1 = function0;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    HTDmd.aXYSYCVY(string, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(mY3jR3, vVpVRy, null, false, null, null, (Function0) objSgXstV3, 28, null), "net.one97.paytm:id/payment_history_header_refresh_cta"), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 0, 65528);
                    sFMiYaMK94T = sFMiYaMK94T;
                } else {
                    function1 = function0;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                fQLLw0g = f13;
            } else {
                sFMiYaMK94T.qLLw0g();
                function1 = function0;
            }
            oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo2 != null) {
                final Function0 function2 = function1;
                final float f14 = fQLLw0g;
                oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v3.uth.ui.HicDZW
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return JQAVH.oyaOvpOs(jqavh, function2, f14, i10, i11, (SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        fQLLw0g = f10;
        if ((i12 & 147) == 146) {
            if (i16 != 0) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(12);
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(1880038072, i12, -1, "net.one97.paytm.passbook.v3.uth.ui.RefreshStrip (PaymentHistoryHeaderCompose.kt:182)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundPositiveWeak, sFMiYaMK94T, 0);
            jZDWsfFRp2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundNegativeWeak, sFMiYaMK94T, 0);
            int i18 = net.one97.paytm.passbook.Bv3FS.textPositiveStrong;
            jZDWsfFRp3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i18, sFMiYaMK94T, 0);
            jZDWsfFRp4 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralMedium, sFMiYaMK94T, 0);
            iDUI84 = UvR31Td.dUI84(context, i18);
            iDUI85 = UvR31Td.dUI84(context, net.one97.paytm.passbook.Bv3FS.iconNeutralModerate);
            jqavh2 = Mg.JQAVH.REFRESHING;
            if (jqavh != jqavh2) {
                jZDWsfFRp3 = jZDWsfFRp4;
            }
            if (jqavh != jqavh2) {
                iDUI84 = iDUI85;
            }
            if (jqavh == Mg.JQAVH.IDLE) {
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final float f15 = fQLLw0g;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v3.uth.ui.XbU7b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return JQAVH.rJCQt16(jqavh, function0, f15, i10, i11, (SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            float f16 = fQLLw0g;
            sFMiYaMK94T.rJCQt16(-1618631468);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            int[] iArr2 = MY3jR.eszJ2B0a;
            i13 = iArr2[jqavh.ordinal()];
            if (i13 == 1) {
                pair = TuplesKt.to(ANa7XE.rjljd6i(jZDWsfFRp), context.getString(net.one97.paytm.passbook.Gyx10a.passbook_refreshing));
            } else if (i13 == 2) {
                pair = TuplesKt.to(ANa7XE.rjljd6i(jZDWsfFRp), context.getString(net.one97.paytm.passbook.Gyx10a.passbook_refreshed));
            } else if (i13 != 3) {
                pair = TuplesKt.to(ANa7XE.rjljd6i(jZDWsfFRp2), context.getString(net.one97.paytm.passbook.Gyx10a.passbook_refresh_failed));
            } else {
                pair = TuplesKt.to(ANa7XE.rjljd6i(jZDWsfFRp2), context.getString(net.one97.paytm.passbook.Gyx10a.passbook_refresh_failed));
            }
            ((ANa7XE) pair.component1()).sMxPLer();
            Object objComponent3 = pair.component2();
            Intrinsics.checkNotNullExpressionValue(objComponent3, "component2(...)");
            str = (String) objComponent3;
            mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQ1ORKN2 = Db8eU7XV.q1ORKN(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(24)).ivfTYNl(mY3jR2), f16, 0.0f, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR5.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY2, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
            function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
            BcXKTU bcXKTU2 = BcXKTU.eszJ2B0a;
            i14 = iArr2[jqavh.ordinal()];
            if (i14 == 1) {
                i15 = i12;
                str2 = str;
                mY3jR3 = mY3jR2;
                obj = null;
                sFMiYaMK94T.rJCQt16(-1486296753);
                net.one97.paytm.passbook.common.compose.Bv3FS.zDWsfFRp("pb_refresh_arrow_anim.lottie", null, false, false, 0, true, 0, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(16)), "net.one97.paytm:id/payment_history_header_refresh_anim"), null, Integer.valueOf(iDUI84), null, sFMiYaMK94T, 12779526, 0, 1374);
                sFMiYaMK94T.uYRSwDm();
                Unit unit4 = Unit.INSTANCE;
            } else if (i14 != 2) {
                sFMiYaMK94T.rJCQt16(-1485569555);
                str2 = str;
                mY3jR3 = mY3jR2;
                obj = null;
                i15 = i12;
                net.one97.paytm.passbook.common.compose.Bv3FS.zDWsfFRp("pb_refresh_arrow_anim.lottie", null, false, true, 0, false, 0, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(16)), "net.one97.paytm:id/payment_history_header_refresh_anim"), null, Integer.valueOf(iDUI84), null, sFMiYaMK94T, 12585990, 0, 1398);
                sFMiYaMK94T.uYRSwDm();
                Unit unit5 = Unit.INSTANCE;
            } else {
                i15 = i12;
                str2 = str;
                mY3jR3 = mY3jR2;
                obj = null;
                sFMiYaMK94T.rJCQt16(-1485899519);
                net.one97.paytm.passbook.common.compose.Bv3FS.zDWsfFRp("pb_cb_success.lottie", null, false, false, 0, false, 0, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(16)), "net.one97.paytm:id/payment_history_header_refresh_anim"), null, null, null, sFMiYaMK94T, 12779526, 0, 1886);
                sFMiYaMK94T.uYRSwDm();
                Unit unit6 = Unit.INSTANCE;
            }
            f11 = 8;
            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
            ZTkvew3 zTkvew3RtsRj2 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj();
            sFMiYaMK94T.rJCQt16(-463544503);
            zMTWLV = sFMiYaMK94T.mTWLV(str2);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.v3.uth.ui.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return JQAVH.jAM6dcNA(str2, (XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.v3.uth.ui.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return JQAVH.jAM6dcNA(str2, (XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR3, false, (Function1) objSgXstV2, 1, obj), "net.one97.paytm:id/payment_history_header_refresh_text");
            j10 = jZDWsfFRp3;
            HTDmd.aXYSYCVY(str2, jqavhEszJ2B0a2, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3RtsRj2, sFMiYaMK94T, 0, 0, 65528);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.rJCQt16(-463540283);
            if (jqavh == Mg.JQAVH.FAILED_WITH_RETRY) {
                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
                String string2 = context.getString(net.one97.paytm.passbook.Gyx10a.passbook_retry_strip);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                ZTkvew3 zTkvew3IvfTYNl2 = ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16773119, null);
                sFMiYaMK94T.rJCQt16(-463523550);
                if ((i15 & 112) == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z10) {
                    function1 = function0;
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v3.uth.ui.GU39Hcg
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JQAVH.rtsRj(function1);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    function1 = function0;
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v3.uth.ui.GU39Hcg
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JQAVH.rtsRj(function1);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                HTDmd.aXYSYCVY(string2, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(mY3jR3, vVpVRy, null, false, null, null, (Function0) objSgXstV3, 28, null), "net.one97.paytm:id/payment_history_header_refresh_cta"), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl2, sFMiYaMK94T, 0, 0, 65528);
                sFMiYaMK94T = sFMiYaMK94T;
            } else {
                function1 = function0;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            fQLLw0g = f16;
        } else {
            if (i16 != 0) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(12);
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(1880038072, i12, -1, "net.one97.paytm.passbook.v3.uth.ui.RefreshStrip (PaymentHistoryHeaderCompose.kt:182)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundPositiveWeak, sFMiYaMK94T, 0);
            jZDWsfFRp2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundNegativeWeak, sFMiYaMK94T, 0);
            int i19 = net.one97.paytm.passbook.Bv3FS.textPositiveStrong;
            jZDWsfFRp3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i19, sFMiYaMK94T, 0);
            jZDWsfFRp4 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralMedium, sFMiYaMK94T, 0);
            iDUI84 = UvR31Td.dUI84(context, i19);
            iDUI85 = UvR31Td.dUI84(context, net.one97.paytm.passbook.Bv3FS.iconNeutralModerate);
            jqavh2 = Mg.JQAVH.REFRESHING;
            if (jqavh != jqavh2) {
                jZDWsfFRp3 = jZDWsfFRp4;
            }
            if (jqavh != jqavh2) {
                iDUI84 = iDUI85;
            }
            if (jqavh == Mg.JQAVH.IDLE) {
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final float f17 = fQLLw0g;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v3.uth.ui.XbU7b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return JQAVH.rJCQt16(jqavh, function0, f17, i10, i11, (SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            float f18 = fQLLw0g;
            sFMiYaMK94T.rJCQt16(-1618631468);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            int[] iArr3 = MY3jR.eszJ2B0a;
            i13 = iArr3[jqavh.ordinal()];
            if (i13 == 1) {
                pair = TuplesKt.to(ANa7XE.rjljd6i(jZDWsfFRp), context.getString(net.one97.paytm.passbook.Gyx10a.passbook_refreshing));
            } else if (i13 == 2) {
                pair = TuplesKt.to(ANa7XE.rjljd6i(jZDWsfFRp), context.getString(net.one97.paytm.passbook.Gyx10a.passbook_refreshed));
            } else if (i13 != 3) {
                pair = TuplesKt.to(ANa7XE.rjljd6i(jZDWsfFRp2), context.getString(net.one97.paytm.passbook.Gyx10a.passbook_refresh_failed));
            } else {
                pair = TuplesKt.to(ANa7XE.rjljd6i(jZDWsfFRp2), context.getString(net.one97.paytm.passbook.Gyx10a.passbook_refresh_failed));
            }
            ((ANa7XE) pair.component1()).sMxPLer();
            Object objComponent4 = pair.component2();
            Intrinsics.checkNotNullExpressionValue(objComponent4, "component2(...)");
            str = (String) objComponent4;
            mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQ1ORKN3 = Db8eU7XV.q1ORKN(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(24)).ivfTYNl(mY3jR2), f18, 0.0f, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN3);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR6.ivfTYNl());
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
            BcXKTU bcXKTU3 = BcXKTU.eszJ2B0a;
            i14 = iArr3[jqavh.ordinal()];
            if (i14 == 1) {
                i15 = i12;
                str2 = str;
                mY3jR3 = mY3jR2;
                obj = null;
                sFMiYaMK94T.rJCQt16(-1486296753);
                net.one97.paytm.passbook.common.compose.Bv3FS.zDWsfFRp("pb_refresh_arrow_anim.lottie", null, false, false, 0, true, 0, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(16)), "net.one97.paytm:id/payment_history_header_refresh_anim"), null, Integer.valueOf(iDUI84), null, sFMiYaMK94T, 12779526, 0, 1374);
                sFMiYaMK94T.uYRSwDm();
                Unit unit7 = Unit.INSTANCE;
            } else if (i14 != 2) {
                sFMiYaMK94T.rJCQt16(-1485569555);
                str2 = str;
                mY3jR3 = mY3jR2;
                obj = null;
                i15 = i12;
                net.one97.paytm.passbook.common.compose.Bv3FS.zDWsfFRp("pb_refresh_arrow_anim.lottie", null, false, true, 0, false, 0, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(16)), "net.one97.paytm:id/payment_history_header_refresh_anim"), null, Integer.valueOf(iDUI84), null, sFMiYaMK94T, 12585990, 0, 1398);
                sFMiYaMK94T.uYRSwDm();
                Unit unit8 = Unit.INSTANCE;
            } else {
                i15 = i12;
                str2 = str;
                mY3jR3 = mY3jR2;
                obj = null;
                sFMiYaMK94T.rJCQt16(-1485899519);
                net.one97.paytm.passbook.common.compose.Bv3FS.zDWsfFRp("pb_cb_success.lottie", null, false, false, 0, false, 0, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(16)), "net.one97.paytm:id/payment_history_header_refresh_anim"), null, null, null, sFMiYaMK94T, 12779526, 0, 1886);
                sFMiYaMK94T.uYRSwDm();
                Unit unit9 = Unit.INSTANCE;
            }
            f11 = 8;
            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
            ZTkvew3 zTkvew3RtsRj3 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj();
            sFMiYaMK94T.rJCQt16(-463544503);
            zMTWLV = sFMiYaMK94T.mTWLV(str2);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.v3.uth.ui.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return JQAVH.jAM6dcNA(str2, (XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.v3.uth.ui.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return JQAVH.jAM6dcNA(str2, (XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR3, false, (Function1) objSgXstV2, 1, obj), "net.one97.paytm:id/payment_history_header_refresh_text");
            j10 = jZDWsfFRp3;
            HTDmd.aXYSYCVY(str2, jqavhEszJ2B0a3, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3RtsRj3, sFMiYaMK94T, 0, 0, 65528);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.rJCQt16(-463540283);
            if (jqavh == Mg.JQAVH.FAILED_WITH_RETRY) {
                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
                String string3 = context.getString(net.one97.paytm.passbook.Gyx10a.passbook_retry_strip);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                ZTkvew3 zTkvew3IvfTYNl3 = ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16773119, null);
                sFMiYaMK94T.rJCQt16(-463523550);
                if ((i15 & 112) == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z10) {
                    function1 = function0;
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v3.uth.ui.GU39Hcg
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JQAVH.rtsRj(function1);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    function1 = function0;
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v3.uth.ui.GU39Hcg
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JQAVH.rtsRj(function1);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                HTDmd.aXYSYCVY(string3, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(mY3jR3, vVpVRy, null, false, null, null, (Function0) objSgXstV3, 28, null), "net.one97.paytm:id/payment_history_header_refresh_cta"), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl3, sFMiYaMK94T, 0, 0, 65528);
                sFMiYaMK94T = sFMiYaMK94T;
            } else {
                function1 = function0;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            fQLLw0g = f18;
        }
        oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            final Function0 function3 = function1;
            final float f19 = fQLLw0g;
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v3.uth.ui.HicDZW
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return JQAVH.oyaOvpOs(jqavh, function3, f19, i10, i11, (SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final Unit oyaOvpOs(Mg.JQAVH jqavh, Function0 function0, float f10, int i10, int i11, SFMiYa sFMiYa, int i12) {
        mTWLV(jqavh, function0, f10, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit q1ORKN(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit rJCQt16(Mg.JQAVH jqavh, Function0 function0, float f10, int i10, int i11, SFMiYa sFMiYa, int i12) {
        mTWLV(jqavh, function0, f10, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit rtsRj(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit uYRSwDm(String str, String str2, boolean z10, Function0 function0, Function0 function1, Function0 function2, Mg.JQAVH jqavh, net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, Function0 function3, boolean z11, Function1 function4, int i10, int i11, int i12, SFMiYa sFMiYa, int i13) {
        zPJpxWz(str, str2, z10, function0, function1, function2, jqavh, aAnYcst, function3, z11, function4, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), FOuNY.eszJ2B0a(i11), i12);
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        JmXmcSi.eszJ2B0a(semantics, true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0148  */
    /* JADX WARN: Code duplicated, block: B:103:0x014e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0151  */
    /* JADX WARN: Code duplicated, block: B:108:0x0158  */
    /* JADX WARN: Code duplicated, block: B:110:0x015f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0165  */
    /* JADX WARN: Code duplicated, block: B:114:0x016b  */
    /* JADX WARN: Code duplicated, block: B:115:0x016e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0173  */
    /* JADX WARN: Code duplicated, block: B:120:0x017f  */
    /* JADX WARN: Code duplicated, block: B:126:0x019a  */
    /* JADX WARN: Code duplicated, block: B:128:0x019d  */
    /* JADX WARN: Code duplicated, block: B:129:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:132:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:136:0x01af  */
    /* JADX WARN: Code duplicated, block: B:138:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:142:0x01be  */
    /* JADX WARN: Code duplicated, block: B:145:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:148:0x023a  */
    /* JADX WARN: Code duplicated, block: B:151:0x027b  */
    /* JADX WARN: Code duplicated, block: B:154:0x0287  */
    /* JADX WARN: Code duplicated, block: B:155:0x028b  */
    /* JADX WARN: Code duplicated, block: B:158:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:160:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:163:0x030f  */
    /* JADX WARN: Code duplicated, block: B:166:0x031b  */
    /* JADX WARN: Code duplicated, block: B:167:0x031f  */
    /* JADX WARN: Code duplicated, block: B:170:0x0340  */
    /* JADX WARN: Code duplicated, block: B:172:0x034e  */
    /* JADX WARN: Code duplicated, block: B:175:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:177:0x0421  */
    /* JADX WARN: Code duplicated, block: B:180:0x042d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0431  */
    /* JADX WARN: Code duplicated, block: B:184:0x0450  */
    /* JADX WARN: Code duplicated, block: B:186:0x045e  */
    /* JADX WARN: Code duplicated, block: B:189:0x0497  */
    /* JADX WARN: Code duplicated, block: B:190:0x0499  */
    /* JADX WARN: Code duplicated, block: B:193:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:197:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:200:0x051a  */
    /* JADX WARN: Code duplicated, block: B:201:0x051c  */
    /* JADX WARN: Code duplicated, block: B:204:0x0523  */
    /* JADX WARN: Code duplicated, block: B:208:0x052d  */
    /* JADX WARN: Code duplicated, block: B:211:0x0575  */
    /* JADX WARN: Code duplicated, block: B:213:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:214:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:217:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:221:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:223:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:225:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:228:0x061a  */
    /* JADX WARN: Code duplicated, block: B:230:0x0620  */
    /* JADX WARN: Code duplicated, block: B:234:0x0697 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:237:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:240:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:244:0x0703  */
    /* JADX WARN: Code duplicated, block: B:246:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0126  */
    /* JADX WARN: Code duplicated, block: B:89:0x0129  */
    /* JADX WARN: Code duplicated, block: B:91:0x012d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0133  */
    /* JADX WARN: Code duplicated, block: B:94:0x0136  */
    /* JADX WARN: Code duplicated, block: B:98:0x013d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0142  */
    public static final void zPJpxWz(final String title, String str, final boolean z10, Function0 onSearchClick, final Function0 onFilterClick, Function0 onDownloadClick, final Mg.JQAVH refreshState, net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, final Function0 onRetryClick, boolean z11, Function1 function1, SFMiYa sFMiYa, final int i10, final int i11, final int i12) {
        int i13;
        int i14;
        int i15;
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst2;
        int i16;
        int i17;
        boolean z12;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        String str2;
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst3;
        boolean z13;
        Function1 function2;
        Context context;
        long jZDWsfFRp;
        Object objSgXstV;
        SFMiYa.MY3jR mY3jR;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy;
        float f10;
        androidx.compose.ui.JQAVH.MY3jR mY3jR2;
        Object objSgXstV2;
        androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd;
        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3;
        int iEszJ2B0a;
        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4;
        Function0 function0EszJ2B0a;
        SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        float f11;
        int i23;
        SFMiYa sFMiYa2;
        final Function0 function0;
        final Function0 function3;
        int i24;
        androidx.compose.ui.JQAVH.MY3jR mY3jR5;
        int i25;
        int i26;
        String str3;
        float f12;
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst4;
        final Function1 function4;
        final net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst5;
        final String str4;
        final boolean z14;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        boolean z15;
        Object objSgXstV3;
        CpUzy.MY3jR mY3jR6;
        boolean z16;
        Object objSgXstV4;
        boolean z17;
        Object objSgXstV5;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onSearchClick, "onSearchClick");
        Intrinsics.checkNotNullParameter(onFilterClick, "onFilterClick");
        Intrinsics.checkNotNullParameter(onDownloadClick, "onDownloadClick");
        Intrinsics.checkNotNullParameter(refreshState, "refreshState");
        Intrinsics.checkNotNullParameter(onRetryClick, "onRetryClick");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(286815345);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = i10 | (sFMiYaMK94T.mTWLV(title) ? 4 : 2);
        } else {
            i13 = i10;
        }
        int i27 = i12 & 2;
        if (i27 != 0) {
            i15 = i13 | 48;
            i14 = 16;
        } else {
            if ((i10 & 48) == 0) {
                i14 = 16;
                i13 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
            } else {
                i14 = 16;
            }
            i15 = i13;
        }
        if ((i12 & 4) != 0) {
            i15 |= 384;
        } else if ((i10 & 384) == 0) {
            i15 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i12 & 8) != 0) {
            i15 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i15 |= sFMiYaMK94T.aNB31q(onSearchClick) ? EmiUtil.EMI_PLAN_REQUEST_CODE : 1024;
        }
        if ((i12 & 16) != 0) {
            i15 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i15 |= sFMiYaMK94T.aNB31q(onFilterClick) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i12 & 32) != 0) {
            i15 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i15 |= sFMiYaMK94T.aNB31q(onDownloadClick) ? 131072 : 65536;
        }
        if ((i12 & 64) != 0) {
            i15 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            i15 |= sFMiYaMK94T.mTWLV(refreshState) ? 1048576 : 524288;
        }
        int i28 = 128 & i12;
        if (i28 == 0) {
            if ((i10 & 12582912) == 0) {
                aAnYcst2 = aAnYcst;
                i15 |= sFMiYaMK94T.mTWLV(aAnYcst2) ? 8388608 : 4194304;
            }
            if ((256 & i12) != 0) {
                i15 |= 100663296;
            } else if ((i10 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(onRetryClick)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i15 |= i16;
            }
            i17 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
            if (i17 != 0) {
                i15 |= 805306368;
                z12 = z11;
            } else {
                z12 = z11;
                if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.rtsRj(z12)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i15 |= i18;
                }
            }
            i19 = 1024 & i12;
            if (i19 != 0) {
                if ((i11 & 6) == 0) {
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i22 = i11 | i21;
                } else {
                    i20 = i11;
                }
                if ((i15 & 306783379) != 306783378 && (i20 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
                    sFMiYaMK94T.qLLw0g();
                    function3 = onDownloadClick;
                    function0 = onSearchClick;
                    z14 = z12;
                    sFMiYa2 = sFMiYaMK94T;
                    aAnYcst5 = aAnYcst2;
                    str4 = str;
                    function4 = function1;
                } else {
                    if (i27 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i28 != 0) {
                        aAnYcst3 = null;
                    } else {
                        aAnYcst3 = aAnYcst2;
                    }
                    if (i17 != 0) {
                        z13 = false;
                    } else {
                        z13 = z12;
                    }
                    if (i19 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(286815345, i15, i20, "net.one97.paytm.passbook.v3.uth.ui.PaymentHistoryHeaderCompose (PaymentHistoryHeaderCompose.kt:64)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.iconNeutralStrong, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(-28283378);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    f10 = i14;
                    float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(f10);
                    float fZDWsfFRp = CuakH3s9.zDWsfFRp();
                    mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    int i29 = i20;
                    androidx.compose.ui.JQAVH jqavhIvfTYNl = Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null).ivfTYNl(Db8eU7XV.uYRSwDm(mY3jR2, 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 7, null)).ivfTYNl(mY3jR2);
                    sFMiYaMK94T.rJCQt16(-28271514);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.v3.uth.ui.MY3jR
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return JQAVH.yxejkub((XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhIvfTYNl, false, (Function1) objSgXstV2, 1, null), "net.one97.paytm:id/payment_history_header");
                    n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                    mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR3.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                    mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
                    function2AXYSYCVY = mY3jR4.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
                    O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                    FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
                    androidx.compose.ui.JQAVH jqavhQ1ORKN = Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), fQLLw0g, 0.0f, 2, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd.ivfTYNl(), mY3jR3.rjljd6i(), sFMiYaMK94T, 54);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
                    function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                    function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                    BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                    int iAXYSYCVY = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
                    long jZDWsfFRp2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0);
                    ZTkvew3 zTkvew3WtGiK9b = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).wtGiK9b();
                    androidx.compose.ui.JQAVH jqavhIvfTYNl2 = CPitRVD.ivfTYNl(bcXKTU, mY3jR2, 1.0f, false, 2, null);
                    f11 = 24;
                    i23 = i15;
                    HTDmd.aXYSYCVY(title, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.rjljd6i(jqavhIvfTYNl2, fxz8mb.GU39Hcg.qLLw0g(f11)), "net.one97.paytm:id/payment_history_header_title"), jZDWsfFRp2, 0L, null, null, null, 0L, null, null, 0L, iAXYSYCVY, false, 1, 0, null, zTkvew3WtGiK9b, sFMiYaMK94T, i15 & 14, 3120, 55288);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.rJCQt16(-14868154);
                    if (z13) {
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR3.rjljd6i(), sFMiYa2, 48);
                        i25 = 0;
                        iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                        RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa2.zDWsfFRp();
                        mY3jR5 = mY3jR2;
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, mY3jR5);
                        function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
                        if (sFMiYa2.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa2.rjljd6i();
                        if (sFMiYa2.eImdmIyv()) {
                            sFMiYa2.rrOpSI(function0EszJ2B0a3);
                        } else {
                            sFMiYa2.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY2, mY3jR4.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
                        function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
                        if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                            sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                            sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
                        androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.passbook.SFMiYa.pods_search, sFMiYa2, 0);
                        String string = context.getString(net.one97.paytm.passbook.Gyx10a.passbook_search);
                        androidx.compose.ui.JQAVH jqavhJAM6dcNA = Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f11));
                        sFMiYa2.rJCQt16(-1614560713);
                        i24 = i23;
                        if ((i24 & 7168) == 2048) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objSgXstV3 = sFMiYa2.sgXstV();
                        if (!z15 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                            function0 = onSearchClick;
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v3.uth.ui.AAnYcst
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return JQAVH.qLLw0g(function0);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV3);
                        } else {
                            function0 = onSearchClick;
                        }
                        sFMiYa2.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhJAM6dcNA, vVpVRy, null, false, null, null, (Function0) objSgXstV3, 28, null), "net.one97.paytm:id/payment_history_header_search");
                        mY3jR6 = CpUzy.aXYSYCVY;
                        O0DWnU.eszJ2B0a(lNd998wELbhX59K, string, jqavhEszJ2B0a2, null, null, 0.0f, CpUzy.MY3jR.aXYSYCVY(mY3jR6, jZDWsfFRp, 0, 2, null), sFMiYa2, 0, 56);
                        i26 = 6;
                        FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa2, 6);
                        androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K2 = yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.passbook.SFMiYa.filter, sFMiYa2, 0);
                        String string2 = context.getString(net.one97.paytm.passbook.Gyx10a.passbook_filter);
                        androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f11));
                        sFMiYa2.rJCQt16(-1614538089);
                        if ((57344 & i24) == 16384) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        objSgXstV4 = sFMiYa2.sgXstV();
                        if (z16 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: net.one97.paytm.passbook.v3.uth.ui.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return JQAVH.q1ORKN(onFilterClick);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV4);
                        }
                        sFMiYa2.uYRSwDm();
                        O0DWnU.eszJ2B0a(lNd998wELbhX59K2, string2, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhJAM6dcNA2, vVpVRy, null, false, null, null, (Function0) objSgXstV4, 28, null), "net.one97.paytm:id/payment_history_header_filter"), null, null, 0.0f, CpUzy.MY3jR.aXYSYCVY(mY3jR6, jZDWsfFRp, 0, 2, null), sFMiYa2, 0, 56);
                        sFMiYa2.rJCQt16(-1614530975);
                        if (z10) {
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa2, 6);
                            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K3 = yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.passbook.SFMiYa.download, sFMiYa2, 0);
                            String string3 = context.getString(net.one97.paytm.passbook.Gyx10a.pb_download_upi_statement);
                            androidx.compose.ui.JQAVH jqavhJAM6dcNA3 = Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f11));
                            sFMiYa2.rJCQt16(-1614512135);
                            if ((458752 & i24) == 131072) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objSgXstV5 = sFMiYa2.sgXstV();
                            if (!z17 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                                function3 = onDownloadClick;
                                objSgXstV5 = new Function0() { // from class: net.one97.paytm.passbook.v3.uth.ui.LNd998w
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return JQAVH.uTIfLNK0(function3);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV5);
                            } else {
                                function3 = onDownloadClick;
                            }
                            sFMiYa2.uYRSwDm();
                            O0DWnU.eszJ2B0a(lNd998wELbhX59K3, string3, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhJAM6dcNA3, vVpVRy, null, false, null, null, (Function0) objSgXstV5, 28, null), "net.one97.paytm:id/payment_history_header_statement"), null, null, 0.0f, CpUzy.MY3jR.aXYSYCVY(mY3jR6, jZDWsfFRp, 0, 2, null), sFMiYa2, 0, 56);
                        } else {
                            function3 = onDownloadClick;
                        }
                        sFMiYa2.uYRSwDm();
                        sFMiYa2.dUI84();
                    } else {
                        function0 = onSearchClick;
                        function3 = onDownloadClick;
                        i24 = i23;
                        mY3jR5 = mY3jR2;
                        i25 = 0;
                        i26 = 6;
                    }
                    sFMiYa2.uYRSwDm();
                    sFMiYa2.dUI84();
                    sFMiYa2.rJCQt16(-1008773232);
                    if (str2 != null || str2.length() == 0) {
                        str3 = str2;
                    } else {
                        FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYa2, i26);
                        str3 = str2;
                        HTDmd.aXYSYCVY(str3, S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(mY3jR5, fQLLw0g, 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/payment_history_header_subtitle"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralMedium, sFMiYa2, i25), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), sFMiYa2, ((i24 >> 3) & 14) | 48, 0, 65528);
                    }
                    sFMiYa2.uYRSwDm();
                    sFMiYa2.rJCQt16(-1008758338);
                    if (z13 || aAnYcst3 == null) {
                        f12 = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x06c4: MOVE (r43v3 'f12' float) = (r43v2 float) in method: net.one97.paytm.passbook.v3.uth.ui.JQAVH.zPJpxWz(java.lang.String, java.lang.String, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, Mg.JQAVH, net.one97.paytm.passbook.v2.util.AAnYcst, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.SFMiYa, int, int, int):void, file: classes11.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r43v2 float
                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                            */
                        /*
                            Method dump skipped, instruction units count: 1822
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.v3.uth.ui.JQAVH.zPJpxWz(java.lang.String, java.lang.String, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, Mg.JQAVH, net.one97.paytm.passbook.v2.util.AAnYcst, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.SFMiYa, int, int, int):void");
                    }
                }
