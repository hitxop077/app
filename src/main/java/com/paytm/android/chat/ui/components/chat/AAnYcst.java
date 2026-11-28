package com.paytm.android.chat.ui.components.chat;

import androidx.compose.material.HTDmd;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.S9Hj6Bxi;
import androidx.compose.ui.text.ZTkvew3;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AAnYcst {
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c5 A[PHI: r7 r8
  0x00c5: PHI (r7v19 int) = (r7v15 int), (r7v15 int), (r7v20 int) binds: [B:73:0x00cf, B:67:0x00c1, B:68:0x00c3] A[DONT_GENERATE, DONT_INLINE]
  0x00c5: PHI (r8v13 androidx.compose.ui.JQAVH) = (r8v3 androidx.compose.ui.JQAVH), (r8v2 androidx.compose.ui.JQAVH), (r8v2 androidx.compose.ui.JQAVH) binds: [B:73:0x00cf, B:67:0x00c1, B:68:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:80:0x0137  */
    /* JADX WARN: Code duplicated, block: B:83:0x0143  */
    /* JADX WARN: Code duplicated, block: B:84:0x0147  */
    /* JADX WARN: Code duplicated, block: B:87:0x0166  */
    /* JADX WARN: Code duplicated, block: B:89:0x0174  */
    /* JADX WARN: Code duplicated, block: B:92:0x0200  */
    /* JADX WARN: Code duplicated, block: B:96:0x020d  */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    public static final void aXYSYCVY(final String initials, androidx.compose.ui.JQAVH jqavh, ZTkvew3 zTkvew3, final long j10, final long j11, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        ZTkvew3 zTkvew4;
        long j12;
        int i13;
        int i14;
        ZTkvew3 zTkvew3ETQUrp;
        androidx.compose.ui.JQAVH jqavh3;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final ZTkvew3 zTkvew5;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(initials, "initials");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(286557283);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(initials) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i10 & 384) == 0) {
                if ((i11 & 4) == 0) {
                    zTkvew4 = zTkvew3;
                    int i16 = sFMiYaMK94T.mTWLV(zTkvew4) ? 256 : 128;
                    i12 |= i16;
                } else {
                    zTkvew4 = zTkvew3;
                }
                i12 |= i16;
            } else {
                zTkvew4 = zTkvew3;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
                j12 = j10;
            } else {
                j12 = j10;
                if ((i10 & 3072) == 0) {
                    if (sFMiYaMK94T.bsO5Vo(j12)) {
                        i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i13 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i13;
                }
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.bsO5Vo(j11)) {
                    i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i14 = 8192;
                }
                i12 |= i14;
            }
            if ((i12 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                    if (i15 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        zTkvew3ETQUrp = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eTQUrp();
                        jqavh3 = jqavh2;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(286557283, i12, -1, "com.paytm.android.chat.ui.components.chat.ChatHead (ChatHead.kt:39)");
                    }
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, r11p5ikb.GU39Hcg.oZ7qYn()), j11, null, 2, null), "chat-profile-avatar-with-initials");
                    UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 54);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                    function2AXYSYCVY = mY3jR.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    ZTkvew3 zTkvew6 = zTkvew3ETQUrp;
                    androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.aXYSYCVY(initials, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZTkvew3.ivfTYNl(zTkvew3ETQUrp, j12, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa2, i12 & 14, 0, 65534);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    zTkvew5 = zTkvew6;
                    jqavh4 = jqavh5;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                }
                jqavh3 = jqavh2;
                zTkvew3ETQUrp = zTkvew4;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(286557283, i12, -1, "com.paytm.android.chat.ui.components.chat.ChatHead (ChatHead.kt:39)");
                }
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, r11p5ikb.GU39Hcg.oZ7qYn()), j11, null, 2, null), "chat-profile-avatar-with-initials");
                UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                ZTkvew3 zTkvew7 = zTkvew3ETQUrp;
                androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(initials, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZTkvew3.ivfTYNl(zTkvew3ETQUrp, j12, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa2, i12 & 14, 0, 65534);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                zTkvew5 = zTkvew7;
                jqavh4 = jqavh6;
            } else {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
                jqavh4 = jqavh2;
                zTkvew5 = zTkvew4;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.MY3jR
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AAnYcst.eLbhX59K(initials, jqavh4, zTkvew5, j10, j11, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i10 & 384) == 0) {
            if ((i11 & 4) == 0) {
                zTkvew4 = zTkvew3;
                if (sFMiYaMK94T.mTWLV(zTkvew4)) {
                }
                i12 |= i16;
            } else {
                zTkvew4 = zTkvew3;
            }
            i12 |= i16;
        } else {
            zTkvew4 = zTkvew3;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
            j12 = j10;
        } else {
            j12 = j10;
            if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.bsO5Vo(j12)) {
                    i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i13 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i13;
            }
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if (sFMiYaMK94T.bsO5Vo(j11)) {
                i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i14 = 8192;
            }
            i12 |= i14;
        }
        if ((i12 & 9363) == 9362) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i15 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    zTkvew3ETQUrp = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eTQUrp();
                    jqavh3 = jqavh2;
                } else {
                    jqavh3 = jqavh2;
                    zTkvew3ETQUrp = zTkvew4;
                }
            } else {
                if (i15 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    zTkvew3ETQUrp = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eTQUrp();
                    jqavh3 = jqavh2;
                } else {
                    jqavh3 = jqavh2;
                    zTkvew3ETQUrp = zTkvew4;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(286557283, i12, -1, "com.paytm.android.chat.ui.components.chat.ChatHead (ChatHead.kt:39)");
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, r11p5ikb.GU39Hcg.oZ7qYn()), j11, null, 2, null), "chat-profile-avatar-with-initials");
            UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a3);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            ZTkvew3 zTkvew8 = zTkvew3ETQUrp;
            androidx.compose.ui.JQAVH jqavh7 = jqavh3;
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.aXYSYCVY(initials, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZTkvew3.ivfTYNl(zTkvew3ETQUrp, j12, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa2, i12 & 14, 0, 65534);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            zTkvew5 = zTkvew8;
            jqavh4 = jqavh7;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i15 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    zTkvew3ETQUrp = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eTQUrp();
                    jqavh3 = jqavh2;
                } else {
                    jqavh3 = jqavh2;
                    zTkvew3ETQUrp = zTkvew4;
                }
            } else {
                if (i15 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    zTkvew3ETQUrp = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eTQUrp();
                    jqavh3 = jqavh2;
                } else {
                    jqavh3 = jqavh2;
                    zTkvew3ETQUrp = zTkvew4;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(286557283, i12, -1, "com.paytm.android.chat.ui.components.chat.ChatHead (ChatHead.kt:39)");
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, r11p5ikb.GU39Hcg.oZ7qYn()), j11, null, 2, null), "chat-profile-avatar-with-initials");
            UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a4);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a4, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR4.dUI84());
            function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            ZTkvew3 zTkvew9 = zTkvew3ETQUrp;
            androidx.compose.ui.JQAVH jqavh8 = jqavh3;
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.aXYSYCVY(initials, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZTkvew3.ivfTYNl(zTkvew3ETQUrp, j12, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa2, i12 & 14, 0, 65534);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            zTkvew5 = zTkvew9;
            jqavh4 = jqavh8;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.MY3jR
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AAnYcst.eLbhX59K(initials, jqavh4, zTkvew5, j10, j11, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(String str, androidx.compose.ui.JQAVH jqavh, ZTkvew3 zTkvew3, long j10, long j11, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        aXYSYCVY(str, jqavh, zTkvew3, j10, j11, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
