package net.one97.paytm.design.v3.components.compose;

import android.graphics.drawable.Drawable;
import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class VVpVRy {
    public static final androidx.compose.ui.graphics.painter.MY3jR bsO5Vo(Drawable drawable, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-138832782);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-138832782, i10, -1, "net.one97.paytm.design.v3.components.compose.rememberDrawablePainter (PaytmBadgeV3Compose.kt:633)");
        }
        sFMiYa.rJCQt16(1986381386);
        boolean zMTWLV = sFMiYa.mTWLV(drawable);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            androidx.compose.ui.graphics.painter.MY3jR mY3jR = new androidx.compose.ui.graphics.painter.MY3jR(androidx.compose.ui.graphics.YcaGN.eLbhX59K(kvnq9ju.AAnYcst.aXYSYCVY(drawable, 0, 0, null, 7, null)), 0L, 0L, 6, null);
            sFMiYa.z3luKc(mY3jR);
            objSgXstV = mY3jR;
        }
        androidx.compose.ui.graphics.painter.MY3jR mY3jR2 = (androidx.compose.ui.graphics.painter.MY3jR) objSgXstV;
        sFMiYa.uYRSwDm();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return mY3jR2;
    }

    public static final Unit jAM6dcNA(String str, MY3jR mY3jR, Drawable drawable, int i10, androidx.compose.ui.JQAVH jqavh, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        rJCQt16(str, mY3jR, drawable, i10, jqavh, sFMiYa, FOuNY.eszJ2B0a(i11 | 1), i12);
        return Unit.INSTANCE;
    }

    public static final Unit mTWLV(String str, int i10, boolean z10, int i11, Drawable drawable, int i12, androidx.compose.ui.JQAVH jqavh, String str2, int i13, int i14, androidx.compose.runtime.SFMiYa sFMiYa, int i15) {
        q1ORKN(str, i10, z10, i11, drawable, i12, jqavh, str2, sFMiYa, FOuNY.eszJ2B0a(i13 | 1), i14);
        return Unit.INSTANCE;
    }

    public static final String n84TFkA9(String str, int i10) {
        String strSubstring;
        if (i10 != 1 || str.length() <= 0) {
            return str;
        }
        if (StringsKt.endsWith$default(str, ku.XbU7b.ANY_NON_NULL_MARKER, false, 2, (Object) null)) {
            strSubstring = str.substring(0, StringsKt.getLastIndex(str));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = str;
        }
        try {
            return Integer.parseInt(strSubstring) > 99 ? "99+" : str;
        } catch (NumberFormatException unused) {
            return str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:56:0x0107  */
    /* JADX WARN: Code duplicated, block: B:58:0x0115  */
    /* JADX WARN: Code duplicated, block: B:61:0x0143  */
    /* JADX WARN: Code duplicated, block: B:64:0x017e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0188  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void oZ7qYn(final String str, final MY3jR mY3jR, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        String str2;
        int i12;
        MY3jR mY3jR2;
        int i13;
        androidx.compose.ui.JQAVH jqavh2;
        int i14;
        androidx.compose.ui.JQAVH jqavh3;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt16;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(259622449);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            str2 = str;
        } else if ((i10 & 6) == 0) {
            str2 = str;
            i12 = (sFMiYaMK94T.mTWLV(str2) ? 4 : 2) | i10;
        } else {
            str2 = str;
            i12 = i10;
        }
        if ((i11 & 2) == 0) {
            if ((i10 & 48) == 0) {
                mY3jR2 = mY3jR;
                i12 |= sFMiYaMK94T.mTWLV(mY3jR2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & 384) == 0) {
                    jqavh2 = jqavh;
                    if (sFMiYaMK94T.mTWLV(jqavh2)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i12 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i13 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(259622449, i12, -1, "net.one97.paytm.design.v3.components.compose.CountBadge (PaytmBadgeV3Compose.kt:187)");
                    }
                    float fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_20, sFMiYaMK94T, 0);
                    Xc.W7Cnq5 w7Cnq5 = (Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm());
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eszJ2B0a(jqavh3, fEszJ2B0a, fEszJ2B0a), r11p5ikb.GU39Hcg.oZ7qYn()), mY3jR2.eszJ2B0a(), null, 2, null), "paytm_badge_count");
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                    function2AXYSYCVY = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    long jAXYSYCVY = mY3jR2.aXYSYCVY();
                    long jUYRSwDm = w7Cnq5.ivfTYNl().uYRSwDm();
                    zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                    if (zKBAdRJCQt16 == null) {
                        zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                    }
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.aXYSYCVY(str2, null, jAXYSYCVY, jUYRSwDm, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYa2, i12 & 14, 3072, 122322);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    sFMiYa2 = sFMiYaMK94T;
                    jqavh4 = jqavh2;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.JQAVH
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VVpVRy.rjljd6i(str, mY3jR, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 384;
            jqavh2 = jqavh;
            if ((i12 & 147) == 146) {
                if (i13 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(259622449, i12, -1, "net.one97.paytm.design.v3.components.compose.CountBadge (PaytmBadgeV3Compose.kt:187)");
                }
                float fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_20, sFMiYaMK94T, 0);
                Xc.W7Cnq5 w7Cnq6 = (Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm());
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eszJ2B0a(jqavh3, fEszJ2B0a2, fEszJ2B0a2), r11p5ikb.GU39Hcg.oZ7qYn()), mY3jR2.eszJ2B0a(), null, 2, null), "paytm_badge_count");
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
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
                long jAXYSYCVY2 = mY3jR2.aXYSYCVY();
                long jUYRSwDm2 = w7Cnq6.ivfTYNl().uYRSwDm();
                zKBAdRJCQt16 = w7Cnq6.ivfTYNl().rJCQt16();
                if (zKBAdRJCQt16 == null) {
                    zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                }
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(str2, null, jAXYSYCVY2, jUYRSwDm2, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYa2, i12 & 14, 3072, 122322);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            } else {
                if (i13 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(259622449, i12, -1, "net.one97.paytm.design.v3.components.compose.CountBadge (PaytmBadgeV3Compose.kt:187)");
                }
                float fEszJ2B0a3 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_20, sFMiYaMK94T, 0);
                Xc.W7Cnq5 w7Cnq7 = (Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm());
                androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eszJ2B0a(jqavh3, fEszJ2B0a3, fEszJ2B0a3), r11p5ikb.GU39Hcg.oZ7qYn()), mY3jR2.eszJ2B0a(), null, 2, null), "paytm_badge_count");
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a3);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
                function2AXYSYCVY = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                long jAXYSYCVY3 = mY3jR2.aXYSYCVY();
                long jUYRSwDm3 = w7Cnq7.ivfTYNl().uYRSwDm();
                zKBAdRJCQt16 = w7Cnq7.ivfTYNl().rJCQt16();
                if (zKBAdRJCQt16 == null) {
                    zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                }
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(str2, null, jAXYSYCVY3, jUYRSwDm3, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYa2, i12 & 14, 3072, 122322);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.JQAVH
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VVpVRy.rjljd6i(str, mY3jR, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        mY3jR2 = mY3jR;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & 384) == 0) {
                jqavh2 = jqavh;
                if (sFMiYaMK94T.mTWLV(jqavh2)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i12 & 147) == 146) {
                if (i13 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(259622449, i12, -1, "net.one97.paytm.design.v3.components.compose.CountBadge (PaytmBadgeV3Compose.kt:187)");
                }
                float fEszJ2B0a4 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_20, sFMiYaMK94T, 0);
                Xc.W7Cnq5 w7Cnq8 = (Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm());
                androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eszJ2B0a(jqavh3, fEszJ2B0a4, fEszJ2B0a4), r11p5ikb.GU39Hcg.oZ7qYn()), mY3jR2.eszJ2B0a(), null, 2, null), "paytm_badge_count");
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a4);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn4, mY3jR6.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR6.dUI84());
                function2AXYSYCVY = mY3jR6.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR6.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                long jAXYSYCVY4 = mY3jR2.aXYSYCVY();
                long jUYRSwDm4 = w7Cnq8.ivfTYNl().uYRSwDm();
                zKBAdRJCQt16 = w7Cnq8.ivfTYNl().rJCQt16();
                if (zKBAdRJCQt16 == null) {
                    zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                }
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(str2, null, jAXYSYCVY4, jUYRSwDm4, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYa2, i12 & 14, 3072, 122322);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            } else {
                if (i13 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(259622449, i12, -1, "net.one97.paytm.design.v3.components.compose.CountBadge (PaytmBadgeV3Compose.kt:187)");
                }
                float fEszJ2B0a5 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_20, sFMiYaMK94T, 0);
                Xc.W7Cnq5 w7Cnq9 = (Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm());
                androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eszJ2B0a(jqavh3, fEszJ2B0a5, fEszJ2B0a5), r11p5ikb.GU39Hcg.oZ7qYn()), mY3jR2.eszJ2B0a(), null, 2, null), "paytm_badge_count");
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a5);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR7.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn5, mY3jR7.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR7.dUI84());
                function2AXYSYCVY = mY3jR7.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR7.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS5 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                long jAXYSYCVY5 = mY3jR2.aXYSYCVY();
                long jUYRSwDm5 = w7Cnq9.ivfTYNl().uYRSwDm();
                zKBAdRJCQt16 = w7Cnq9.ivfTYNl().rJCQt16();
                if (zKBAdRJCQt16 == null) {
                    zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                }
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(str2, null, jAXYSYCVY5, jUYRSwDm5, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYa2, i12 & 14, 3072, 122322);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.JQAVH
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VVpVRy.rjljd6i(str, mY3jR, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        jqavh2 = jqavh;
        if ((i12 & 147) == 146) {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(259622449, i12, -1, "net.one97.paytm.design.v3.components.compose.CountBadge (PaytmBadgeV3Compose.kt:187)");
            }
            float fEszJ2B0a6 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_20, sFMiYaMK94T, 0);
            Xc.W7Cnq5 w7Cnq10 = (Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm());
            androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eszJ2B0a(jqavh3, fEszJ2B0a6, fEszJ2B0a6), r11p5ikb.GU39Hcg.oZ7qYn()), mY3jR2.eszJ2B0a(), null, 2, null), "paytm_badge_count");
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a6);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn6, mY3jR8.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR8.dUI84());
            function2AXYSYCVY = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR8.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS6 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            long jAXYSYCVY6 = mY3jR2.aXYSYCVY();
            long jUYRSwDm6 = w7Cnq10.ivfTYNl().uYRSwDm();
            zKBAdRJCQt16 = w7Cnq10.ivfTYNl().rJCQt16();
            if (zKBAdRJCQt16 == null) {
                zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
            }
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.aXYSYCVY(str2, null, jAXYSYCVY6, jUYRSwDm6, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYa2, i12 & 14, 3072, 122322);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        } else {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(259622449, i12, -1, "net.one97.paytm.design.v3.components.compose.CountBadge (PaytmBadgeV3Compose.kt:187)");
            }
            float fEszJ2B0a7 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_20, sFMiYaMK94T, 0);
            Xc.W7Cnq5 w7Cnq11 = (Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm());
            androidx.compose.ui.JQAVH jqavhEszJ2B0a7 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.eszJ2B0a(jqavh3, fEszJ2B0a7, fEszJ2B0a7), r11p5ikb.GU39Hcg.oZ7qYn()), mY3jR2.eszJ2B0a(), null, 2, null), "paytm_badge_count");
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a7);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR9.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn7, mY3jR9.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR9.dUI84());
            function2AXYSYCVY = mY3jR9.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR9.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS7 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            long jAXYSYCVY7 = mY3jR2.aXYSYCVY();
            long jUYRSwDm7 = w7Cnq11.ivfTYNl().uYRSwDm();
            zKBAdRJCQt16 = w7Cnq11.ivfTYNl().rJCQt16();
            if (zKBAdRJCQt16 == null) {
                zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
            }
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.aXYSYCVY(str2, null, jAXYSYCVY7, jUYRSwDm7, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYa2, i12 & 14, 3072, 122322);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.JQAVH
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VVpVRy.rjljd6i(str, mY3jR, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final MY3jR oyaOvpOs(int i10, boolean z10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        Pair pair;
        sFMiYa.rJCQt16(-1252004770);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1252004770, i12, -1, "net.one97.paytm.design.v3.components.compose.getBadgeColors (PaytmBadgeV3Compose.kt:333)");
        }
        if (i10 == -100) {
            pair = z10 ? new Pair(Integer.valueOf(Kc.AAnYcst.backgroundOffset2Medium), Integer.valueOf(Kc.AAnYcst.textNeutralMedium)) : new Pair(Integer.valueOf(Kc.AAnYcst.backgroundNeutralWeak), Integer.valueOf(Kc.AAnYcst.textNeutralStrong));
        } else if (i10 == 1) {
            pair = z10 ? new Pair(Integer.valueOf(Kc.AAnYcst.backgroundNegativeWeak), Integer.valueOf(Kc.AAnYcst.textNegativeStrong)) : new Pair(Integer.valueOf(Kc.AAnYcst.backgroundNegativeStrong), Integer.valueOf(Kc.AAnYcst.textUniversalLight));
        } else if (i10 == 2) {
            pair = z10 ? new Pair(Integer.valueOf(Kc.AAnYcst.backgroundNoticeWeak), Integer.valueOf(Kc.AAnYcst.textNoticeStrong)) : new Pair(Integer.valueOf(Kc.AAnYcst.backgroundNoticeStrong), Integer.valueOf(Kc.AAnYcst.textUniversalLight));
        } else if (i10 == 3) {
            pair = z10 ? new Pair(Integer.valueOf(Kc.AAnYcst.backgroundPositiveWeak), Integer.valueOf(Kc.AAnYcst.textPositiveStrong)) : new Pair(Integer.valueOf(Kc.AAnYcst.backgroundPositiveStrong), Integer.valueOf(Kc.AAnYcst.textUniversalLight));
        } else if (i10 != 4) {
            pair = z10 ? new Pair(Integer.valueOf(Kc.AAnYcst.backgroundOffset2Medium), Integer.valueOf(Kc.AAnYcst.textPrimaryMedium)) : new Pair(Integer.valueOf(Kc.AAnYcst.backgroundPrimaryMedium), Integer.valueOf(Kc.AAnYcst.textUniversalLight));
        } else {
            pair = z10 ? new Pair(Integer.valueOf(Kc.AAnYcst.backgroundNoticeWeak), Integer.valueOf(Kc.AAnYcst.badgeTextHighlight)) : new Pair(Integer.valueOf(Kc.AAnYcst.badgeBackgroundHighlight), Integer.valueOf(Kc.AAnYcst.badgeTextHighlight));
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        if (i11 == 2) {
            iIntValue2 = iIntValue;
        }
        Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
        MY3jR mY3jR = new MY3jR(xbU7b.ivfTYNl(iIntValue, null, sFMiYa, 384, 2), xbU7b.ivfTYNl(iIntValue2, null, sFMiYa, 384, 2), null);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return mY3jR;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0121  */
    /* JADX WARN: Code duplicated, block: B:104:0x0124  */
    /* JADX WARN: Code duplicated, block: B:105:0x0126  */
    /* JADX WARN: Code duplicated, block: B:107:0x012a  */
    /* JADX WARN: Code duplicated, block: B:108:0x012d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0131  */
    /* JADX WARN: Code duplicated, block: B:111:0x0133  */
    /* JADX WARN: Code duplicated, block: B:114:0x013b  */
    /* JADX WARN: Code duplicated, block: B:117:0x015a  */
    /* JADX WARN: Code duplicated, block: B:119:0x015d  */
    /* JADX WARN: Code duplicated, block: B:121:0x016b  */
    /* JADX WARN: Code duplicated, block: B:123:0x017d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0185  */
    /* JADX WARN: Code duplicated, block: B:127:0x019a  */
    /* JADX WARN: Code duplicated, block: B:129:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:131:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:139:0x020b  */
    /* JADX WARN: Code duplicated, block: B:141:0x021d  */
    /* JADX WARN: Code duplicated, block: B:143:0x022d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0235  */
    /* JADX WARN: Code duplicated, block: B:147:0x024a  */
    /* JADX WARN: Code duplicated, block: B:151:0x0268  */
    /* JADX WARN: Code duplicated, block: B:155:0x0277  */
    /* JADX WARN: Code duplicated, block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:95:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0118  */
    /* JADX WARN: Code duplicated, block: B:98:0x011b  */
    public static final void q1ORKN(final String text, int i10, boolean z10, int i11, Drawable drawable, int i12, androidx.compose.ui.JQAVH jqavh, String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i13, final int i14) {
        int i15;
        int i16;
        int i17;
        boolean z11;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        Drawable drawable2;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        final androidx.compose.ui.JQAVH jqavh2;
        String str2;
        String strN84TFkA9;
        MY3jR mY3jROyaOvpOs;
        final String strRtsRj;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        int i31;
        androidx.compose.ui.JQAVH jqavhZDWsfFRp;
        boolean zMTWLV;
        Object objSgXstV;
        final int i32;
        final boolean z12;
        final String str3;
        final int i33;
        int i34;
        androidx.compose.ui.JQAVH jqavhZDWsfFRp2;
        boolean zMTWLV2;
        Object objSgXstV2;
        androidx.compose.ui.JQAVH jqavhZDWsfFRp3;
        boolean zMTWLV3;
        Object objSgXstV3;
        final int i35;
        final Drawable drawable3;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(text, "text");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2134265379);
        if ((i14 & 1) != 0) {
            i15 = i13 | 6;
        } else if ((i13 & 6) == 0) {
            i15 = (sFMiYaMK94T.mTWLV(text) ? 4 : 2) | i13;
        } else {
            i15 = i13;
        }
        int i36 = i14 & 2;
        if (i36 == 0) {
            if ((i13 & 48) == 0) {
                i16 = i10;
                i15 |= sFMiYaMK94T.n84TFkA9(i16) ? 32 : 16;
            }
            i17 = i14 & 4;
            if (i17 != 0) {
                if ((i13 & 384) == 0) {
                    z11 = z10;
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i18 = 256;
                    } else {
                        i18 = 128;
                    }
                    i15 |= i18;
                }
                i19 = i14 & 8;
                if (i19 != 0) {
                    if ((i13 & 3072) == 0) {
                        i20 = i11;
                        if (sFMiYaMK94T.n84TFkA9(i20)) {
                            i21 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                        } else {
                            i21 = RedirectTrail.MAX_SERIALIZED_LEN;
                        }
                        i15 |= i21;
                    }
                    i22 = i14 & 16;
                    if (i22 != 0) {
                        if ((i13 & 24576) == 0) {
                            drawable2 = drawable;
                            if (sFMiYaMK94T.aNB31q(drawable2)) {
                                i23 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                            } else {
                                i23 = 8192;
                            }
                            i15 |= i23;
                        }
                        i24 = i14 & 32;
                        if (i24 != 0) {
                            i15 |= 196608;
                        } else if ((i13 & 196608) == 0) {
                            if (sFMiYaMK94T.n84TFkA9(i12)) {
                                i25 = 131072;
                            } else {
                                i25 = 65536;
                            }
                            i15 |= i25;
                        }
                        i26 = i14 & 64;
                        if (i26 != 0) {
                            i15 |= 1572864;
                        } else if ((i13 & 1572864) == 0) {
                            if (sFMiYaMK94T.mTWLV(jqavh)) {
                                i27 = 1048576;
                            } else {
                                i27 = 524288;
                            }
                            i15 |= i27;
                        }
                        i28 = i14 & 128;
                        if (i28 != 0) {
                            if ((i13 & 12582912) == 0) {
                                if (sFMiYaMK94T.mTWLV(str)) {
                                    i29 = 8388608;
                                } else {
                                    i29 = 4194304;
                                }
                                i15 |= i29;
                            }
                            if ((i15 & 4793491) == 4793490 || !sFMiYaMK94T.aXYSYCVY()) {
                                if (i36 != 0) {
                                    i16 = 0;
                                }
                                if (i17 != 0) {
                                    z11 = false;
                                }
                                if (i19 != 0) {
                                    i20 = 0;
                                }
                                if (i22 != 0) {
                                    drawable2 = null;
                                }
                                if (i24 != 0) {
                                    i30 = 2;
                                } else {
                                    i30 = i12;
                                }
                                if (i26 != 0) {
                                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                } else {
                                    jqavh2 = jqavh;
                                }
                                if (i28 != 0) {
                                    str2 = null;
                                } else {
                                    str2 = str;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                                }
                                sMxPLer(text, i20);
                                strN84TFkA9 = n84TFkA9(text, i20);
                                mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                                strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                                if (i20 == 1) {
                                    sFMiYa2 = sFMiYaMK94T;
                                    i31 = i30;
                                    sFMiYa2.rJCQt16(1188369727);
                                    sFMiYa2.rJCQt16(-238755841);
                                    if (strRtsRj != null) {
                                        sFMiYa2.rJCQt16(-238753495);
                                        zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                        objSgXstV = sFMiYa2.sgXstV();
                                        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                                }
                                            };
                                            sFMiYa2.z3luKc(objSgXstV);
                                        }
                                        sFMiYa2.uYRSwDm();
                                        jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                                    } else {
                                        jqavhZDWsfFRp = jqavh2;
                                    }
                                    sFMiYa2.uYRSwDm();
                                    oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                                    sFMiYa2.uYRSwDm();
                                } else if (i20 != 2) {
                                    sFMiYaMK94T.rJCQt16(1189188406);
                                    sFMiYaMK94T.rJCQt16(-238727169);
                                    if (strRtsRj != null) {
                                        sFMiYaMK94T.rJCQt16(-238724823);
                                        zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                                        if (zMTWLV3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                                }
                                            };
                                            sFMiYaMK94T.z3luKc(objSgXstV3);
                                        }
                                        sFMiYaMK94T.uYRSwDm();
                                        jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                                    } else {
                                        jqavhZDWsfFRp3 = jqavh2;
                                    }
                                    sFMiYaMK94T.uYRSwDm();
                                    int i37 = i30;
                                    rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i37, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                                    i31 = i37;
                                    sFMiYa2 = sFMiYaMK94T;
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2 = sFMiYaMK94T;
                                    i31 = i30;
                                    sFMiYa2.rJCQt16(1188799015);
                                    sFMiYa2.rJCQt16(-238743233);
                                    if (strRtsRj != null) {
                                        sFMiYa2.rJCQt16(-238740887);
                                        zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                        objSgXstV2 = sFMiYa2.sgXstV();
                                        if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                                }
                                            };
                                            sFMiYa2.z3luKc(objSgXstV2);
                                        }
                                        sFMiYa2.uYRSwDm();
                                        i34 = 0;
                                        jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                                    } else {
                                        i34 = 0;
                                        jqavhZDWsfFRp2 = jqavh2;
                                    }
                                    sFMiYa2.uYRSwDm();
                                    zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                                    sFMiYa2.uYRSwDm();
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                i32 = i16;
                                z12 = z11;
                                str3 = str2;
                                i33 = i31;
                            } else {
                                sFMiYaMK94T.qLLw0g();
                                jqavh2 = jqavh;
                                sFMiYa2 = sFMiYaMK94T;
                                i32 = i16;
                                z12 = z11;
                                i33 = i12;
                                str3 = str;
                            }
                            i35 = i20;
                            drawable3 = drawable2;
                            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i15 |= 12582912;
                        if ((i15 & 4793491) == 4793490) {
                            if (i36 != 0) {
                                i16 = 0;
                            }
                            if (i17 != 0) {
                                z11 = false;
                            }
                            if (i19 != 0) {
                                i20 = 0;
                            }
                            if (i22 != 0) {
                                drawable2 = null;
                            }
                            if (i24 != 0) {
                                i30 = 2;
                            } else {
                                i30 = i12;
                            }
                            if (i26 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh2 = jqavh;
                            }
                            if (i28 != 0) {
                                str2 = null;
                            } else {
                                str2 = str;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                            }
                            sMxPLer(text, i20);
                            strN84TFkA9 = n84TFkA9(text, i20);
                            mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                            strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                            if (i20 == 1) {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188369727);
                                sFMiYa2.rJCQt16(-238755841);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238753495);
                                    zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV = sFMiYa2.sgXstV();
                                    if (zMTWLV) {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    } else {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                                } else {
                                    jqavhZDWsfFRp = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                                sFMiYa2.uYRSwDm();
                            } else if (i20 != 2) {
                                sFMiYaMK94T.rJCQt16(1189188406);
                                sFMiYaMK94T.rJCQt16(-238727169);
                                if (strRtsRj != null) {
                                    sFMiYaMK94T.rJCQt16(-238724823);
                                    zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                                    if (zMTWLV3) {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    } else {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    }
                                    sFMiYaMK94T.uYRSwDm();
                                    jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                                } else {
                                    jqavhZDWsfFRp3 = jqavh2;
                                }
                                sFMiYaMK94T.uYRSwDm();
                                int i38 = i30;
                                rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i38, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                                i31 = i38;
                                sFMiYa2 = sFMiYaMK94T;
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188799015);
                                sFMiYa2.rJCQt16(-238743233);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238740887);
                                    zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV2 = sFMiYa2.sgXstV();
                                    if (zMTWLV2) {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    } else {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                                } else {
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                                sFMiYa2.uYRSwDm();
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            i32 = i16;
                            z12 = z11;
                            str3 = str2;
                            i33 = i31;
                        } else {
                            if (i36 != 0) {
                                i16 = 0;
                            }
                            if (i17 != 0) {
                                z11 = false;
                            }
                            if (i19 != 0) {
                                i20 = 0;
                            }
                            if (i22 != 0) {
                                drawable2 = null;
                            }
                            if (i24 != 0) {
                                i30 = 2;
                            } else {
                                i30 = i12;
                            }
                            if (i26 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh2 = jqavh;
                            }
                            if (i28 != 0) {
                                str2 = null;
                            } else {
                                str2 = str;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                            }
                            sMxPLer(text, i20);
                            strN84TFkA9 = n84TFkA9(text, i20);
                            mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                            strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                            if (i20 == 1) {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188369727);
                                sFMiYa2.rJCQt16(-238755841);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238753495);
                                    zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV = sFMiYa2.sgXstV();
                                    if (zMTWLV) {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    } else {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                                } else {
                                    jqavhZDWsfFRp = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                                sFMiYa2.uYRSwDm();
                            } else if (i20 != 2) {
                                sFMiYaMK94T.rJCQt16(1189188406);
                                sFMiYaMK94T.rJCQt16(-238727169);
                                if (strRtsRj != null) {
                                    sFMiYaMK94T.rJCQt16(-238724823);
                                    zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                                    if (zMTWLV3) {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    } else {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    }
                                    sFMiYaMK94T.uYRSwDm();
                                    jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                                } else {
                                    jqavhZDWsfFRp3 = jqavh2;
                                }
                                sFMiYaMK94T.uYRSwDm();
                                int i39 = i30;
                                rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i39, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                                i31 = i39;
                                sFMiYa2 = sFMiYaMK94T;
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188799015);
                                sFMiYa2.rJCQt16(-238743233);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238740887);
                                    zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV2 = sFMiYa2.sgXstV();
                                    if (zMTWLV2) {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    } else {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                                } else {
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                                sFMiYa2.uYRSwDm();
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            i32 = i16;
                            z12 = z11;
                            str3 = str2;
                            i33 = i31;
                        }
                        i35 = i20;
                        drawable3 = drawable2;
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i15 |= 24576;
                    drawable2 = drawable;
                    i24 = i14 & 32;
                    if (i24 != 0) {
                        i15 |= 196608;
                    } else if ((i13 & 196608) == 0) {
                        if (sFMiYaMK94T.n84TFkA9(i12)) {
                            i25 = 131072;
                        } else {
                            i25 = 65536;
                        }
                        i15 |= i25;
                    }
                    i26 = i14 & 64;
                    if (i26 != 0) {
                        i15 |= 1572864;
                    } else if ((i13 & 1572864) == 0) {
                        if (sFMiYaMK94T.mTWLV(jqavh)) {
                            i27 = 1048576;
                        } else {
                            i27 = 524288;
                        }
                        i15 |= i27;
                    }
                    i28 = i14 & 128;
                    if (i28 != 0) {
                        if ((i13 & 12582912) == 0) {
                            if (sFMiYaMK94T.mTWLV(str)) {
                                i29 = 8388608;
                            } else {
                                i29 = 4194304;
                            }
                            i15 |= i29;
                        }
                        if ((i15 & 4793491) == 4793490) {
                            if (i36 != 0) {
                                i16 = 0;
                            }
                            if (i17 != 0) {
                                z11 = false;
                            }
                            if (i19 != 0) {
                                i20 = 0;
                            }
                            if (i22 != 0) {
                                drawable2 = null;
                            }
                            if (i24 != 0) {
                                i30 = 2;
                            } else {
                                i30 = i12;
                            }
                            if (i26 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh2 = jqavh;
                            }
                            if (i28 != 0) {
                                str2 = null;
                            } else {
                                str2 = str;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                            }
                            sMxPLer(text, i20);
                            strN84TFkA9 = n84TFkA9(text, i20);
                            mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                            strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                            if (i20 == 1) {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188369727);
                                sFMiYa2.rJCQt16(-238755841);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238753495);
                                    zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV = sFMiYa2.sgXstV();
                                    if (zMTWLV) {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    } else {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                                } else {
                                    jqavhZDWsfFRp = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                                sFMiYa2.uYRSwDm();
                            } else if (i20 != 2) {
                                sFMiYaMK94T.rJCQt16(1189188406);
                                sFMiYaMK94T.rJCQt16(-238727169);
                                if (strRtsRj != null) {
                                    sFMiYaMK94T.rJCQt16(-238724823);
                                    zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                                    if (zMTWLV3) {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    } else {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    }
                                    sFMiYaMK94T.uYRSwDm();
                                    jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                                } else {
                                    jqavhZDWsfFRp3 = jqavh2;
                                }
                                sFMiYaMK94T.uYRSwDm();
                                int i310 = i30;
                                rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i310, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                                i31 = i310;
                                sFMiYa2 = sFMiYaMK94T;
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188799015);
                                sFMiYa2.rJCQt16(-238743233);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238740887);
                                    zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV2 = sFMiYa2.sgXstV();
                                    if (zMTWLV2) {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    } else {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                                } else {
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                                sFMiYa2.uYRSwDm();
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            i32 = i16;
                            z12 = z11;
                            str3 = str2;
                            i33 = i31;
                        } else {
                            if (i36 != 0) {
                                i16 = 0;
                            }
                            if (i17 != 0) {
                                z11 = false;
                            }
                            if (i19 != 0) {
                                i20 = 0;
                            }
                            if (i22 != 0) {
                                drawable2 = null;
                            }
                            if (i24 != 0) {
                                i30 = 2;
                            } else {
                                i30 = i12;
                            }
                            if (i26 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh2 = jqavh;
                            }
                            if (i28 != 0) {
                                str2 = null;
                            } else {
                                str2 = str;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                            }
                            sMxPLer(text, i20);
                            strN84TFkA9 = n84TFkA9(text, i20);
                            mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                            strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                            if (i20 == 1) {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188369727);
                                sFMiYa2.rJCQt16(-238755841);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238753495);
                                    zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV = sFMiYa2.sgXstV();
                                    if (zMTWLV) {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    } else {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                                } else {
                                    jqavhZDWsfFRp = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                                sFMiYa2.uYRSwDm();
                            } else if (i20 != 2) {
                                sFMiYaMK94T.rJCQt16(1189188406);
                                sFMiYaMK94T.rJCQt16(-238727169);
                                if (strRtsRj != null) {
                                    sFMiYaMK94T.rJCQt16(-238724823);
                                    zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                                    if (zMTWLV3) {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    } else {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    }
                                    sFMiYaMK94T.uYRSwDm();
                                    jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                                } else {
                                    jqavhZDWsfFRp3 = jqavh2;
                                }
                                sFMiYaMK94T.uYRSwDm();
                                int i311 = i30;
                                rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i311, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                                i31 = i311;
                                sFMiYa2 = sFMiYaMK94T;
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188799015);
                                sFMiYa2.rJCQt16(-238743233);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238740887);
                                    zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV2 = sFMiYa2.sgXstV();
                                    if (zMTWLV2) {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    } else {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                                } else {
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                                sFMiYa2.uYRSwDm();
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            i32 = i16;
                            z12 = z11;
                            str3 = str2;
                            i33 = i31;
                        }
                        i35 = i20;
                        drawable3 = drawable2;
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i15 |= 12582912;
                    if ((i15 & 4793491) == 4793490) {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i312 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i312, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i312;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    } else {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i313 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i313, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i313;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    }
                    i35 = i20;
                    drawable3 = drawable2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 3072;
                i20 = i11;
                i22 = i14 & 16;
                if (i22 != 0) {
                    if ((i13 & 24576) == 0) {
                        drawable2 = drawable;
                        if (sFMiYaMK94T.aNB31q(drawable2)) {
                            i23 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i23 = 8192;
                        }
                        i15 |= i23;
                    }
                    i24 = i14 & 32;
                    if (i24 != 0) {
                        i15 |= 196608;
                    } else if ((i13 & 196608) == 0) {
                        if (sFMiYaMK94T.n84TFkA9(i12)) {
                            i25 = 131072;
                        } else {
                            i25 = 65536;
                        }
                        i15 |= i25;
                    }
                    i26 = i14 & 64;
                    if (i26 != 0) {
                        i15 |= 1572864;
                    } else if ((i13 & 1572864) == 0) {
                        if (sFMiYaMK94T.mTWLV(jqavh)) {
                            i27 = 1048576;
                        } else {
                            i27 = 524288;
                        }
                        i15 |= i27;
                    }
                    i28 = i14 & 128;
                    if (i28 != 0) {
                        if ((i13 & 12582912) == 0) {
                            if (sFMiYaMK94T.mTWLV(str)) {
                                i29 = 8388608;
                            } else {
                                i29 = 4194304;
                            }
                            i15 |= i29;
                        }
                        if ((i15 & 4793491) == 4793490) {
                            if (i36 != 0) {
                                i16 = 0;
                            }
                            if (i17 != 0) {
                                z11 = false;
                            }
                            if (i19 != 0) {
                                i20 = 0;
                            }
                            if (i22 != 0) {
                                drawable2 = null;
                            }
                            if (i24 != 0) {
                                i30 = 2;
                            } else {
                                i30 = i12;
                            }
                            if (i26 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh2 = jqavh;
                            }
                            if (i28 != 0) {
                                str2 = null;
                            } else {
                                str2 = str;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                            }
                            sMxPLer(text, i20);
                            strN84TFkA9 = n84TFkA9(text, i20);
                            mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                            strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                            if (i20 == 1) {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188369727);
                                sFMiYa2.rJCQt16(-238755841);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238753495);
                                    zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV = sFMiYa2.sgXstV();
                                    if (zMTWLV) {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    } else {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                                } else {
                                    jqavhZDWsfFRp = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                                sFMiYa2.uYRSwDm();
                            } else if (i20 != 2) {
                                sFMiYaMK94T.rJCQt16(1189188406);
                                sFMiYaMK94T.rJCQt16(-238727169);
                                if (strRtsRj != null) {
                                    sFMiYaMK94T.rJCQt16(-238724823);
                                    zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                                    if (zMTWLV3) {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    } else {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    }
                                    sFMiYaMK94T.uYRSwDm();
                                    jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                                } else {
                                    jqavhZDWsfFRp3 = jqavh2;
                                }
                                sFMiYaMK94T.uYRSwDm();
                                int i314 = i30;
                                rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i314, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                                i31 = i314;
                                sFMiYa2 = sFMiYaMK94T;
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188799015);
                                sFMiYa2.rJCQt16(-238743233);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238740887);
                                    zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV2 = sFMiYa2.sgXstV();
                                    if (zMTWLV2) {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    } else {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                                } else {
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                                sFMiYa2.uYRSwDm();
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            i32 = i16;
                            z12 = z11;
                            str3 = str2;
                            i33 = i31;
                        } else {
                            if (i36 != 0) {
                                i16 = 0;
                            }
                            if (i17 != 0) {
                                z11 = false;
                            }
                            if (i19 != 0) {
                                i20 = 0;
                            }
                            if (i22 != 0) {
                                drawable2 = null;
                            }
                            if (i24 != 0) {
                                i30 = 2;
                            } else {
                                i30 = i12;
                            }
                            if (i26 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh2 = jqavh;
                            }
                            if (i28 != 0) {
                                str2 = null;
                            } else {
                                str2 = str;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                            }
                            sMxPLer(text, i20);
                            strN84TFkA9 = n84TFkA9(text, i20);
                            mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                            strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                            if (i20 == 1) {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188369727);
                                sFMiYa2.rJCQt16(-238755841);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238753495);
                                    zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV = sFMiYa2.sgXstV();
                                    if (zMTWLV) {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    } else {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                                } else {
                                    jqavhZDWsfFRp = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                                sFMiYa2.uYRSwDm();
                            } else if (i20 != 2) {
                                sFMiYaMK94T.rJCQt16(1189188406);
                                sFMiYaMK94T.rJCQt16(-238727169);
                                if (strRtsRj != null) {
                                    sFMiYaMK94T.rJCQt16(-238724823);
                                    zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                                    if (zMTWLV3) {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    } else {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    }
                                    sFMiYaMK94T.uYRSwDm();
                                    jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                                } else {
                                    jqavhZDWsfFRp3 = jqavh2;
                                }
                                sFMiYaMK94T.uYRSwDm();
                                int i315 = i30;
                                rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i315, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                                i31 = i315;
                                sFMiYa2 = sFMiYaMK94T;
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188799015);
                                sFMiYa2.rJCQt16(-238743233);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238740887);
                                    zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV2 = sFMiYa2.sgXstV();
                                    if (zMTWLV2) {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    } else {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                                } else {
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                                sFMiYa2.uYRSwDm();
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            i32 = i16;
                            z12 = z11;
                            str3 = str2;
                            i33 = i31;
                        }
                        i35 = i20;
                        drawable3 = drawable2;
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i15 |= 12582912;
                    if ((i15 & 4793491) == 4793490) {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i316 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i316, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i316;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    } else {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i317 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i317, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i317;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    }
                    i35 = i20;
                    drawable3 = drawable2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 24576;
                drawable2 = drawable;
                i24 = i14 & 32;
                if (i24 != 0) {
                    i15 |= 196608;
                } else if ((i13 & 196608) == 0) {
                    if (sFMiYaMK94T.n84TFkA9(i12)) {
                        i25 = 131072;
                    } else {
                        i25 = 65536;
                    }
                    i15 |= i25;
                }
                i26 = i14 & 64;
                if (i26 != 0) {
                    i15 |= 1572864;
                } else if ((i13 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(jqavh)) {
                        i27 = 1048576;
                    } else {
                        i27 = 524288;
                    }
                    i15 |= i27;
                }
                i28 = i14 & 128;
                if (i28 != 0) {
                    if ((i13 & 12582912) == 0) {
                        if (sFMiYaMK94T.mTWLV(str)) {
                            i29 = 8388608;
                        } else {
                            i29 = 4194304;
                        }
                        i15 |= i29;
                    }
                    if ((i15 & 4793491) == 4793490) {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i318 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i318, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i318;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    } else {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i319 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i319, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i319;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    }
                    i35 = i20;
                    drawable3 = drawable2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 12582912;
                if ((i15 & 4793491) == 4793490) {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i3110 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3110, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i3110;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                } else {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i3111 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3111, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i3111;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                }
                i35 = i20;
                drawable3 = drawable2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 384;
            z11 = z10;
            i19 = i14 & 8;
            if (i19 != 0) {
                if ((i13 & 3072) == 0) {
                    i20 = i11;
                    if (sFMiYaMK94T.n84TFkA9(i20)) {
                        i21 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i21 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i15 |= i21;
                }
                i22 = i14 & 16;
                if (i22 != 0) {
                    if ((i13 & 24576) == 0) {
                        drawable2 = drawable;
                        if (sFMiYaMK94T.aNB31q(drawable2)) {
                            i23 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i23 = 8192;
                        }
                        i15 |= i23;
                    }
                    i24 = i14 & 32;
                    if (i24 != 0) {
                        i15 |= 196608;
                    } else if ((i13 & 196608) == 0) {
                        if (sFMiYaMK94T.n84TFkA9(i12)) {
                            i25 = 131072;
                        } else {
                            i25 = 65536;
                        }
                        i15 |= i25;
                    }
                    i26 = i14 & 64;
                    if (i26 != 0) {
                        i15 |= 1572864;
                    } else if ((i13 & 1572864) == 0) {
                        if (sFMiYaMK94T.mTWLV(jqavh)) {
                            i27 = 1048576;
                        } else {
                            i27 = 524288;
                        }
                        i15 |= i27;
                    }
                    i28 = i14 & 128;
                    if (i28 != 0) {
                        if ((i13 & 12582912) == 0) {
                            if (sFMiYaMK94T.mTWLV(str)) {
                                i29 = 8388608;
                            } else {
                                i29 = 4194304;
                            }
                            i15 |= i29;
                        }
                        if ((i15 & 4793491) == 4793490) {
                            if (i36 != 0) {
                                i16 = 0;
                            }
                            if (i17 != 0) {
                                z11 = false;
                            }
                            if (i19 != 0) {
                                i20 = 0;
                            }
                            if (i22 != 0) {
                                drawable2 = null;
                            }
                            if (i24 != 0) {
                                i30 = 2;
                            } else {
                                i30 = i12;
                            }
                            if (i26 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh2 = jqavh;
                            }
                            if (i28 != 0) {
                                str2 = null;
                            } else {
                                str2 = str;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                            }
                            sMxPLer(text, i20);
                            strN84TFkA9 = n84TFkA9(text, i20);
                            mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                            strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                            if (i20 == 1) {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188369727);
                                sFMiYa2.rJCQt16(-238755841);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238753495);
                                    zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV = sFMiYa2.sgXstV();
                                    if (zMTWLV) {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    } else {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                                } else {
                                    jqavhZDWsfFRp = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                                sFMiYa2.uYRSwDm();
                            } else if (i20 != 2) {
                                sFMiYaMK94T.rJCQt16(1189188406);
                                sFMiYaMK94T.rJCQt16(-238727169);
                                if (strRtsRj != null) {
                                    sFMiYaMK94T.rJCQt16(-238724823);
                                    zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                                    if (zMTWLV3) {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    } else {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    }
                                    sFMiYaMK94T.uYRSwDm();
                                    jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                                } else {
                                    jqavhZDWsfFRp3 = jqavh2;
                                }
                                sFMiYaMK94T.uYRSwDm();
                                int i3112 = i30;
                                rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3112, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                                i31 = i3112;
                                sFMiYa2 = sFMiYaMK94T;
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188799015);
                                sFMiYa2.rJCQt16(-238743233);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238740887);
                                    zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV2 = sFMiYa2.sgXstV();
                                    if (zMTWLV2) {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    } else {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                                } else {
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                                sFMiYa2.uYRSwDm();
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            i32 = i16;
                            z12 = z11;
                            str3 = str2;
                            i33 = i31;
                        } else {
                            if (i36 != 0) {
                                i16 = 0;
                            }
                            if (i17 != 0) {
                                z11 = false;
                            }
                            if (i19 != 0) {
                                i20 = 0;
                            }
                            if (i22 != 0) {
                                drawable2 = null;
                            }
                            if (i24 != 0) {
                                i30 = 2;
                            } else {
                                i30 = i12;
                            }
                            if (i26 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh2 = jqavh;
                            }
                            if (i28 != 0) {
                                str2 = null;
                            } else {
                                str2 = str;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                            }
                            sMxPLer(text, i20);
                            strN84TFkA9 = n84TFkA9(text, i20);
                            mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                            strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                            if (i20 == 1) {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188369727);
                                sFMiYa2.rJCQt16(-238755841);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238753495);
                                    zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV = sFMiYa2.sgXstV();
                                    if (zMTWLV) {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    } else {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                                } else {
                                    jqavhZDWsfFRp = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                                sFMiYa2.uYRSwDm();
                            } else if (i20 != 2) {
                                sFMiYaMK94T.rJCQt16(1189188406);
                                sFMiYaMK94T.rJCQt16(-238727169);
                                if (strRtsRj != null) {
                                    sFMiYaMK94T.rJCQt16(-238724823);
                                    zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                                    if (zMTWLV3) {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    } else {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    }
                                    sFMiYaMK94T.uYRSwDm();
                                    jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                                } else {
                                    jqavhZDWsfFRp3 = jqavh2;
                                }
                                sFMiYaMK94T.uYRSwDm();
                                int i3113 = i30;
                                rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3113, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                                i31 = i3113;
                                sFMiYa2 = sFMiYaMK94T;
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188799015);
                                sFMiYa2.rJCQt16(-238743233);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238740887);
                                    zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV2 = sFMiYa2.sgXstV();
                                    if (zMTWLV2) {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    } else {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                                } else {
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                                sFMiYa2.uYRSwDm();
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            i32 = i16;
                            z12 = z11;
                            str3 = str2;
                            i33 = i31;
                        }
                        i35 = i20;
                        drawable3 = drawable2;
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i15 |= 12582912;
                    if ((i15 & 4793491) == 4793490) {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i3114 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3114, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i3114;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    } else {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i3115 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3115, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i3115;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    }
                    i35 = i20;
                    drawable3 = drawable2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 24576;
                drawable2 = drawable;
                i24 = i14 & 32;
                if (i24 != 0) {
                    i15 |= 196608;
                } else if ((i13 & 196608) == 0) {
                    if (sFMiYaMK94T.n84TFkA9(i12)) {
                        i25 = 131072;
                    } else {
                        i25 = 65536;
                    }
                    i15 |= i25;
                }
                i26 = i14 & 64;
                if (i26 != 0) {
                    i15 |= 1572864;
                } else if ((i13 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(jqavh)) {
                        i27 = 1048576;
                    } else {
                        i27 = 524288;
                    }
                    i15 |= i27;
                }
                i28 = i14 & 128;
                if (i28 != 0) {
                    if ((i13 & 12582912) == 0) {
                        if (sFMiYaMK94T.mTWLV(str)) {
                            i29 = 8388608;
                        } else {
                            i29 = 4194304;
                        }
                        i15 |= i29;
                    }
                    if ((i15 & 4793491) == 4793490) {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i3116 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3116, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i3116;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    } else {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i3117 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3117, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i3117;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    }
                    i35 = i20;
                    drawable3 = drawable2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 12582912;
                if ((i15 & 4793491) == 4793490) {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i3118 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3118, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i3118;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                } else {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i3119 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3119, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i3119;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                }
                i35 = i20;
                drawable3 = drawable2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 3072;
            i20 = i11;
            i22 = i14 & 16;
            if (i22 != 0) {
                if ((i13 & 24576) == 0) {
                    drawable2 = drawable;
                    if (sFMiYaMK94T.aNB31q(drawable2)) {
                        i23 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i23 = 8192;
                    }
                    i15 |= i23;
                }
                i24 = i14 & 32;
                if (i24 != 0) {
                    i15 |= 196608;
                } else if ((i13 & 196608) == 0) {
                    if (sFMiYaMK94T.n84TFkA9(i12)) {
                        i25 = 131072;
                    } else {
                        i25 = 65536;
                    }
                    i15 |= i25;
                }
                i26 = i14 & 64;
                if (i26 != 0) {
                    i15 |= 1572864;
                } else if ((i13 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(jqavh)) {
                        i27 = 1048576;
                    } else {
                        i27 = 524288;
                    }
                    i15 |= i27;
                }
                i28 = i14 & 128;
                if (i28 != 0) {
                    if ((i13 & 12582912) == 0) {
                        if (sFMiYaMK94T.mTWLV(str)) {
                            i29 = 8388608;
                        } else {
                            i29 = 4194304;
                        }
                        i15 |= i29;
                    }
                    if ((i15 & 4793491) == 4793490) {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i31110 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31110, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i31110;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    } else {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i31111 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31111, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i31111;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    }
                    i35 = i20;
                    drawable3 = drawable2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 12582912;
                if ((i15 & 4793491) == 4793490) {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i31112 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31112, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i31112;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                } else {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i31113 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31113, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i31113;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                }
                i35 = i20;
                drawable3 = drawable2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 24576;
            drawable2 = drawable;
            i24 = i14 & 32;
            if (i24 != 0) {
                i15 |= 196608;
            } else if ((i13 & 196608) == 0) {
                if (sFMiYaMK94T.n84TFkA9(i12)) {
                    i25 = 131072;
                } else {
                    i25 = 65536;
                }
                i15 |= i25;
            }
            i26 = i14 & 64;
            if (i26 != 0) {
                i15 |= 1572864;
            } else if ((i13 & 1572864) == 0) {
                if (sFMiYaMK94T.mTWLV(jqavh)) {
                    i27 = 1048576;
                } else {
                    i27 = 524288;
                }
                i15 |= i27;
            }
            i28 = i14 & 128;
            if (i28 != 0) {
                if ((i13 & 12582912) == 0) {
                    if (sFMiYaMK94T.mTWLV(str)) {
                        i29 = 8388608;
                    } else {
                        i29 = 4194304;
                    }
                    i15 |= i29;
                }
                if ((i15 & 4793491) == 4793490) {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i31114 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31114, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i31114;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                } else {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i31115 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31115, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i31115;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                }
                i35 = i20;
                drawable3 = drawable2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 12582912;
            if ((i15 & 4793491) == 4793490) {
                if (i36 != 0) {
                    i16 = 0;
                }
                if (i17 != 0) {
                    z11 = false;
                }
                if (i19 != 0) {
                    i20 = 0;
                }
                if (i22 != 0) {
                    drawable2 = null;
                }
                if (i24 != 0) {
                    i30 = 2;
                } else {
                    i30 = i12;
                }
                if (i26 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i28 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                }
                sMxPLer(text, i20);
                strN84TFkA9 = n84TFkA9(text, i20);
                mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                if (i20 == 1) {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188369727);
                    sFMiYa2.rJCQt16(-238755841);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238753495);
                        zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV = sFMiYa2.sgXstV();
                        if (zMTWLV) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        }
                        sFMiYa2.uYRSwDm();
                        jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                    } else {
                        jqavhZDWsfFRp = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                    sFMiYa2.uYRSwDm();
                } else if (i20 != 2) {
                    sFMiYaMK94T.rJCQt16(1189188406);
                    sFMiYaMK94T.rJCQt16(-238727169);
                    if (strRtsRj != null) {
                        sFMiYaMK94T.rJCQt16(-238724823);
                        zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV3) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                    } else {
                        jqavhZDWsfFRp3 = jqavh2;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i31116 = i30;
                    rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31116, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                    i31 = i31116;
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188799015);
                    sFMiYa2.rJCQt16(-238743233);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238740887);
                        zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV2 = sFMiYa2.sgXstV();
                        if (zMTWLV2) {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        sFMiYa2.uYRSwDm();
                        i34 = 0;
                        jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                    } else {
                        i34 = 0;
                        jqavhZDWsfFRp2 = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                    sFMiYa2.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i32 = i16;
                z12 = z11;
                str3 = str2;
                i33 = i31;
            } else {
                if (i36 != 0) {
                    i16 = 0;
                }
                if (i17 != 0) {
                    z11 = false;
                }
                if (i19 != 0) {
                    i20 = 0;
                }
                if (i22 != 0) {
                    drawable2 = null;
                }
                if (i24 != 0) {
                    i30 = 2;
                } else {
                    i30 = i12;
                }
                if (i26 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i28 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                }
                sMxPLer(text, i20);
                strN84TFkA9 = n84TFkA9(text, i20);
                mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                if (i20 == 1) {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188369727);
                    sFMiYa2.rJCQt16(-238755841);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238753495);
                        zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV = sFMiYa2.sgXstV();
                        if (zMTWLV) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        }
                        sFMiYa2.uYRSwDm();
                        jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                    } else {
                        jqavhZDWsfFRp = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                    sFMiYa2.uYRSwDm();
                } else if (i20 != 2) {
                    sFMiYaMK94T.rJCQt16(1189188406);
                    sFMiYaMK94T.rJCQt16(-238727169);
                    if (strRtsRj != null) {
                        sFMiYaMK94T.rJCQt16(-238724823);
                        zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV3) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                    } else {
                        jqavhZDWsfFRp3 = jqavh2;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i31117 = i30;
                    rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31117, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                    i31 = i31117;
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188799015);
                    sFMiYa2.rJCQt16(-238743233);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238740887);
                        zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV2 = sFMiYa2.sgXstV();
                        if (zMTWLV2) {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        sFMiYa2.uYRSwDm();
                        i34 = 0;
                        jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                    } else {
                        i34 = 0;
                        jqavhZDWsfFRp2 = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                    sFMiYa2.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i32 = i16;
                z12 = z11;
                str3 = str2;
                i33 = i31;
            }
            i35 = i20;
            drawable3 = drawable2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i15 |= 48;
        i16 = i10;
        i17 = i14 & 4;
        if (i17 != 0) {
            if ((i13 & 384) == 0) {
                z11 = z10;
                if (sFMiYaMK94T.rtsRj(z11)) {
                    i18 = 256;
                } else {
                    i18 = 128;
                }
                i15 |= i18;
            }
            i19 = i14 & 8;
            if (i19 != 0) {
                if ((i13 & 3072) == 0) {
                    i20 = i11;
                    if (sFMiYaMK94T.n84TFkA9(i20)) {
                        i21 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i21 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i15 |= i21;
                }
                i22 = i14 & 16;
                if (i22 != 0) {
                    if ((i13 & 24576) == 0) {
                        drawable2 = drawable;
                        if (sFMiYaMK94T.aNB31q(drawable2)) {
                            i23 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i23 = 8192;
                        }
                        i15 |= i23;
                    }
                    i24 = i14 & 32;
                    if (i24 != 0) {
                        i15 |= 196608;
                    } else if ((i13 & 196608) == 0) {
                        if (sFMiYaMK94T.n84TFkA9(i12)) {
                            i25 = 131072;
                        } else {
                            i25 = 65536;
                        }
                        i15 |= i25;
                    }
                    i26 = i14 & 64;
                    if (i26 != 0) {
                        i15 |= 1572864;
                    } else if ((i13 & 1572864) == 0) {
                        if (sFMiYaMK94T.mTWLV(jqavh)) {
                            i27 = 1048576;
                        } else {
                            i27 = 524288;
                        }
                        i15 |= i27;
                    }
                    i28 = i14 & 128;
                    if (i28 != 0) {
                        if ((i13 & 12582912) == 0) {
                            if (sFMiYaMK94T.mTWLV(str)) {
                                i29 = 8388608;
                            } else {
                                i29 = 4194304;
                            }
                            i15 |= i29;
                        }
                        if ((i15 & 4793491) == 4793490) {
                            if (i36 != 0) {
                                i16 = 0;
                            }
                            if (i17 != 0) {
                                z11 = false;
                            }
                            if (i19 != 0) {
                                i20 = 0;
                            }
                            if (i22 != 0) {
                                drawable2 = null;
                            }
                            if (i24 != 0) {
                                i30 = 2;
                            } else {
                                i30 = i12;
                            }
                            if (i26 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh2 = jqavh;
                            }
                            if (i28 != 0) {
                                str2 = null;
                            } else {
                                str2 = str;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                            }
                            sMxPLer(text, i20);
                            strN84TFkA9 = n84TFkA9(text, i20);
                            mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                            strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                            if (i20 == 1) {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188369727);
                                sFMiYa2.rJCQt16(-238755841);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238753495);
                                    zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV = sFMiYa2.sgXstV();
                                    if (zMTWLV) {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    } else {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                                } else {
                                    jqavhZDWsfFRp = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                                sFMiYa2.uYRSwDm();
                            } else if (i20 != 2) {
                                sFMiYaMK94T.rJCQt16(1189188406);
                                sFMiYaMK94T.rJCQt16(-238727169);
                                if (strRtsRj != null) {
                                    sFMiYaMK94T.rJCQt16(-238724823);
                                    zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                                    if (zMTWLV3) {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    } else {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    }
                                    sFMiYaMK94T.uYRSwDm();
                                    jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                                } else {
                                    jqavhZDWsfFRp3 = jqavh2;
                                }
                                sFMiYaMK94T.uYRSwDm();
                                int i31118 = i30;
                                rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31118, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                                i31 = i31118;
                                sFMiYa2 = sFMiYaMK94T;
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188799015);
                                sFMiYa2.rJCQt16(-238743233);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238740887);
                                    zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV2 = sFMiYa2.sgXstV();
                                    if (zMTWLV2) {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    } else {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                                } else {
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                                sFMiYa2.uYRSwDm();
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            i32 = i16;
                            z12 = z11;
                            str3 = str2;
                            i33 = i31;
                        } else {
                            if (i36 != 0) {
                                i16 = 0;
                            }
                            if (i17 != 0) {
                                z11 = false;
                            }
                            if (i19 != 0) {
                                i20 = 0;
                            }
                            if (i22 != 0) {
                                drawable2 = null;
                            }
                            if (i24 != 0) {
                                i30 = 2;
                            } else {
                                i30 = i12;
                            }
                            if (i26 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh2 = jqavh;
                            }
                            if (i28 != 0) {
                                str2 = null;
                            } else {
                                str2 = str;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                            }
                            sMxPLer(text, i20);
                            strN84TFkA9 = n84TFkA9(text, i20);
                            mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                            strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                            if (i20 == 1) {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188369727);
                                sFMiYa2.rJCQt16(-238755841);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238753495);
                                    zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV = sFMiYa2.sgXstV();
                                    if (zMTWLV) {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    } else {
                                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                                } else {
                                    jqavhZDWsfFRp = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                                sFMiYa2.uYRSwDm();
                            } else if (i20 != 2) {
                                sFMiYaMK94T.rJCQt16(1189188406);
                                sFMiYaMK94T.rJCQt16(-238727169);
                                if (strRtsRj != null) {
                                    sFMiYaMK94T.rJCQt16(-238724823);
                                    zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                                    if (zMTWLV3) {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    } else {
                                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV3);
                                    }
                                    sFMiYaMK94T.uYRSwDm();
                                    jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                                } else {
                                    jqavhZDWsfFRp3 = jqavh2;
                                }
                                sFMiYaMK94T.uYRSwDm();
                                int i31119 = i30;
                                rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31119, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                                i31 = i31119;
                                sFMiYa2 = sFMiYaMK94T;
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2 = sFMiYaMK94T;
                                i31 = i30;
                                sFMiYa2.rJCQt16(1188799015);
                                sFMiYa2.rJCQt16(-238743233);
                                if (strRtsRj != null) {
                                    sFMiYa2.rJCQt16(-238740887);
                                    zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                    objSgXstV2 = sFMiYa2.sgXstV();
                                    if (zMTWLV2) {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    } else {
                                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV2);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                                } else {
                                    i34 = 0;
                                    jqavhZDWsfFRp2 = jqavh2;
                                }
                                sFMiYa2.uYRSwDm();
                                zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                                sFMiYa2.uYRSwDm();
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            i32 = i16;
                            z12 = z11;
                            str3 = str2;
                            i33 = i31;
                        }
                        i35 = i20;
                        drawable3 = drawable2;
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i15 |= 12582912;
                    if ((i15 & 4793491) == 4793490) {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i311110 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i311110, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i311110;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    } else {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i311111 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i311111, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i311111;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    }
                    i35 = i20;
                    drawable3 = drawable2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 24576;
                drawable2 = drawable;
                i24 = i14 & 32;
                if (i24 != 0) {
                    i15 |= 196608;
                } else if ((i13 & 196608) == 0) {
                    if (sFMiYaMK94T.n84TFkA9(i12)) {
                        i25 = 131072;
                    } else {
                        i25 = 65536;
                    }
                    i15 |= i25;
                }
                i26 = i14 & 64;
                if (i26 != 0) {
                    i15 |= 1572864;
                } else if ((i13 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(jqavh)) {
                        i27 = 1048576;
                    } else {
                        i27 = 524288;
                    }
                    i15 |= i27;
                }
                i28 = i14 & 128;
                if (i28 != 0) {
                    if ((i13 & 12582912) == 0) {
                        if (sFMiYaMK94T.mTWLV(str)) {
                            i29 = 8388608;
                        } else {
                            i29 = 4194304;
                        }
                        i15 |= i29;
                    }
                    if ((i15 & 4793491) == 4793490) {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i311112 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i311112, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i311112;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    } else {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i311113 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i311113, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i311113;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    }
                    i35 = i20;
                    drawable3 = drawable2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 12582912;
                if ((i15 & 4793491) == 4793490) {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i311114 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i311114, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i311114;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                } else {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i311115 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i311115, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i311115;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                }
                i35 = i20;
                drawable3 = drawable2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 3072;
            i20 = i11;
            i22 = i14 & 16;
            if (i22 != 0) {
                if ((i13 & 24576) == 0) {
                    drawable2 = drawable;
                    if (sFMiYaMK94T.aNB31q(drawable2)) {
                        i23 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i23 = 8192;
                    }
                    i15 |= i23;
                }
                i24 = i14 & 32;
                if (i24 != 0) {
                    i15 |= 196608;
                } else if ((i13 & 196608) == 0) {
                    if (sFMiYaMK94T.n84TFkA9(i12)) {
                        i25 = 131072;
                    } else {
                        i25 = 65536;
                    }
                    i15 |= i25;
                }
                i26 = i14 & 64;
                if (i26 != 0) {
                    i15 |= 1572864;
                } else if ((i13 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(jqavh)) {
                        i27 = 1048576;
                    } else {
                        i27 = 524288;
                    }
                    i15 |= i27;
                }
                i28 = i14 & 128;
                if (i28 != 0) {
                    if ((i13 & 12582912) == 0) {
                        if (sFMiYaMK94T.mTWLV(str)) {
                            i29 = 8388608;
                        } else {
                            i29 = 4194304;
                        }
                        i15 |= i29;
                    }
                    if ((i15 & 4793491) == 4793490) {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i311116 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i311116, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i311116;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    } else {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i311117 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i311117, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i311117;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    }
                    i35 = i20;
                    drawable3 = drawable2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 12582912;
                if ((i15 & 4793491) == 4793490) {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i311118 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i311118, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i311118;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                } else {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i311119 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i311119, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i311119;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                }
                i35 = i20;
                drawable3 = drawable2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 24576;
            drawable2 = drawable;
            i24 = i14 & 32;
            if (i24 != 0) {
                i15 |= 196608;
            } else if ((i13 & 196608) == 0) {
                if (sFMiYaMK94T.n84TFkA9(i12)) {
                    i25 = 131072;
                } else {
                    i25 = 65536;
                }
                i15 |= i25;
            }
            i26 = i14 & 64;
            if (i26 != 0) {
                i15 |= 1572864;
            } else if ((i13 & 1572864) == 0) {
                if (sFMiYaMK94T.mTWLV(jqavh)) {
                    i27 = 1048576;
                } else {
                    i27 = 524288;
                }
                i15 |= i27;
            }
            i28 = i14 & 128;
            if (i28 != 0) {
                if ((i13 & 12582912) == 0) {
                    if (sFMiYaMK94T.mTWLV(str)) {
                        i29 = 8388608;
                    } else {
                        i29 = 4194304;
                    }
                    i15 |= i29;
                }
                if ((i15 & 4793491) == 4793490) {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i3111110 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3111110, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i3111110;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                } else {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i3111111 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3111111, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i3111111;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                }
                i35 = i20;
                drawable3 = drawable2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 12582912;
            if ((i15 & 4793491) == 4793490) {
                if (i36 != 0) {
                    i16 = 0;
                }
                if (i17 != 0) {
                    z11 = false;
                }
                if (i19 != 0) {
                    i20 = 0;
                }
                if (i22 != 0) {
                    drawable2 = null;
                }
                if (i24 != 0) {
                    i30 = 2;
                } else {
                    i30 = i12;
                }
                if (i26 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i28 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                }
                sMxPLer(text, i20);
                strN84TFkA9 = n84TFkA9(text, i20);
                mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                if (i20 == 1) {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188369727);
                    sFMiYa2.rJCQt16(-238755841);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238753495);
                        zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV = sFMiYa2.sgXstV();
                        if (zMTWLV) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        }
                        sFMiYa2.uYRSwDm();
                        jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                    } else {
                        jqavhZDWsfFRp = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                    sFMiYa2.uYRSwDm();
                } else if (i20 != 2) {
                    sFMiYaMK94T.rJCQt16(1189188406);
                    sFMiYaMK94T.rJCQt16(-238727169);
                    if (strRtsRj != null) {
                        sFMiYaMK94T.rJCQt16(-238724823);
                        zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV3) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                    } else {
                        jqavhZDWsfFRp3 = jqavh2;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i3111112 = i30;
                    rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3111112, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                    i31 = i3111112;
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188799015);
                    sFMiYa2.rJCQt16(-238743233);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238740887);
                        zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV2 = sFMiYa2.sgXstV();
                        if (zMTWLV2) {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        sFMiYa2.uYRSwDm();
                        i34 = 0;
                        jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                    } else {
                        i34 = 0;
                        jqavhZDWsfFRp2 = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                    sFMiYa2.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i32 = i16;
                z12 = z11;
                str3 = str2;
                i33 = i31;
            } else {
                if (i36 != 0) {
                    i16 = 0;
                }
                if (i17 != 0) {
                    z11 = false;
                }
                if (i19 != 0) {
                    i20 = 0;
                }
                if (i22 != 0) {
                    drawable2 = null;
                }
                if (i24 != 0) {
                    i30 = 2;
                } else {
                    i30 = i12;
                }
                if (i26 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i28 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                }
                sMxPLer(text, i20);
                strN84TFkA9 = n84TFkA9(text, i20);
                mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                if (i20 == 1) {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188369727);
                    sFMiYa2.rJCQt16(-238755841);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238753495);
                        zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV = sFMiYa2.sgXstV();
                        if (zMTWLV) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        }
                        sFMiYa2.uYRSwDm();
                        jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                    } else {
                        jqavhZDWsfFRp = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                    sFMiYa2.uYRSwDm();
                } else if (i20 != 2) {
                    sFMiYaMK94T.rJCQt16(1189188406);
                    sFMiYaMK94T.rJCQt16(-238727169);
                    if (strRtsRj != null) {
                        sFMiYaMK94T.rJCQt16(-238724823);
                        zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV3) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                    } else {
                        jqavhZDWsfFRp3 = jqavh2;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i3111113 = i30;
                    rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3111113, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                    i31 = i3111113;
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188799015);
                    sFMiYa2.rJCQt16(-238743233);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238740887);
                        zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV2 = sFMiYa2.sgXstV();
                        if (zMTWLV2) {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        sFMiYa2.uYRSwDm();
                        i34 = 0;
                        jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                    } else {
                        i34 = 0;
                        jqavhZDWsfFRp2 = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                    sFMiYa2.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i32 = i16;
                z12 = z11;
                str3 = str2;
                i33 = i31;
            }
            i35 = i20;
            drawable3 = drawable2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i15 |= 384;
        z11 = z10;
        i19 = i14 & 8;
        if (i19 != 0) {
            if ((i13 & 3072) == 0) {
                i20 = i11;
                if (sFMiYaMK94T.n84TFkA9(i20)) {
                    i21 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i21 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i15 |= i21;
            }
            i22 = i14 & 16;
            if (i22 != 0) {
                if ((i13 & 24576) == 0) {
                    drawable2 = drawable;
                    if (sFMiYaMK94T.aNB31q(drawable2)) {
                        i23 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i23 = 8192;
                    }
                    i15 |= i23;
                }
                i24 = i14 & 32;
                if (i24 != 0) {
                    i15 |= 196608;
                } else if ((i13 & 196608) == 0) {
                    if (sFMiYaMK94T.n84TFkA9(i12)) {
                        i25 = 131072;
                    } else {
                        i25 = 65536;
                    }
                    i15 |= i25;
                }
                i26 = i14 & 64;
                if (i26 != 0) {
                    i15 |= 1572864;
                } else if ((i13 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(jqavh)) {
                        i27 = 1048576;
                    } else {
                        i27 = 524288;
                    }
                    i15 |= i27;
                }
                i28 = i14 & 128;
                if (i28 != 0) {
                    if ((i13 & 12582912) == 0) {
                        if (sFMiYaMK94T.mTWLV(str)) {
                            i29 = 8388608;
                        } else {
                            i29 = 4194304;
                        }
                        i15 |= i29;
                    }
                    if ((i15 & 4793491) == 4793490) {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i3111114 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3111114, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i3111114;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    } else {
                        if (i36 != 0) {
                            i16 = 0;
                        }
                        if (i17 != 0) {
                            z11 = false;
                        }
                        if (i19 != 0) {
                            i20 = 0;
                        }
                        if (i22 != 0) {
                            drawable2 = null;
                        }
                        if (i24 != 0) {
                            i30 = 2;
                        } else {
                            i30 = i12;
                        }
                        if (i26 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i28 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                        }
                        sMxPLer(text, i20);
                        strN84TFkA9 = n84TFkA9(text, i20);
                        mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                        strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                        if (i20 == 1) {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188369727);
                            sFMiYa2.rJCQt16(-238755841);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238753495);
                                zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV = sFMiYa2.sgXstV();
                                if (zMTWLV) {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                } else {
                                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV);
                                }
                                sFMiYa2.uYRSwDm();
                                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                            } else {
                                jqavhZDWsfFRp = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                            sFMiYa2.uYRSwDm();
                        } else if (i20 != 2) {
                            sFMiYaMK94T.rJCQt16(1189188406);
                            sFMiYaMK94T.rJCQt16(-238727169);
                            if (strRtsRj != null) {
                                sFMiYaMK94T.rJCQt16(-238724823);
                                zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (zMTWLV3) {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                } else {
                                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                            } else {
                                jqavhZDWsfFRp3 = jqavh2;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i3111115 = i30;
                            rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3111115, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                            i31 = i3111115;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            i31 = i30;
                            sFMiYa2.rJCQt16(1188799015);
                            sFMiYa2.rJCQt16(-238743233);
                            if (strRtsRj != null) {
                                sFMiYa2.rJCQt16(-238740887);
                                zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                                objSgXstV2 = sFMiYa2.sgXstV();
                                if (zMTWLV2) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                } else {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYa2.z3luKc(objSgXstV2);
                                }
                                sFMiYa2.uYRSwDm();
                                i34 = 0;
                                jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                            } else {
                                i34 = 0;
                                jqavhZDWsfFRp2 = jqavh2;
                            }
                            sFMiYa2.uYRSwDm();
                            zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                            sFMiYa2.uYRSwDm();
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i32 = i16;
                        z12 = z11;
                        str3 = str2;
                        i33 = i31;
                    }
                    i35 = i20;
                    drawable3 = drawable2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 12582912;
                if ((i15 & 4793491) == 4793490) {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i3111116 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3111116, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i3111116;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                } else {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i3111117 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3111117, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i3111117;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                }
                i35 = i20;
                drawable3 = drawable2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 24576;
            drawable2 = drawable;
            i24 = i14 & 32;
            if (i24 != 0) {
                i15 |= 196608;
            } else if ((i13 & 196608) == 0) {
                if (sFMiYaMK94T.n84TFkA9(i12)) {
                    i25 = 131072;
                } else {
                    i25 = 65536;
                }
                i15 |= i25;
            }
            i26 = i14 & 64;
            if (i26 != 0) {
                i15 |= 1572864;
            } else if ((i13 & 1572864) == 0) {
                if (sFMiYaMK94T.mTWLV(jqavh)) {
                    i27 = 1048576;
                } else {
                    i27 = 524288;
                }
                i15 |= i27;
            }
            i28 = i14 & 128;
            if (i28 != 0) {
                if ((i13 & 12582912) == 0) {
                    if (sFMiYaMK94T.mTWLV(str)) {
                        i29 = 8388608;
                    } else {
                        i29 = 4194304;
                    }
                    i15 |= i29;
                }
                if ((i15 & 4793491) == 4793490) {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i3111118 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3111118, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i3111118;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                } else {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i3111119 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i3111119, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i3111119;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                }
                i35 = i20;
                drawable3 = drawable2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 12582912;
            if ((i15 & 4793491) == 4793490) {
                if (i36 != 0) {
                    i16 = 0;
                }
                if (i17 != 0) {
                    z11 = false;
                }
                if (i19 != 0) {
                    i20 = 0;
                }
                if (i22 != 0) {
                    drawable2 = null;
                }
                if (i24 != 0) {
                    i30 = 2;
                } else {
                    i30 = i12;
                }
                if (i26 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i28 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                }
                sMxPLer(text, i20);
                strN84TFkA9 = n84TFkA9(text, i20);
                mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                if (i20 == 1) {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188369727);
                    sFMiYa2.rJCQt16(-238755841);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238753495);
                        zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV = sFMiYa2.sgXstV();
                        if (zMTWLV) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        }
                        sFMiYa2.uYRSwDm();
                        jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                    } else {
                        jqavhZDWsfFRp = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                    sFMiYa2.uYRSwDm();
                } else if (i20 != 2) {
                    sFMiYaMK94T.rJCQt16(1189188406);
                    sFMiYaMK94T.rJCQt16(-238727169);
                    if (strRtsRj != null) {
                        sFMiYaMK94T.rJCQt16(-238724823);
                        zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV3) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                    } else {
                        jqavhZDWsfFRp3 = jqavh2;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i31111110 = i30;
                    rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31111110, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                    i31 = i31111110;
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188799015);
                    sFMiYa2.rJCQt16(-238743233);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238740887);
                        zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV2 = sFMiYa2.sgXstV();
                        if (zMTWLV2) {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        sFMiYa2.uYRSwDm();
                        i34 = 0;
                        jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                    } else {
                        i34 = 0;
                        jqavhZDWsfFRp2 = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                    sFMiYa2.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i32 = i16;
                z12 = z11;
                str3 = str2;
                i33 = i31;
            } else {
                if (i36 != 0) {
                    i16 = 0;
                }
                if (i17 != 0) {
                    z11 = false;
                }
                if (i19 != 0) {
                    i20 = 0;
                }
                if (i22 != 0) {
                    drawable2 = null;
                }
                if (i24 != 0) {
                    i30 = 2;
                } else {
                    i30 = i12;
                }
                if (i26 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i28 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                }
                sMxPLer(text, i20);
                strN84TFkA9 = n84TFkA9(text, i20);
                mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                if (i20 == 1) {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188369727);
                    sFMiYa2.rJCQt16(-238755841);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238753495);
                        zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV = sFMiYa2.sgXstV();
                        if (zMTWLV) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        }
                        sFMiYa2.uYRSwDm();
                        jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                    } else {
                        jqavhZDWsfFRp = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                    sFMiYa2.uYRSwDm();
                } else if (i20 != 2) {
                    sFMiYaMK94T.rJCQt16(1189188406);
                    sFMiYaMK94T.rJCQt16(-238727169);
                    if (strRtsRj != null) {
                        sFMiYaMK94T.rJCQt16(-238724823);
                        zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV3) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                    } else {
                        jqavhZDWsfFRp3 = jqavh2;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i31111111 = i30;
                    rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31111111, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                    i31 = i31111111;
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188799015);
                    sFMiYa2.rJCQt16(-238743233);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238740887);
                        zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV2 = sFMiYa2.sgXstV();
                        if (zMTWLV2) {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        sFMiYa2.uYRSwDm();
                        i34 = 0;
                        jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                    } else {
                        i34 = 0;
                        jqavhZDWsfFRp2 = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                    sFMiYa2.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i32 = i16;
                z12 = z11;
                str3 = str2;
                i33 = i31;
            }
            i35 = i20;
            drawable3 = drawable2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i15 |= 3072;
        i20 = i11;
        i22 = i14 & 16;
        if (i22 != 0) {
            if ((i13 & 24576) == 0) {
                drawable2 = drawable;
                if (sFMiYaMK94T.aNB31q(drawable2)) {
                    i23 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i23 = 8192;
                }
                i15 |= i23;
            }
            i24 = i14 & 32;
            if (i24 != 0) {
                i15 |= 196608;
            } else if ((i13 & 196608) == 0) {
                if (sFMiYaMK94T.n84TFkA9(i12)) {
                    i25 = 131072;
                } else {
                    i25 = 65536;
                }
                i15 |= i25;
            }
            i26 = i14 & 64;
            if (i26 != 0) {
                i15 |= 1572864;
            } else if ((i13 & 1572864) == 0) {
                if (sFMiYaMK94T.mTWLV(jqavh)) {
                    i27 = 1048576;
                } else {
                    i27 = 524288;
                }
                i15 |= i27;
            }
            i28 = i14 & 128;
            if (i28 != 0) {
                if ((i13 & 12582912) == 0) {
                    if (sFMiYaMK94T.mTWLV(str)) {
                        i29 = 8388608;
                    } else {
                        i29 = 4194304;
                    }
                    i15 |= i29;
                }
                if ((i15 & 4793491) == 4793490) {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i31111112 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31111112, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i31111112;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                } else {
                    if (i36 != 0) {
                        i16 = 0;
                    }
                    if (i17 != 0) {
                        z11 = false;
                    }
                    if (i19 != 0) {
                        i20 = 0;
                    }
                    if (i22 != 0) {
                        drawable2 = null;
                    }
                    if (i24 != 0) {
                        i30 = 2;
                    } else {
                        i30 = i12;
                    }
                    if (i26 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i28 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                    }
                    sMxPLer(text, i20);
                    strN84TFkA9 = n84TFkA9(text, i20);
                    mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                    strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                    if (i20 == 1) {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188369727);
                        sFMiYa2.rJCQt16(-238755841);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238753495);
                            zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV = sFMiYa2.sgXstV();
                            if (zMTWLV) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV);
                            }
                            sFMiYa2.uYRSwDm();
                            jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                        } else {
                            jqavhZDWsfFRp = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                        sFMiYa2.uYRSwDm();
                    } else if (i20 != 2) {
                        sFMiYaMK94T.rJCQt16(1189188406);
                        sFMiYaMK94T.rJCQt16(-238727169);
                        if (strRtsRj != null) {
                            sFMiYaMK94T.rJCQt16(-238724823);
                            zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (zMTWLV3) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            } else {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                        } else {
                            jqavhZDWsfFRp3 = jqavh2;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i31111113 = i30;
                        rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31111113, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                        i31 = i31111113;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        i31 = i30;
                        sFMiYa2.rJCQt16(1188799015);
                        sFMiYa2.rJCQt16(-238743233);
                        if (strRtsRj != null) {
                            sFMiYa2.rJCQt16(-238740887);
                            zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (zMTWLV2) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            } else {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            sFMiYa2.uYRSwDm();
                            i34 = 0;
                            jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                        } else {
                            i34 = 0;
                            jqavhZDWsfFRp2 = jqavh2;
                        }
                        sFMiYa2.uYRSwDm();
                        zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i32 = i16;
                    z12 = z11;
                    str3 = str2;
                    i33 = i31;
                }
                i35 = i20;
                drawable3 = drawable2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 12582912;
            if ((i15 & 4793491) == 4793490) {
                if (i36 != 0) {
                    i16 = 0;
                }
                if (i17 != 0) {
                    z11 = false;
                }
                if (i19 != 0) {
                    i20 = 0;
                }
                if (i22 != 0) {
                    drawable2 = null;
                }
                if (i24 != 0) {
                    i30 = 2;
                } else {
                    i30 = i12;
                }
                if (i26 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i28 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                }
                sMxPLer(text, i20);
                strN84TFkA9 = n84TFkA9(text, i20);
                mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                if (i20 == 1) {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188369727);
                    sFMiYa2.rJCQt16(-238755841);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238753495);
                        zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV = sFMiYa2.sgXstV();
                        if (zMTWLV) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        }
                        sFMiYa2.uYRSwDm();
                        jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                    } else {
                        jqavhZDWsfFRp = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                    sFMiYa2.uYRSwDm();
                } else if (i20 != 2) {
                    sFMiYaMK94T.rJCQt16(1189188406);
                    sFMiYaMK94T.rJCQt16(-238727169);
                    if (strRtsRj != null) {
                        sFMiYaMK94T.rJCQt16(-238724823);
                        zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV3) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                    } else {
                        jqavhZDWsfFRp3 = jqavh2;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i31111114 = i30;
                    rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31111114, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                    i31 = i31111114;
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188799015);
                    sFMiYa2.rJCQt16(-238743233);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238740887);
                        zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV2 = sFMiYa2.sgXstV();
                        if (zMTWLV2) {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        sFMiYa2.uYRSwDm();
                        i34 = 0;
                        jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                    } else {
                        i34 = 0;
                        jqavhZDWsfFRp2 = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                    sFMiYa2.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i32 = i16;
                z12 = z11;
                str3 = str2;
                i33 = i31;
            } else {
                if (i36 != 0) {
                    i16 = 0;
                }
                if (i17 != 0) {
                    z11 = false;
                }
                if (i19 != 0) {
                    i20 = 0;
                }
                if (i22 != 0) {
                    drawable2 = null;
                }
                if (i24 != 0) {
                    i30 = 2;
                } else {
                    i30 = i12;
                }
                if (i26 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i28 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                }
                sMxPLer(text, i20);
                strN84TFkA9 = n84TFkA9(text, i20);
                mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                if (i20 == 1) {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188369727);
                    sFMiYa2.rJCQt16(-238755841);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238753495);
                        zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV = sFMiYa2.sgXstV();
                        if (zMTWLV) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        }
                        sFMiYa2.uYRSwDm();
                        jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                    } else {
                        jqavhZDWsfFRp = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                    sFMiYa2.uYRSwDm();
                } else if (i20 != 2) {
                    sFMiYaMK94T.rJCQt16(1189188406);
                    sFMiYaMK94T.rJCQt16(-238727169);
                    if (strRtsRj != null) {
                        sFMiYaMK94T.rJCQt16(-238724823);
                        zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV3) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                    } else {
                        jqavhZDWsfFRp3 = jqavh2;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i31111115 = i30;
                    rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31111115, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                    i31 = i31111115;
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188799015);
                    sFMiYa2.rJCQt16(-238743233);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238740887);
                        zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV2 = sFMiYa2.sgXstV();
                        if (zMTWLV2) {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        sFMiYa2.uYRSwDm();
                        i34 = 0;
                        jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                    } else {
                        i34 = 0;
                        jqavhZDWsfFRp2 = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                    sFMiYa2.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i32 = i16;
                z12 = z11;
                str3 = str2;
                i33 = i31;
            }
            i35 = i20;
            drawable3 = drawable2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i15 |= 24576;
        drawable2 = drawable;
        i24 = i14 & 32;
        if (i24 != 0) {
            i15 |= 196608;
        } else if ((i13 & 196608) == 0) {
            if (sFMiYaMK94T.n84TFkA9(i12)) {
                i25 = 131072;
            } else {
                i25 = 65536;
            }
            i15 |= i25;
        }
        i26 = i14 & 64;
        if (i26 != 0) {
            i15 |= 1572864;
        } else if ((i13 & 1572864) == 0) {
            if (sFMiYaMK94T.mTWLV(jqavh)) {
                i27 = 1048576;
            } else {
                i27 = 524288;
            }
            i15 |= i27;
        }
        i28 = i14 & 128;
        if (i28 != 0) {
            if ((i13 & 12582912) == 0) {
                if (sFMiYaMK94T.mTWLV(str)) {
                    i29 = 8388608;
                } else {
                    i29 = 4194304;
                }
                i15 |= i29;
            }
            if ((i15 & 4793491) == 4793490) {
                if (i36 != 0) {
                    i16 = 0;
                }
                if (i17 != 0) {
                    z11 = false;
                }
                if (i19 != 0) {
                    i20 = 0;
                }
                if (i22 != 0) {
                    drawable2 = null;
                }
                if (i24 != 0) {
                    i30 = 2;
                } else {
                    i30 = i12;
                }
                if (i26 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i28 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                }
                sMxPLer(text, i20);
                strN84TFkA9 = n84TFkA9(text, i20);
                mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                if (i20 == 1) {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188369727);
                    sFMiYa2.rJCQt16(-238755841);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238753495);
                        zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV = sFMiYa2.sgXstV();
                        if (zMTWLV) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        }
                        sFMiYa2.uYRSwDm();
                        jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                    } else {
                        jqavhZDWsfFRp = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                    sFMiYa2.uYRSwDm();
                } else if (i20 != 2) {
                    sFMiYaMK94T.rJCQt16(1189188406);
                    sFMiYaMK94T.rJCQt16(-238727169);
                    if (strRtsRj != null) {
                        sFMiYaMK94T.rJCQt16(-238724823);
                        zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV3) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                    } else {
                        jqavhZDWsfFRp3 = jqavh2;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i31111116 = i30;
                    rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31111116, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                    i31 = i31111116;
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188799015);
                    sFMiYa2.rJCQt16(-238743233);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238740887);
                        zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV2 = sFMiYa2.sgXstV();
                        if (zMTWLV2) {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        sFMiYa2.uYRSwDm();
                        i34 = 0;
                        jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                    } else {
                        i34 = 0;
                        jqavhZDWsfFRp2 = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                    sFMiYa2.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i32 = i16;
                z12 = z11;
                str3 = str2;
                i33 = i31;
            } else {
                if (i36 != 0) {
                    i16 = 0;
                }
                if (i17 != 0) {
                    z11 = false;
                }
                if (i19 != 0) {
                    i20 = 0;
                }
                if (i22 != 0) {
                    drawable2 = null;
                }
                if (i24 != 0) {
                    i30 = 2;
                } else {
                    i30 = i12;
                }
                if (i26 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i28 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
                }
                sMxPLer(text, i20);
                strN84TFkA9 = n84TFkA9(text, i20);
                mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
                strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
                if (i20 == 1) {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188369727);
                    sFMiYa2.rJCQt16(-238755841);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238753495);
                        zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV = sFMiYa2.sgXstV();
                        if (zMTWLV) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV);
                        }
                        sFMiYa2.uYRSwDm();
                        jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                    } else {
                        jqavhZDWsfFRp = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                    sFMiYa2.uYRSwDm();
                } else if (i20 != 2) {
                    sFMiYaMK94T.rJCQt16(1189188406);
                    sFMiYaMK94T.rJCQt16(-238727169);
                    if (strRtsRj != null) {
                        sFMiYaMK94T.rJCQt16(-238724823);
                        zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV3) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                    } else {
                        jqavhZDWsfFRp3 = jqavh2;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i31111117 = i30;
                    rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31111117, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                    i31 = i31111117;
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    i31 = i30;
                    sFMiYa2.rJCQt16(1188799015);
                    sFMiYa2.rJCQt16(-238743233);
                    if (strRtsRj != null) {
                        sFMiYa2.rJCQt16(-238740887);
                        zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                        objSgXstV2 = sFMiYa2.sgXstV();
                        if (zMTWLV2) {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        sFMiYa2.uYRSwDm();
                        i34 = 0;
                        jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                    } else {
                        i34 = 0;
                        jqavhZDWsfFRp2 = jqavh2;
                    }
                    sFMiYa2.uYRSwDm();
                    zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                    sFMiYa2.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i32 = i16;
                z12 = z11;
                str3 = str2;
                i33 = i31;
            }
            i35 = i20;
            drawable3 = drawable2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i15 |= 12582912;
        if ((i15 & 4793491) == 4793490) {
            if (i36 != 0) {
                i16 = 0;
            }
            if (i17 != 0) {
                z11 = false;
            }
            if (i19 != 0) {
                i20 = 0;
            }
            if (i22 != 0) {
                drawable2 = null;
            }
            if (i24 != 0) {
                i30 = 2;
            } else {
                i30 = i12;
            }
            if (i26 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh2 = jqavh;
            }
            if (i28 != 0) {
                str2 = null;
            } else {
                str2 = str;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
            }
            sMxPLer(text, i20);
            strN84TFkA9 = n84TFkA9(text, i20);
            mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
            strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
            if (i20 == 1) {
                sFMiYa2 = sFMiYaMK94T;
                i31 = i30;
                sFMiYa2.rJCQt16(1188369727);
                sFMiYa2.rJCQt16(-238755841);
                if (strRtsRj != null) {
                    sFMiYa2.rJCQt16(-238753495);
                    zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                    objSgXstV = sFMiYa2.sgXstV();
                    if (zMTWLV) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV);
                    }
                    sFMiYa2.uYRSwDm();
                    jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                } else {
                    jqavhZDWsfFRp = jqavh2;
                }
                sFMiYa2.uYRSwDm();
                oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                sFMiYa2.uYRSwDm();
            } else if (i20 != 2) {
                sFMiYaMK94T.rJCQt16(1189188406);
                sFMiYaMK94T.rJCQt16(-238727169);
                if (strRtsRj != null) {
                    sFMiYaMK94T.rJCQt16(-238724823);
                    zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV3) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                } else {
                    jqavhZDWsfFRp3 = jqavh2;
                }
                sFMiYaMK94T.uYRSwDm();
                int i31111118 = i30;
                rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31111118, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                i31 = i31111118;
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYa2 = sFMiYaMK94T;
                i31 = i30;
                sFMiYa2.rJCQt16(1188799015);
                sFMiYa2.rJCQt16(-238743233);
                if (strRtsRj != null) {
                    sFMiYa2.rJCQt16(-238740887);
                    zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                    objSgXstV2 = sFMiYa2.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    sFMiYa2.uYRSwDm();
                    i34 = 0;
                    jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                } else {
                    i34 = 0;
                    jqavhZDWsfFRp2 = jqavh2;
                }
                sFMiYa2.uYRSwDm();
                zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                sFMiYa2.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            i32 = i16;
            z12 = z11;
            str3 = str2;
            i33 = i31;
        } else {
            if (i36 != 0) {
                i16 = 0;
            }
            if (i17 != 0) {
                z11 = false;
            }
            if (i19 != 0) {
                i20 = 0;
            }
            if (i22 != 0) {
                drawable2 = null;
            }
            if (i24 != 0) {
                i30 = 2;
            } else {
                i30 = i12;
            }
            if (i26 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh2 = jqavh;
            }
            if (i28 != 0) {
                str2 = null;
            } else {
                str2 = str;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2134265379, i15, -1, "net.one97.paytm.design.v3.components.compose.PaytmBadgeV3Compose (PaytmBadgeV3Compose.kt:110)");
            }
            sMxPLer(text, i20);
            strN84TFkA9 = n84TFkA9(text, i20);
            mY3jROyaOvpOs = oyaOvpOs(i16, z11, i20, sFMiYaMK94T, (i15 >> 3) & 1022);
            strRtsRj = rtsRj(str2, strN84TFkA9, i20, i16, z11);
            if (i20 == 1) {
                sFMiYa2 = sFMiYaMK94T;
                i31 = i30;
                sFMiYa2.rJCQt16(1188369727);
                sFMiYa2.rJCQt16(-238755841);
                if (strRtsRj != null) {
                    sFMiYa2.rJCQt16(-238753495);
                    zMTWLV = sFMiYa2.mTWLV(strRtsRj);
                    objSgXstV = sFMiYa2.sgXstV();
                    if (zMTWLV) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VVpVRy.uTIfLNK0(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV);
                    }
                    sFMiYa2.uYRSwDm();
                    jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV, 1, null);
                } else {
                    jqavhZDWsfFRp = jqavh2;
                }
                sFMiYa2.uYRSwDm();
                oZ7qYn(strN84TFkA9, mY3jROyaOvpOs, jqavhZDWsfFRp, sFMiYa2, 0, 0);
                sFMiYa2.uYRSwDm();
            } else if (i20 != 2) {
                sFMiYaMK94T.rJCQt16(1189188406);
                sFMiYaMK94T.rJCQt16(-238727169);
                if (strRtsRj != null) {
                    sFMiYaMK94T.rJCQt16(-238724823);
                    zMTWLV3 = sFMiYaMK94T.mTWLV(strRtsRj);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV3) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.GU39Hcg
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VVpVRy.yxejkub(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV3, 1, null);
                } else {
                    jqavhZDWsfFRp3 = jqavh2;
                }
                sFMiYaMK94T.uYRSwDm();
                int i31111119 = i30;
                rJCQt16(strN84TFkA9, mY3jROyaOvpOs, drawable2, i31111119, jqavhZDWsfFRp3, sFMiYaMK94T, (i15 >> 6) & 8064, 0);
                i31 = i31111119;
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYa2 = sFMiYaMK94T;
                i31 = i30;
                sFMiYa2.rJCQt16(1188799015);
                sFMiYa2.rJCQt16(-238743233);
                if (strRtsRj != null) {
                    sFMiYa2.rJCQt16(-238740887);
                    zMTWLV2 = sFMiYa2.mTWLV(strRtsRj);
                    objSgXstV2 = sFMiYa2.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.design.v3.components.compose.W7Cnq5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VVpVRy.uYRSwDm(strRtsRj, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    sFMiYa2.uYRSwDm();
                    i34 = 0;
                    jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh2, false, (Function1) objSgXstV2, 1, null);
                } else {
                    i34 = 0;
                    jqavhZDWsfFRp2 = jqavh2;
                }
                sFMiYa2.uYRSwDm();
                zPJpxWz(mY3jROyaOvpOs, jqavhZDWsfFRp2, sFMiYa2, i34, i34);
                sFMiYa2.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            i32 = i16;
            z12 = z11;
            str3 = str2;
            i33 = i31;
        }
        i35 = i20;
        drawable3 = drawable2;
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.HicDZW
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VVpVRy.mTWLV(text, i32, z12, i35, drawable3, i33, jqavh2, str3, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit qLLw0g(MY3jR mY3jR, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        zPJpxWz(mY3jR, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x028a  */
    /* JADX WARN: Code duplicated, block: B:118:0x038c  */
    /* JADX WARN: Code duplicated, block: B:120:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:124:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:128:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x0127  */
    /* JADX WARN: Code duplicated, block: B:72:0x0133  */
    /* JADX WARN: Code duplicated, block: B:73:0x0137  */
    /* JADX WARN: Code duplicated, block: B:76:0x0158  */
    /* JADX WARN: Code duplicated, block: B:78:0x0166  */
    /* JADX WARN: Code duplicated, block: B:81:0x0181 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:98:0x0286  */
    public static final void rJCQt16(final String str, final MY3jR mY3jR, final Drawable drawable, final int i10, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        int i13;
        MY3jR mY3jR2;
        int i14;
        int i15;
        int i16;
        androidx.compose.ui.JQAVH jqavh2;
        int i17;
        androidx.compose.ui.JQAVH jqavh3;
        Xc.W7Cnq5 w7Cnq5;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int i18;
        androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt16;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2033584122);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i12 & 2) == 0) {
            if ((i11 & 48) == 0) {
                mY3jR2 = mY3jR;
                i13 |= sFMiYaMK94T.mTWLV(mY3jR2) ? 32 : 16;
            }
            if ((i12 & 4) != 0) {
                i13 |= 384;
            } else if ((i11 & 384) == 0) {
                if (sFMiYaMK94T.aNB31q(drawable)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i13 |= i14;
            }
            if ((i12 & 8) != 0) {
                i13 |= 3072;
            } else if ((i11 & 3072) == 0) {
                if (sFMiYaMK94T.n84TFkA9(i10)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i13 |= i15;
            }
            i16 = i12 & 16;
            if (i16 != 0) {
                if ((i11 & 24576) == 0) {
                    jqavh2 = jqavh;
                    if (sFMiYaMK94T.mTWLV(jqavh2)) {
                        i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i17 = 8192;
                    }
                    i13 |= i17;
                }
                if ((i13 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i16 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(2033584122, i13, -1, "net.one97.paytm.design.v3.components.compose.TextBadge (PaytmBadgeV3Compose.kt:241)");
                    }
                    float fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_08, sFMiYaMK94T, 0);
                    float fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_04, sFMiYaMK94T, 0);
                    float fEszJ2B0a3 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, sFMiYaMK94T, 0);
                    float fEszJ2B0a4 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_2dp, sFMiYaMK94T, 0);
                    w7Cnq5 = (Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm());
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_4dp, sFMiYaMK94T, 0))), mY3jR2.eszJ2B0a(), null, 2, null), fEszJ2B0a, fEszJ2B0a2), "paytm_badge_text");
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.ivfTYNl(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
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
                    androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR4.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
                    function2AXYSYCVY = mY3jR4.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    if (drawable == null && i10 == 0) {
                        sFMiYaMK94T.rJCQt16(1336748203);
                        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR3.rjljd6i();
                        androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY();
                        androidx.compose.ui.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY, interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 54);
                        int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR5);
                        Function0 function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                        Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                        BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                        int i19 = i13;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(bsO5Vo(drawable, sFMiYaMK94T, (i13 >> 6) & 14), null, Wg91SLQ.jAM6dcNA(mY3jR5, fEszJ2B0a3), null, null, 0.0f, CpUzy.MY3jR.aXYSYCVY(CpUzy.aXYSYCVY, mY3jR2.aXYSYCVY(), 0, 2, null), sFMiYaMK94T, 48, 56);
                        FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR5, fEszJ2B0a4), sFMiYaMK94T, 0);
                        long jAXYSYCVY = mY3jR2.aXYSYCVY();
                        long jUYRSwDm = w7Cnq5.ivfTYNl().uYRSwDm();
                        androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt17 = w7Cnq5.ivfTYNl().rJCQt16();
                        if (zKBAdRJCQt17 == null) {
                            zKBAdRJCQt17 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                        }
                        HTDmd.aXYSYCVY(str, null, jAXYSYCVY, jUYRSwDm, null, zKBAdRJCQt17, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i19 & 14, 3072, 122834);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.dUI84();
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        i18 = i13;
                        if (drawable == null && i10 == 1) {
                            sFMiYaMK94T.rJCQt16(1337713419);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i2 = mY3jR3.rjljd6i();
                            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY();
                            androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY2, interfaceC0503RFQ3AA8Rjljd6i2, sFMiYaMK94T, 54);
                            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR6);
                            Function0 function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
                            if (sFMiYaMK94T.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYaMK94T.rjljd6i();
                            if (sFMiYaMK94T.eImdmIyv()) {
                                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                            } else {
                                sFMiYaMK94T.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY2, mY3jR4.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
                            Function2 function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
                            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
                            BcXKTU bcXKTU2 = BcXKTU.eszJ2B0a;
                            long jAXYSYCVY2 = mY3jR2.aXYSYCVY();
                            long jUYRSwDm2 = w7Cnq5.ivfTYNl().uYRSwDm();
                            androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt18 = w7Cnq5.ivfTYNl().rJCQt16();
                            if (zKBAdRJCQt18 == null) {
                                zKBAdRJCQt18 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                            }
                            HTDmd.aXYSYCVY(str, null, jAXYSYCVY2, jUYRSwDm2, null, zKBAdRJCQt18, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122834);
                            sFMiYaMK94T = sFMiYaMK94T;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR6, fEszJ2B0a4), sFMiYaMK94T, 0);
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(bsO5Vo(drawable, sFMiYaMK94T, (i18 >> 6) & 14), null, Wg91SLQ.jAM6dcNA(mY3jR6, fEszJ2B0a3), null, null, 0.0f, CpUzy.MY3jR.aXYSYCVY(CpUzy.aXYSYCVY, mY3jR.aXYSYCVY(), 0, 2, null), sFMiYaMK94T, 48, 56);
                            sFMiYaMK94T.dUI84();
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(1338620448);
                            long jAXYSYCVY3 = mY3jR.aXYSYCVY();
                            long jUYRSwDm3 = w7Cnq5.ivfTYNl().uYRSwDm();
                            zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                            if (zKBAdRJCQt16 == null) {
                                zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                            }
                            HTDmd.aXYSYCVY(str, null, jAXYSYCVY3, jUYRSwDm3, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                            sFMiYaMK94T = sFMiYaMK94T;
                            sFMiYaMK94T.uYRSwDm();
                        }
                    }
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh5;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    jqavh4 = jqavh2;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.Lx1jI
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VVpVRy.jAM6dcNA(str, mY3jR, drawable, i10, jqavh4, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 24576;
            jqavh2 = jqavh;
            if ((i13 & 9363) == 9362) {
                if (i16 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2033584122, i13, -1, "net.one97.paytm.design.v3.components.compose.TextBadge (PaytmBadgeV3Compose.kt:241)");
                }
                float fEszJ2B0a5 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_08, sFMiYaMK94T, 0);
                float fEszJ2B0a6 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_04, sFMiYaMK94T, 0);
                float fEszJ2B0a7 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, sFMiYaMK94T, 0);
                float fEszJ2B0a8 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_2dp, sFMiYaMK94T, 0);
                w7Cnq5 = (Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm());
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_4dp, sFMiYaMK94T, 0))), mY3jR2.eszJ2B0a(), null, 2, null), fEszJ2B0a5, fEszJ2B0a6), "paytm_badge_text");
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR7 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR7.ivfTYNl(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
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
                androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR8.ivfTYNl());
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
                androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                if (drawable == null) {
                    i18 = i13;
                    if (drawable == null) {
                        sFMiYaMK94T.rJCQt16(1338620448);
                        long jAXYSYCVY4 = mY3jR.aXYSYCVY();
                        long jUYRSwDm4 = w7Cnq5.ivfTYNl().uYRSwDm();
                        zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                        if (zKBAdRJCQt16 == null) {
                            zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                        }
                        HTDmd.aXYSYCVY(str, null, jAXYSYCVY4, jUYRSwDm4, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(1338620448);
                        long jAXYSYCVY5 = mY3jR.aXYSYCVY();
                        long jUYRSwDm5 = w7Cnq5.ivfTYNl().uYRSwDm();
                        zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                        if (zKBAdRJCQt16 == null) {
                            zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                        }
                        HTDmd.aXYSYCVY(str, null, jAXYSYCVY5, jUYRSwDm5, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    }
                } else {
                    i18 = i13;
                    if (drawable == null) {
                        sFMiYaMK94T.rJCQt16(1338620448);
                        long jAXYSYCVY6 = mY3jR.aXYSYCVY();
                        long jUYRSwDm6 = w7Cnq5.ivfTYNl().uYRSwDm();
                        zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                        if (zKBAdRJCQt16 == null) {
                            zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                        }
                        HTDmd.aXYSYCVY(str, null, jAXYSYCVY6, jUYRSwDm6, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(1338620448);
                        long jAXYSYCVY7 = mY3jR.aXYSYCVY();
                        long jUYRSwDm7 = w7Cnq5.ivfTYNl().uYRSwDm();
                        zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                        if (zKBAdRJCQt16 == null) {
                            zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                        }
                        HTDmd.aXYSYCVY(str, null, jAXYSYCVY7, jUYRSwDm7, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    }
                }
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh6;
            } else {
                if (i16 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2033584122, i13, -1, "net.one97.paytm.design.v3.components.compose.TextBadge (PaytmBadgeV3Compose.kt:241)");
                }
                float fEszJ2B0a9 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_08, sFMiYaMK94T, 0);
                float fEszJ2B0a10 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_04, sFMiYaMK94T, 0);
                float fEszJ2B0a11 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, sFMiYaMK94T, 0);
                float fEszJ2B0a12 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_2dp, sFMiYaMK94T, 0);
                w7Cnq5 = (Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm());
                androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_4dp, sFMiYaMK94T, 0))), mY3jR2.eszJ2B0a(), null, 2, null), fEszJ2B0a9, fEszJ2B0a10), "paytm_badge_text");
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR9 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR9.ivfTYNl(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a3);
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
                androidx.compose.ui.JQAVH jqavh7 = jqavh3;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR10.ivfTYNl());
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
                androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                if (drawable == null) {
                    i18 = i13;
                    if (drawable == null) {
                        sFMiYaMK94T.rJCQt16(1338620448);
                        long jAXYSYCVY8 = mY3jR.aXYSYCVY();
                        long jUYRSwDm8 = w7Cnq5.ivfTYNl().uYRSwDm();
                        zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                        if (zKBAdRJCQt16 == null) {
                            zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                        }
                        HTDmd.aXYSYCVY(str, null, jAXYSYCVY8, jUYRSwDm8, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(1338620448);
                        long jAXYSYCVY9 = mY3jR.aXYSYCVY();
                        long jUYRSwDm9 = w7Cnq5.ivfTYNl().uYRSwDm();
                        zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                        if (zKBAdRJCQt16 == null) {
                            zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                        }
                        HTDmd.aXYSYCVY(str, null, jAXYSYCVY9, jUYRSwDm9, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    }
                } else {
                    i18 = i13;
                    if (drawable == null) {
                        sFMiYaMK94T.rJCQt16(1338620448);
                        long jAXYSYCVY10 = mY3jR.aXYSYCVY();
                        long jUYRSwDm10 = w7Cnq5.ivfTYNl().uYRSwDm();
                        zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                        if (zKBAdRJCQt16 == null) {
                            zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                        }
                        HTDmd.aXYSYCVY(str, null, jAXYSYCVY10, jUYRSwDm10, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(1338620448);
                        long jAXYSYCVY11 = mY3jR.aXYSYCVY();
                        long jUYRSwDm11 = w7Cnq5.ivfTYNl().uYRSwDm();
                        zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                        if (zKBAdRJCQt16 == null) {
                            zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                        }
                        HTDmd.aXYSYCVY(str, null, jAXYSYCVY11, jUYRSwDm11, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    }
                }
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh7;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.Lx1jI
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VVpVRy.jAM6dcNA(str, mY3jR, drawable, i10, jqavh4, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 48;
        mY3jR2 = mY3jR;
        if ((i12 & 4) != 0) {
            i13 |= 384;
        } else if ((i11 & 384) == 0) {
            if (sFMiYaMK94T.aNB31q(drawable)) {
                i14 = 256;
            } else {
                i14 = 128;
            }
            i13 |= i14;
        }
        if ((i12 & 8) != 0) {
            i13 |= 3072;
        } else if ((i11 & 3072) == 0) {
            if (sFMiYaMK94T.n84TFkA9(i10)) {
                i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i15 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i13 |= i15;
        }
        i16 = i12 & 16;
        if (i16 != 0) {
            if ((i11 & 24576) == 0) {
                jqavh2 = jqavh;
                if (sFMiYaMK94T.mTWLV(jqavh2)) {
                    i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i17 = 8192;
                }
                i13 |= i17;
            }
            if ((i13 & 9363) == 9362) {
                if (i16 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2033584122, i13, -1, "net.one97.paytm.design.v3.components.compose.TextBadge (PaytmBadgeV3Compose.kt:241)");
                }
                float fEszJ2B0a13 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_08, sFMiYaMK94T, 0);
                float fEszJ2B0a14 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_04, sFMiYaMK94T, 0);
                float fEszJ2B0a15 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, sFMiYaMK94T, 0);
                float fEszJ2B0a16 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_2dp, sFMiYaMK94T, 0);
                w7Cnq5 = (Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm());
                androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_4dp, sFMiYaMK94T, 0))), mY3jR2.eszJ2B0a(), null, 2, null), fEszJ2B0a13, fEszJ2B0a14), "paytm_badge_text");
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11.ivfTYNl(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a4);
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
                androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn4, mY3jR12.ivfTYNl());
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
                androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                if (drawable == null) {
                    i18 = i13;
                    if (drawable == null) {
                        sFMiYaMK94T.rJCQt16(1338620448);
                        long jAXYSYCVY12 = mY3jR.aXYSYCVY();
                        long jUYRSwDm12 = w7Cnq5.ivfTYNl().uYRSwDm();
                        zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                        if (zKBAdRJCQt16 == null) {
                            zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                        }
                        HTDmd.aXYSYCVY(str, null, jAXYSYCVY12, jUYRSwDm12, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(1338620448);
                        long jAXYSYCVY13 = mY3jR.aXYSYCVY();
                        long jUYRSwDm13 = w7Cnq5.ivfTYNl().uYRSwDm();
                        zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                        if (zKBAdRJCQt16 == null) {
                            zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                        }
                        HTDmd.aXYSYCVY(str, null, jAXYSYCVY13, jUYRSwDm13, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    }
                } else {
                    i18 = i13;
                    if (drawable == null) {
                        sFMiYaMK94T.rJCQt16(1338620448);
                        long jAXYSYCVY14 = mY3jR.aXYSYCVY();
                        long jUYRSwDm14 = w7Cnq5.ivfTYNl().uYRSwDm();
                        zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                        if (zKBAdRJCQt16 == null) {
                            zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                        }
                        HTDmd.aXYSYCVY(str, null, jAXYSYCVY14, jUYRSwDm14, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(1338620448);
                        long jAXYSYCVY15 = mY3jR.aXYSYCVY();
                        long jUYRSwDm15 = w7Cnq5.ivfTYNl().uYRSwDm();
                        zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                        if (zKBAdRJCQt16 == null) {
                            zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                        }
                        HTDmd.aXYSYCVY(str, null, jAXYSYCVY15, jUYRSwDm15, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    }
                }
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh8;
            } else {
                if (i16 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2033584122, i13, -1, "net.one97.paytm.design.v3.components.compose.TextBadge (PaytmBadgeV3Compose.kt:241)");
                }
                float fEszJ2B0a17 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_08, sFMiYaMK94T, 0);
                float fEszJ2B0a18 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_04, sFMiYaMK94T, 0);
                float fEszJ2B0a19 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, sFMiYaMK94T, 0);
                float fEszJ2B0a110 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_2dp, sFMiYaMK94T, 0);
                w7Cnq5 = (Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm());
                androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_4dp, sFMiYaMK94T, 0))), mY3jR2.eszJ2B0a(), null, 2, null), fEszJ2B0a17, fEszJ2B0a18), "paytm_badge_text");
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR13 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR13.ivfTYNl(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a5);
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
                androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn5, mY3jR14.ivfTYNl());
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
                androidx.compose.foundation.layout.Bv3FS bv3FS5 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                if (drawable == null) {
                    i18 = i13;
                    if (drawable == null) {
                        sFMiYaMK94T.rJCQt16(1338620448);
                        long jAXYSYCVY16 = mY3jR.aXYSYCVY();
                        long jUYRSwDm16 = w7Cnq5.ivfTYNl().uYRSwDm();
                        zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                        if (zKBAdRJCQt16 == null) {
                            zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                        }
                        HTDmd.aXYSYCVY(str, null, jAXYSYCVY16, jUYRSwDm16, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(1338620448);
                        long jAXYSYCVY17 = mY3jR.aXYSYCVY();
                        long jUYRSwDm17 = w7Cnq5.ivfTYNl().uYRSwDm();
                        zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                        if (zKBAdRJCQt16 == null) {
                            zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                        }
                        HTDmd.aXYSYCVY(str, null, jAXYSYCVY17, jUYRSwDm17, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    }
                } else {
                    i18 = i13;
                    if (drawable == null) {
                        sFMiYaMK94T.rJCQt16(1338620448);
                        long jAXYSYCVY18 = mY3jR.aXYSYCVY();
                        long jUYRSwDm18 = w7Cnq5.ivfTYNl().uYRSwDm();
                        zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                        if (zKBAdRJCQt16 == null) {
                            zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                        }
                        HTDmd.aXYSYCVY(str, null, jAXYSYCVY18, jUYRSwDm18, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(1338620448);
                        long jAXYSYCVY19 = mY3jR.aXYSYCVY();
                        long jUYRSwDm19 = w7Cnq5.ivfTYNl().uYRSwDm();
                        zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                        if (zKBAdRJCQt16 == null) {
                            zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                        }
                        HTDmd.aXYSYCVY(str, null, jAXYSYCVY19, jUYRSwDm19, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    }
                }
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh9;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.Lx1jI
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VVpVRy.jAM6dcNA(str, mY3jR, drawable, i10, jqavh4, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 24576;
        jqavh2 = jqavh;
        if ((i13 & 9363) == 9362) {
            if (i16 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2033584122, i13, -1, "net.one97.paytm.design.v3.components.compose.TextBadge (PaytmBadgeV3Compose.kt:241)");
            }
            float fEszJ2B0a111 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_08, sFMiYaMK94T, 0);
            float fEszJ2B0a112 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_04, sFMiYaMK94T, 0);
            float fEszJ2B0a113 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, sFMiYaMK94T, 0);
            float fEszJ2B0a114 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_2dp, sFMiYaMK94T, 0);
            w7Cnq5 = (Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm());
            androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_4dp, sFMiYaMK94T, 0))), mY3jR2.eszJ2B0a(), null, 2, null), fEszJ2B0a111, fEszJ2B0a112), "paytm_badge_text");
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR15 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR15.ivfTYNl(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a6);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR16 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR16.eszJ2B0a();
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
            androidx.compose.ui.JQAVH jqavh10 = jqavh3;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn6, mY3jR16.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp8, mY3jR16.dUI84());
            function2AXYSYCVY = mY3jR16.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E8, mY3jR16.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS6 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            if (drawable == null) {
                i18 = i13;
                if (drawable == null) {
                    sFMiYaMK94T.rJCQt16(1338620448);
                    long jAXYSYCVY110 = mY3jR.aXYSYCVY();
                    long jUYRSwDm110 = w7Cnq5.ivfTYNl().uYRSwDm();
                    zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                    if (zKBAdRJCQt16 == null) {
                        zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                    }
                    HTDmd.aXYSYCVY(str, null, jAXYSYCVY110, jUYRSwDm110, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(1338620448);
                    long jAXYSYCVY111 = mY3jR.aXYSYCVY();
                    long jUYRSwDm111 = w7Cnq5.ivfTYNl().uYRSwDm();
                    zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                    if (zKBAdRJCQt16 == null) {
                        zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                    }
                    HTDmd.aXYSYCVY(str, null, jAXYSYCVY111, jUYRSwDm111, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                }
            } else {
                i18 = i13;
                if (drawable == null) {
                    sFMiYaMK94T.rJCQt16(1338620448);
                    long jAXYSYCVY112 = mY3jR.aXYSYCVY();
                    long jUYRSwDm112 = w7Cnq5.ivfTYNl().uYRSwDm();
                    zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                    if (zKBAdRJCQt16 == null) {
                        zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                    }
                    HTDmd.aXYSYCVY(str, null, jAXYSYCVY112, jUYRSwDm112, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(1338620448);
                    long jAXYSYCVY113 = mY3jR.aXYSYCVY();
                    long jUYRSwDm113 = w7Cnq5.ivfTYNl().uYRSwDm();
                    zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                    if (zKBAdRJCQt16 == null) {
                        zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                    }
                    HTDmd.aXYSYCVY(str, null, jAXYSYCVY113, jUYRSwDm113, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                }
            }
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh10;
        } else {
            if (i16 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2033584122, i13, -1, "net.one97.paytm.design.v3.components.compose.TextBadge (PaytmBadgeV3Compose.kt:241)");
            }
            float fEszJ2B0a115 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_08, sFMiYaMK94T, 0);
            float fEszJ2B0a116 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_04, sFMiYaMK94T, 0);
            float fEszJ2B0a117 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, sFMiYaMK94T, 0);
            float fEszJ2B0a118 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_2dp, sFMiYaMK94T, 0);
            w7Cnq5 = (Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm());
            androidx.compose.ui.JQAVH jqavhEszJ2B0a7 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_4dp, sFMiYaMK94T, 0))), mY3jR2.eszJ2B0a(), null, 2, null), fEszJ2B0a115, fEszJ2B0a116), "paytm_badge_text");
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR17 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR17.ivfTYNl(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a7);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR18 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR18.eszJ2B0a();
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
            androidx.compose.ui.JQAVH jqavh11 = jqavh3;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn7, mY3jR18.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR18.dUI84());
            function2AXYSYCVY = mY3jR18.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR18.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS7 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            if (drawable == null) {
                i18 = i13;
                if (drawable == null) {
                    sFMiYaMK94T.rJCQt16(1338620448);
                    long jAXYSYCVY114 = mY3jR.aXYSYCVY();
                    long jUYRSwDm114 = w7Cnq5.ivfTYNl().uYRSwDm();
                    zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                    if (zKBAdRJCQt16 == null) {
                        zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                    }
                    HTDmd.aXYSYCVY(str, null, jAXYSYCVY114, jUYRSwDm114, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(1338620448);
                    long jAXYSYCVY115 = mY3jR.aXYSYCVY();
                    long jUYRSwDm115 = w7Cnq5.ivfTYNl().uYRSwDm();
                    zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                    if (zKBAdRJCQt16 == null) {
                        zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                    }
                    HTDmd.aXYSYCVY(str, null, jAXYSYCVY115, jUYRSwDm115, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                }
            } else {
                i18 = i13;
                if (drawable == null) {
                    sFMiYaMK94T.rJCQt16(1338620448);
                    long jAXYSYCVY116 = mY3jR.aXYSYCVY();
                    long jUYRSwDm116 = w7Cnq5.ivfTYNl().uYRSwDm();
                    zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                    if (zKBAdRJCQt16 == null) {
                        zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                    }
                    HTDmd.aXYSYCVY(str, null, jAXYSYCVY116, jUYRSwDm116, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(1338620448);
                    long jAXYSYCVY117 = mY3jR.aXYSYCVY();
                    long jUYRSwDm117 = w7Cnq5.ivfTYNl().uYRSwDm();
                    zKBAdRJCQt16 = w7Cnq5.ivfTYNl().rJCQt16();
                    if (zKBAdRJCQt16 == null) {
                        zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                    }
                    HTDmd.aXYSYCVY(str, null, jAXYSYCVY117, jUYRSwDm117, null, zKBAdRJCQt16, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 1, 0, null, null, sFMiYaMK94T, i18 & 14, 3072, 122322);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                }
            }
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh11;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.Lx1jI
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VVpVRy.jAM6dcNA(str, mY3jR, drawable, i10, jqavh4, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit rjljd6i(String str, MY3jR mY3jR, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        oZ7qYn(str, mY3jR, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final String rtsRj(String str, String str2, int i10, int i11, boolean z10) {
        String str3;
        if (str != null && !StringsKt.isBlank(str)) {
            return str;
        }
        if (i11 != -100) {
            str3 = "primary";
            if (i11 != 0) {
                if (i11 == 1) {
                    str3 = "negative";
                } else if (i11 == 2) {
                    str3 = "notice";
                } else if (i11 == 3) {
                    str3 = "positive";
                } else if (i11 == 4) {
                    str3 = "highlight";
                }
            }
        } else {
            str3 = "chip";
        }
        String str4 = z10 ? "muted" : "strong";
        if (i10 == 0) {
            if (str2.length() <= 0) {
                return "Text badge";
            }
            return "Badge: " + str2;
        }
        if (i10 == 1) {
            if (str2.length() <= 0) {
                return "Count badge";
            }
            return "Badge with count " + str2;
        }
        if (i10 != 2) {
            return "Badge";
        }
        return "Badge: " + str3 + " " + str4 + " indicator";
    }

    public static final void sMxPLer(String str, int i10) {
        String strSubstring;
        if ((i10 == 1 || i10 == 2) && str.length() > 0) {
            if (StringsKt.endsWith$default(str, ku.XbU7b.ANY_NON_NULL_MARKER, false, 2, (Object) null)) {
                strSubstring = str.substring(0, StringsKt.getLastIndex(str));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = str;
            }
            if (i10 == 1) {
                for (int i11 = 0; i11 < strSubstring.length(); i11++) {
                    if (!Character.isDigit(strSubstring.charAt(i11))) {
                        throw new IllegalArgumentException(("Count badge text must contain only digits. Got: " + str).toString());
                    }
                }
            }
        }
    }

    public static final Unit uTIfLNK0(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final Unit uYRSwDm(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final void zPJpxWz(final MY3jR mY3jR, final androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1783944860);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(mY3jR) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(jqavh) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1783944860, i12, -1, "net.one97.paytm.design.v3.components.compose.DotBadge (PaytmBadgeV3Compose.kt:218)");
            }
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.jAM6dcNA(jqavh, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_6dp, sFMiYaMK94T, 0)), r11p5ikb.GU39Hcg.oZ7qYn()), mY3jR.eszJ2B0a(), null, 2, null), "paytm_badge_dot"), sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.v3.components.compose.Bv3FS
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VVpVRy.qLLw0g(mY3jR, jqavh, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
