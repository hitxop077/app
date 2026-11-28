package com.paytm.android.chat.ui.components.message;

import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.moneytransfer.TintedDrawable;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class IGmZk {
    /* JADX WARN: Code duplicated, block: B:101:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x0154  */
    /* JADX WARN: Code duplicated, block: B:105:0x015b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0168  */
    /* JADX WARN: Code duplicated, block: B:109:0x016b  */
    /* JADX WARN: Code duplicated, block: B:112:0x0178  */
    /* JADX WARN: Code duplicated, block: B:115:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:119:0x01db  */
    /* JADX WARN: Code duplicated, block: B:122:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:124:0x020a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0246  */
    /* JADX WARN: Code duplicated, block: B:130:0x0252  */
    /* JADX WARN: Code duplicated, block: B:131:0x0256  */
    /* JADX WARN: Code duplicated, block: B:134:0x0277  */
    /* JADX WARN: Code duplicated, block: B:136:0x0285  */
    /* JADX WARN: Code duplicated, block: B:139:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:141:0x0344  */
    /* JADX WARN: Code duplicated, block: B:144:0x0398  */
    /* JADX WARN: Code duplicated, block: B:147:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:148:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:151:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:153:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:156:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:158:0x050b  */
    /* JADX WARN: Code duplicated, block: B:161:0x0517  */
    /* JADX WARN: Code duplicated, block: B:162:0x051b  */
    /* JADX WARN: Code duplicated, block: B:165:0x053a  */
    /* JADX WARN: Code duplicated, block: B:167:0x0548  */
    /* JADX WARN: Code duplicated, block: B:170:0x0573  */
    /* JADX WARN: Code duplicated, block: B:171:0x058b  */
    /* JADX WARN: Code duplicated, block: B:175:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:179:0x05de  */
    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00df  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:78:0x0101  */
    /* JADX WARN: Code duplicated, block: B:80:0x0107  */
    /* JADX WARN: Code duplicated, block: B:82:0x010d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0110  */
    /* JADX WARN: Code duplicated, block: B:91:0x0132  */
    /* JADX WARN: Code duplicated, block: B:93:0x013d  */
    /* JADX WARN: Code duplicated, block: B:99:0x014c A[PHI: r3 r4 r5 r14
  0x014c: PHI (r3v15 java.lang.String) = (r3v3 java.lang.String), (r3v2 java.lang.String), (r3v2 java.lang.String) binds: [B:108:0x0169, B:97:0x0149, B:98:0x014b] A[DONT_GENERATE, DONT_INLINE]
  0x014c: PHI (r4v25 androidx.compose.ui.JQAVH) = (r4v3 androidx.compose.ui.JQAVH), (r4v2 androidx.compose.ui.JQAVH), (r4v2 androidx.compose.ui.JQAVH) binds: [B:108:0x0169, B:97:0x0149, B:98:0x014b] A[DONT_GENERATE, DONT_INLINE]
  0x014c: PHI (r5v32 int) = (r5v12 int), (r5v11 int), (r5v33 int) binds: [B:108:0x0169, B:97:0x0149, B:98:0x014b] A[DONT_GENERATE, DONT_INLINE]
  0x014c: PHI (r14v7 long) = (r14v3 long), (r14v2 long), (r14v2 long) binds: [B:108:0x0169, B:97:0x0149, B:98:0x014b] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void aXYSYCVY(androidx.compose.ui.JQAVH jqavh, final String name, final String quotedMessage, final TintedDrawable tintedDrawable, final long j10, long j11, String str, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        int i13;
        int i14;
        long j12;
        long jEszJ2B0a;
        int i15;
        String str2;
        int i16;
        int i17;
        boolean z11;
        int i18;
        int i19;
        boolean z12;
        float f10;
        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR;
        int iEszJ2B0a;
        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.foundation.layout.BcXKTU bcXKTU;
        androidx.compose.ui.JQAVH.MY3jR mY3jR3;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        int i20;
        Function2 function2AXYSYCVY2;
        float f11;
        androidx.compose.ui.JQAVH.MY3jR mY3jR4;
        float f12;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        androidx.compose.ui.JQAVH.MY3jR mY3jR5;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final long j13;
        final androidx.compose.ui.JQAVH jqavh3;
        final boolean z13;
        final String str3;
        int iEszJ2B0a4;
        Function0 function0EszJ2B0a4;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4;
        Function2 function2AXYSYCVY4;
        Integer tintAttrRes;
        androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        int i21;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(quotedMessage, "quotedMessage");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1498024110);
        int i22 = i11 & 1;
        if (i22 != 0) {
            jqavh2 = jqavh;
            i12 = i10 | 6;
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
            i12 |= sFMiYaMK94T.mTWLV(name) ? 32 : 16;
        }
        int i23 = i12;
        if ((i11 & 4) != 0) {
            i23 |= 384;
            i13 = 8;
        } else {
            i13 = 8;
            if ((i10 & 384) == 0) {
                i23 |= sFMiYaMK94T.mTWLV(quotedMessage) ? 256 : 128;
            }
        }
        if ((i11 & 8) != 0) {
            i23 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i23 |= sFMiYaMK94T.mTWLV(tintedDrawable) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) == 0) {
            i14 = 1;
            if ((i10 & 24576) == 0) {
                j12 = j10;
                i23 |= sFMiYaMK94T.bsO5Vo(j12) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            if ((i10 & 196608) == 0) {
                jEszJ2B0a = j11;
                if ((i11 & 32) == 0 || !sFMiYaMK94T.bsO5Vo(jEszJ2B0a)) {
                    i21 = 65536;
                } else {
                    i21 = 131072;
                }
                i23 |= i21;
            } else {
                jEszJ2B0a = j11;
            }
            i15 = i11 & 64;
            if (i15 != 0) {
                i23 |= 1572864;
                str2 = str;
            } else {
                str2 = str;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(str2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i23 |= i16;
                }
            }
            i17 = 128 & i11;
            if (i17 != 0) {
                i23 |= 12582912;
                z11 = z10;
            } else {
                z11 = z10;
                if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i23 |= i18;
                }
            }
            if ((i23 & 4793491) == 4793490 || !sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                    if (i22 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i11 & 32) != 0) {
                        jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.overlayWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                        i23 &= -458753;
                    }
                    if (i15 != 0) {
                        str2 = null;
                    }
                    if (i17 != 0) {
                        i19 = i23;
                        z12 = false;
                    }
                    long j14 = jEszJ2B0a;
                    androidx.compose.ui.JQAVH jqavh4 = jqavh2;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1498024110, i19, -1, "com.paytm.android.chat.ui.components.message.ReplyMessage (ReplyMessage.kt:62)");
                    }
                    f10 = 16;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.CWlPQz9u.eszJ2B0a(jqavh4, androidx.compose.foundation.layout.FsJiNjAN.Min), j14, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10)));
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bIvfTYNl = n1vNRFSd.ivfTYNl();
                    mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bIvfTYNl, mY3jR.q1ORKN(), sFMiYaMK94T, 6);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                    mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                    function2AXYSYCVY = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                    bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR.q1ORKN(), sFMiYaMK94T, 0);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR3);
                    function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    i20 = i19;
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR2.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                    function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                    f11 = i13;
                    int i24 = i20 >> 6;
                    androidx.compose.material.IDClkQ0.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.Wg91SLQ.zDWsfFRp(mY3jR3, 0.0f, i14, null), fxz8mb.GU39Hcg.qLLw0g(4)), r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 6, null)), null, j12, 0L, null, 0.0f, RkdvoZ.eszJ2B0a.eszJ2B0a(), sFMiYaMK94T, (i24 & 896) | 1572864, 58);
                    sFMiYaMK94T.rJCQt16(1251595348);
                    if (z12) {
                        mY3jR4 = mY3jR3;
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, 0.0f, 14, null), fxz8mb.GU39Hcg.qLLw0g(36)), mY3jR.rjljd6i()), "mlp-chat-reply-message-profile-avatar");
                        String strYeAakhkZ = p497q7.Lx1jI.yeAakhkZ(name);
                        Intrinsics.checkNotNullExpressionValue(strYeAakhkZ, "getNameInitials(...)");
                        f12 = f10;
                        com.paytm.android.chat.ui.components.chat.Bv3FS.rjljd6i(jqavhEszJ2B0a2, name, strYeAakhkZ, str2, 0.0f, null, false, sFMiYaMK94T, (i20 & 112) | ((i20 >> 9) & 7168), 112);
                    } else {
                        mY3jR4 = mY3jR3;
                        f12 = f10;
                    }
                    String str4 = str2;
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhELbhX59K = bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(mY3jR4, null, false, 3, null), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(10), 0.0f, 11, null), mY3jR.rjljd6i());
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
                    function0EszJ2B0a3 = mY3jR2.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR2.dUI84());
                    function2AXYSYCVY3 = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR2.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    int i25 = Kc.AAnYcst.textNeutralStrong;
                    long jRtsRj = AppUtilKt.rtsRj(i25, sFMiYaMK94T, 0);
                    androidx.compose.ui.text.ZTkvew3 zTkvew3BsO5Vo = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo();
                    androidx.compose.ui.text.style.AXWzg4r.MY3jR mY3jR6 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a;
                    mY3jR5 = mY3jR4;
                    float f13 = 6;
                    float f14 = 12;
                    androidx.compose.material.HTDmd.aXYSYCVY(name, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f14), 0.0f, 8, null), "mlp-chat-reply-message-name"), jRtsRj, 0L, null, null, null, 0L, null, null, 0L, mY3jR6.aXYSYCVY(), false, 1, 0, null, zTkvew3BsO5Vo, sFMiYaMK94T, (i20 >> 3) & 14, 3120, 55288);
                    androidx.compose.material.HTDmd.aXYSYCVY(quotedMessage, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f14), fxz8mb.GU39Hcg.qLLw0g(f11), 2, null), "mlp-chat-reply-message-quoted-message"), AppUtilKt.rtsRj(i25, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, mY3jR6.aXYSYCVY(), false, 1, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYaMK94T, (i24 & 14) | 48, 3120, 55288);
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.rJCQt16(1115442327);
                    if (tintedDrawable != null) {
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(bcXKTU.eszJ2B0a(mY3jR5, 1.0f, false), fxz8mb.GU39Hcg.qLLw0g(54)), r11p5ikb.GU39Hcg.dUI84(0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 9, null));
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR.yxejkub(), false);
                        iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a3);
                        function0EszJ2B0a4 = mY3jR2.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR2.dUI84());
                        function2AXYSYCVY4 = mY3jR2.aXYSYCVY();
                        if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR2.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        tintAttrRes = tintedDrawable.getTintAttrRes();
                        androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(tintedDrawable.getDrawableRes(), sFMiYaMK94T, 0);
                        sFMiYaMK94T.rJCQt16(1143100637);
                        if (tintAttrRes != null) {
                            cpUzyAXYSYCVY = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(tintAttrRes.intValue(), sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0, 2, null);
                        } else {
                            cpUzyAXYSYCVY = null;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, null, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(bv3FS.dUI84(mY3jR5, mY3jR.ivfTYNl()), fxz8mb.GU39Hcg.qLLw0g(f12)), "mlp-chat-reply-message-type"), null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), 0.0f, cpUzyAXYSYCVY, sFMiYaMK94T, 24624, 40);
                        sFMiYaMK94T.dUI84();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    sFMiYa2 = sFMiYaMK94T;
                    j13 = j14;
                    jqavh3 = jqavh4;
                    z13 = z12;
                    str3 = str4;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    if ((i11 & 32) != 0) {
                        i23 &= -458753;
                    }
                }
                i19 = i23;
                z12 = z11;
                long j15 = jEszJ2B0a;
                androidx.compose.ui.JQAVH jqavh5 = jqavh2;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1498024110, i19, -1, "com.paytm.android.chat.ui.components.message.ReplyMessage (ReplyMessage.kt:62)");
                }
                f10 = 16;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.CWlPQz9u.eszJ2B0a(jqavh5, androidx.compose.foundation.layout.FsJiNjAN.Min), j15, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10)));
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bIvfTYNl2 = n1vNRFSd2.ivfTYNl();
                mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bIvfTYNl2, mY3jR.q1ORKN(), sFMiYaMK94T, 6);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a4);
                mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR2.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR2.dUI84());
                function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR2.osx7Pl0E());
                bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY4 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), mY3jR.q1ORKN(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR3);
                function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                i20 = i19;
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY4, mY3jR2.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR2.dUI84());
                function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR2.osx7Pl0E());
                f11 = i13;
                int i26 = i20 >> 6;
                androidx.compose.material.IDClkQ0.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.Wg91SLQ.zDWsfFRp(mY3jR3, 0.0f, i14, null), fxz8mb.GU39Hcg.qLLw0g(4)), r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 6, null)), null, j12, 0L, null, 0.0f, RkdvoZ.eszJ2B0a.eszJ2B0a(), sFMiYaMK94T, (i26 & 896) | 1572864, 58);
                sFMiYaMK94T.rJCQt16(1251595348);
                if (z12) {
                    mY3jR4 = mY3jR3;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, 0.0f, 14, null), fxz8mb.GU39Hcg.qLLw0g(36)), mY3jR.rjljd6i()), "mlp-chat-reply-message-profile-avatar");
                    String strYeAakhkZ2 = p497q7.Lx1jI.yeAakhkZ(name);
                    Intrinsics.checkNotNullExpressionValue(strYeAakhkZ2, "getNameInitials(...)");
                    f12 = f10;
                    com.paytm.android.chat.ui.components.chat.Bv3FS.rjljd6i(jqavhEszJ2B0a5, name, strYeAakhkZ2, str2, 0.0f, null, false, sFMiYaMK94T, (i20 & 112) | ((i20 >> 9) & 7168), 112);
                } else {
                    mY3jR4 = mY3jR3;
                    f12 = f10;
                }
                String str5 = str2;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhELbhX59K2 = bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(mY3jR4, null, false, 3, null), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(10), 0.0f, 11, null), mY3jR.rjljd6i());
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), mY3jR.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K2);
                function0EszJ2B0a3 = mY3jR2.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a2, mY3jR2.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp7, mY3jR2.dUI84());
                function2AXYSYCVY3 = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E7, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                int i27 = Kc.AAnYcst.textNeutralStrong;
                long jRtsRj2 = AppUtilKt.rtsRj(i27, sFMiYaMK94T, 0);
                androidx.compose.ui.text.ZTkvew3 zTkvew3BsO5Vo2 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo();
                androidx.compose.ui.text.style.AXWzg4r.MY3jR mY3jR7 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a;
                mY3jR5 = mY3jR4;
                float f15 = 6;
                float f16 = 12;
                androidx.compose.material.HTDmd.aXYSYCVY(name, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f15), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f16), 0.0f, 8, null), "mlp-chat-reply-message-name"), jRtsRj2, 0L, null, null, null, 0L, null, null, 0L, mY3jR7.aXYSYCVY(), false, 1, 0, null, zTkvew3BsO5Vo2, sFMiYaMK94T, (i20 >> 3) & 14, 3120, 55288);
                androidx.compose.material.HTDmd.aXYSYCVY(quotedMessage, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f15), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f16), fxz8mb.GU39Hcg.qLLw0g(f11), 2, null), "mlp-chat-reply-message-quoted-message"), AppUtilKt.rtsRj(i27, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, mY3jR7.aXYSYCVY(), false, 1, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYaMK94T, (i26 & 14) | 48, 3120, 55288);
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(1115442327);
                if (tintedDrawable != null) {
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(bcXKTU.eszJ2B0a(mY3jR5, 1.0f, false), fxz8mb.GU39Hcg.qLLw0g(54)), r11p5ikb.GU39Hcg.dUI84(0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 9, null));
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR.yxejkub(), false);
                    iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a6);
                    function0EszJ2B0a4 = mY3jR2.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn2, mY3jR2.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp8, mY3jR2.dUI84());
                    function2AXYSYCVY4 = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    } else {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E8, mY3jR2.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    tintAttrRes = tintedDrawable.getTintAttrRes();
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K2 = yse280u.N1vNRFSd.eLbhX59K(tintedDrawable.getDrawableRes(), sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(1143100637);
                    if (tintAttrRes != null) {
                        cpUzyAXYSYCVY = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(tintAttrRes.intValue(), sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0, 2, null);
                    } else {
                        cpUzyAXYSYCVY = null;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K2, null, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(bv3FS2.dUI84(mY3jR5, mY3jR.ivfTYNl()), fxz8mb.GU39Hcg.qLLw0g(f12)), "mlp-chat-reply-message-type"), null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), 0.0f, cpUzyAXYSYCVY, sFMiYaMK94T, 24624, 40);
                    sFMiYaMK94T.dUI84();
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                sFMiYa2 = sFMiYaMK94T;
                j13 = j15;
                jqavh3 = jqavh5;
                z13 = z12;
                str3 = str5;
            } else {
                sFMiYaMK94T.qLLw0g();
                str3 = str2;
                jqavh3 = jqavh2;
                z13 = z11;
                sFMiYa2 = sFMiYaMK94T;
                j13 = jEszJ2B0a;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.PI2oT3rO
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return IGmZk.eLbhX59K(jqavh3, name, quotedMessage, tintedDrawable, j10, j13, str3, z13, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i23 |= 24576;
        i14 = 1;
        j12 = j10;
        if ((i10 & 196608) == 0) {
            jEszJ2B0a = j11;
            if ((i11 & 32) == 0) {
                i21 = 65536;
            } else {
                i21 = 65536;
            }
            i23 |= i21;
        } else {
            jEszJ2B0a = j11;
        }
        i15 = i11 & 64;
        if (i15 != 0) {
            i23 |= 1572864;
            str2 = str;
        } else {
            str2 = str;
            if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.mTWLV(str2)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i23 |= i16;
            }
        }
        i17 = 128 & i11;
        if (i17 != 0) {
            i23 |= 12582912;
            z11 = z10;
        } else {
            z11 = z10;
            if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.rtsRj(z11)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i23 |= i18;
            }
        }
        if ((i23 & 4793491) == 4793490) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i22 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i11 & 32) != 0) {
                    jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.overlayWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                    i23 &= -458753;
                }
                if (i15 != 0) {
                    str2 = null;
                }
                if (i17 != 0) {
                    i19 = i23;
                    z12 = false;
                } else {
                    i19 = i23;
                    z12 = z11;
                }
            } else {
                if (i22 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i11 & 32) != 0) {
                    jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.overlayWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                    i23 &= -458753;
                }
                if (i15 != 0) {
                    str2 = null;
                }
                if (i17 != 0) {
                    i19 = i23;
                    z12 = false;
                } else {
                    i19 = i23;
                    z12 = z11;
                }
            }
            long j16 = jEszJ2B0a;
            androidx.compose.ui.JQAVH jqavh6 = jqavh2;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1498024110, i19, -1, "com.paytm.android.chat.ui.components.message.ReplyMessage (ReplyMessage.kt:62)");
            }
            f10 = 16;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a7 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.CWlPQz9u.eszJ2B0a(jqavh6, androidx.compose.foundation.layout.FsJiNjAN.Min), j16, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10)));
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bIvfTYNl3 = n1vNRFSd3.ivfTYNl();
            mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY5 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bIvfTYNl3, mY3jR.q1ORKN(), sFMiYaMK94T, 6);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a7);
            mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY5, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR2.dUI84());
            function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR2.osx7Pl0E());
            bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY6 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd3.dUI84(), mY3jR.q1ORKN(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR3);
            function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            i20 = i19;
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY6, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp10, mY3jR2.dUI84());
            function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E10, mY3jR2.osx7Pl0E());
            f11 = i13;
            int i28 = i20 >> 6;
            androidx.compose.material.IDClkQ0.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.Wg91SLQ.zDWsfFRp(mY3jR3, 0.0f, i14, null), fxz8mb.GU39Hcg.qLLw0g(4)), r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 6, null)), null, j12, 0L, null, 0.0f, RkdvoZ.eszJ2B0a.eszJ2B0a(), sFMiYaMK94T, (i28 & 896) | 1572864, 58);
            sFMiYaMK94T.rJCQt16(1251595348);
            if (z12) {
                mY3jR4 = mY3jR3;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a8 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, 0.0f, 14, null), fxz8mb.GU39Hcg.qLLw0g(36)), mY3jR.rjljd6i()), "mlp-chat-reply-message-profile-avatar");
                String strYeAakhkZ3 = p497q7.Lx1jI.yeAakhkZ(name);
                Intrinsics.checkNotNullExpressionValue(strYeAakhkZ3, "getNameInitials(...)");
                f12 = f10;
                com.paytm.android.chat.ui.components.chat.Bv3FS.rjljd6i(jqavhEszJ2B0a8, name, strYeAakhkZ3, str2, 0.0f, null, false, sFMiYaMK94T, (i20 & 112) | ((i20 >> 9) & 7168), 112);
            } else {
                mY3jR4 = mY3jR3;
                f12 = f10;
            }
            String str6 = str2;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K3 = bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(mY3jR4, null, false, 3, null), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(10), 0.0f, 11, null), mY3jR.rjljd6i());
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd3.oZ7qYn(), mY3jR.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K3);
            function0EszJ2B0a3 = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a3, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp11, mY3jR2.dUI84());
            function2AXYSYCVY3 = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E11, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            int i29 = Kc.AAnYcst.textNeutralStrong;
            long jRtsRj3 = AppUtilKt.rtsRj(i29, sFMiYaMK94T, 0);
            androidx.compose.ui.text.ZTkvew3 zTkvew3BsO5Vo3 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo();
            androidx.compose.ui.text.style.AXWzg4r.MY3jR mY3jR8 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a;
            mY3jR5 = mY3jR4;
            float f17 = 6;
            float f18 = 12;
            androidx.compose.material.HTDmd.aXYSYCVY(name, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f17), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f18), 0.0f, 8, null), "mlp-chat-reply-message-name"), jRtsRj3, 0L, null, null, null, 0L, null, null, 0L, mY3jR8.aXYSYCVY(), false, 1, 0, null, zTkvew3BsO5Vo3, sFMiYaMK94T, (i20 >> 3) & 14, 3120, 55288);
            androidx.compose.material.HTDmd.aXYSYCVY(quotedMessage, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f17), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f18), fxz8mb.GU39Hcg.qLLw0g(f11), 2, null), "mlp-chat-reply-message-quoted-message"), AppUtilKt.rtsRj(i29, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, mY3jR8.aXYSYCVY(), false, 1, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYaMK94T, (i28 & 14) | 48, 3120, 55288);
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(1115442327);
            if (tintedDrawable != null) {
                androidx.compose.ui.JQAVH jqavhEszJ2B0a9 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(bcXKTU.eszJ2B0a(mY3jR5, 1.0f, false), fxz8mb.GU39Hcg.qLLw0g(54)), r11p5ikb.GU39Hcg.dUI84(0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 9, null));
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR.yxejkub(), false);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a9);
                function0EszJ2B0a4 = mY3jR2.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn3, mY3jR2.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp12, mY3jR2.dUI84());
                function2AXYSYCVY4 = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                } else {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E12, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                tintAttrRes = tintedDrawable.getTintAttrRes();
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K3 = yse280u.N1vNRFSd.eLbhX59K(tintedDrawable.getDrawableRes(), sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(1143100637);
                if (tintAttrRes != null) {
                    cpUzyAXYSYCVY = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(tintAttrRes.intValue(), sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0, 2, null);
                } else {
                    cpUzyAXYSYCVY = null;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K3, null, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(bv3FS3.dUI84(mY3jR5, mY3jR.ivfTYNl()), fxz8mb.GU39Hcg.qLLw0g(f12)), "mlp-chat-reply-message-type"), null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), 0.0f, cpUzyAXYSYCVY, sFMiYaMK94T, 24624, 40);
                sFMiYaMK94T.dUI84();
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa2 = sFMiYaMK94T;
            j13 = j16;
            jqavh3 = jqavh6;
            z13 = z12;
            str3 = str6;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i22 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i11 & 32) != 0) {
                    jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.overlayWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                    i23 &= -458753;
                }
                if (i15 != 0) {
                    str2 = null;
                }
                if (i17 != 0) {
                    i19 = i23;
                    z12 = false;
                } else {
                    i19 = i23;
                    z12 = z11;
                }
            } else {
                if (i22 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i11 & 32) != 0) {
                    jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.overlayWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                    i23 &= -458753;
                }
                if (i15 != 0) {
                    str2 = null;
                }
                if (i17 != 0) {
                    i19 = i23;
                    z12 = false;
                } else {
                    i19 = i23;
                    z12 = z11;
                }
            }
            long j17 = jEszJ2B0a;
            androidx.compose.ui.JQAVH jqavh7 = jqavh2;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1498024110, i19, -1, "com.paytm.android.chat.ui.components.message.ReplyMessage (ReplyMessage.kt:62)");
            }
            f10 = 16;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a10 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.CWlPQz9u.eszJ2B0a(jqavh7, androidx.compose.foundation.layout.FsJiNjAN.Min), j17, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10)));
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd4 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bIvfTYNl4 = n1vNRFSd4.ivfTYNl();
            mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY7 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bIvfTYNl4, mY3jR.q1ORKN(), sFMiYaMK94T, 6);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a10);
            mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY7, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR2.dUI84());
            function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR2.osx7Pl0E());
            bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY8 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd4.dUI84(), mY3jR.q1ORKN(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR3);
            function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            i20 = i19;
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY8, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp14, mY3jR2.dUI84());
            function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E14, mY3jR2.osx7Pl0E());
            f11 = i13;
            int i210 = i20 >> 6;
            androidx.compose.material.IDClkQ0.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.Wg91SLQ.zDWsfFRp(mY3jR3, 0.0f, i14, null), fxz8mb.GU39Hcg.qLLw0g(4)), r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 6, null)), null, j12, 0L, null, 0.0f, RkdvoZ.eszJ2B0a.eszJ2B0a(), sFMiYaMK94T, (i210 & 896) | 1572864, 58);
            sFMiYaMK94T.rJCQt16(1251595348);
            if (z12) {
                mY3jR4 = mY3jR3;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a11 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, 0.0f, 14, null), fxz8mb.GU39Hcg.qLLw0g(36)), mY3jR.rjljd6i()), "mlp-chat-reply-message-profile-avatar");
                String strYeAakhkZ4 = p497q7.Lx1jI.yeAakhkZ(name);
                Intrinsics.checkNotNullExpressionValue(strYeAakhkZ4, "getNameInitials(...)");
                f12 = f10;
                com.paytm.android.chat.ui.components.chat.Bv3FS.rjljd6i(jqavhEszJ2B0a11, name, strYeAakhkZ4, str2, 0.0f, null, false, sFMiYaMK94T, (i20 & 112) | ((i20 >> 9) & 7168), 112);
            } else {
                mY3jR4 = mY3jR3;
                f12 = f10;
            }
            String str7 = str2;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K4 = bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(mY3jR4, null, false, 3, null), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(10), 0.0f, 11, null), mY3jR.rjljd6i());
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd4.oZ7qYn(), mY3jR.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp15 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K4);
            function0EszJ2B0a3 = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a4, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp15, mY3jR2.dUI84());
            function2AXYSYCVY3 = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E15, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            int i211 = Kc.AAnYcst.textNeutralStrong;
            long jRtsRj4 = AppUtilKt.rtsRj(i211, sFMiYaMK94T, 0);
            androidx.compose.ui.text.ZTkvew3 zTkvew3BsO5Vo4 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo();
            androidx.compose.ui.text.style.AXWzg4r.MY3jR mY3jR9 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a;
            mY3jR5 = mY3jR4;
            float f19 = 6;
            float f110 = 12;
            androidx.compose.material.HTDmd.aXYSYCVY(name, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f19), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f110), 0.0f, 8, null), "mlp-chat-reply-message-name"), jRtsRj4, 0L, null, null, null, 0L, null, null, 0L, mY3jR9.aXYSYCVY(), false, 1, 0, null, zTkvew3BsO5Vo4, sFMiYaMK94T, (i20 >> 3) & 14, 3120, 55288);
            androidx.compose.material.HTDmd.aXYSYCVY(quotedMessage, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f19), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f110), fxz8mb.GU39Hcg.qLLw0g(f11), 2, null), "mlp-chat-reply-message-quoted-message"), AppUtilKt.rtsRj(i211, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, mY3jR9.aXYSYCVY(), false, 1, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYaMK94T, (i210 & 14) | 48, 3120, 55288);
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(1115442327);
            if (tintedDrawable != null) {
                androidx.compose.ui.JQAVH jqavhEszJ2B0a12 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(bcXKTU.eszJ2B0a(mY3jR5, 1.0f, false), fxz8mb.GU39Hcg.qLLw0g(54)), r11p5ikb.GU39Hcg.dUI84(0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 9, null));
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR.yxejkub(), false);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp16 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E16 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a12);
                function0EszJ2B0a4 = mY3jR2.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn4, mY3jR2.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp16, mY3jR2.dUI84());
                function2AXYSYCVY4 = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                } else {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E16, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                tintAttrRes = tintedDrawable.getTintAttrRes();
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K4 = yse280u.N1vNRFSd.eLbhX59K(tintedDrawable.getDrawableRes(), sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(1143100637);
                if (tintAttrRes != null) {
                    cpUzyAXYSYCVY = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(tintAttrRes.intValue(), sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0, 2, null);
                } else {
                    cpUzyAXYSYCVY = null;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K4, null, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(bv3FS4.dUI84(mY3jR5, mY3jR.ivfTYNl()), fxz8mb.GU39Hcg.qLLw0g(f12)), "mlp-chat-reply-message-type"), null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), 0.0f, cpUzyAXYSYCVY, sFMiYaMK94T, 24624, 40);
                sFMiYaMK94T.dUI84();
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa2 = sFMiYaMK94T;
            j13 = j17;
            jqavh3 = jqavh7;
            z13 = z12;
            str3 = str7;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.PI2oT3rO
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return IGmZk.eLbhX59K(jqavh3, name, quotedMessage, tintedDrawable, j10, j13, str3, z13, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(androidx.compose.ui.JQAVH jqavh, String str, String str2, TintedDrawable tintedDrawable, long j10, long j11, String str3, boolean z10, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        aXYSYCVY(jqavh, str, str2, tintedDrawable, j10, j11, str3, z10, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
