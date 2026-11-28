package com.paytm.android.chat.ui.components.message;

import com.paytm.android.chat.ui.screen.NZ3tK;
import com.paytm.android.chat.utils.AppUtilKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class QChIE25g {
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x008f A[PHI: r6 r10
  0x008f: PHI (r6v16 int) = (r6v12 int), (r6v11 int), (r6v17 int) binds: [B:52:0x009f, B:46:0x008b, B:47:0x008d] A[DONT_GENERATE, DONT_INLINE]
  0x008f: PHI (r10v11 long) = (r10v2 long), (r10v1 long), (r10v1 long) binds: [B:52:0x009f, B:46:0x008b, B:47:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:59:0x0100  */
    /* JADX WARN: Code duplicated, block: B:62:0x010c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0110  */
    /* JADX WARN: Code duplicated, block: B:66:0x012f  */
    /* JADX WARN: Code duplicated, block: B:68:0x013d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0166  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:78:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    public static final void eLbhX59K(final String date, long j10, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        long jRtsRj;
        boolean z11;
        long j11;
        boolean z12;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final long j12;
        final boolean z13;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(date, "date");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-457123632);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(date) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            jRtsRj = j10;
            i12 |= ((i11 & 2) == 0 && sFMiYaMK94T.bsO5Vo(jRtsRj)) ? 32 : 16;
        } else {
            jRtsRj = j10;
        }
        int i13 = i11 & 4;
        if (i13 == 0) {
            if ((i10 & 384) == 0) {
                z11 = z10;
                i12 |= sFMiYaMK94T.rtsRj(z11) ? 256 : 128;
            }
            if ((i12 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                    if ((i11 & 2) != 0) {
                        jRtsRj = AppUtilKt.rtsRj(Kc.AAnYcst.backgroundNeutralWeak, sFMiYaMK94T, 0);
                        i12 &= -113;
                    }
                    if (i13 != 0) {
                        j11 = jRtsRj;
                        z12 = false;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-457123632, i12, -1, "com.paytm.android.chat.ui.components.message.DateMessage (DateMessage.kt:37)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 5, null), "mlp-chat-date-item");
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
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
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                    function2AXYSYCVY = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.message.I1KGSb0S
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return QChIE25g.zDWsfFRp((androidx.compose.ui.JQAVH) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    long j13 = j11;
                    sFMiYa2 = sFMiYaMK94T;
                    boolean z14 = z12;
                    androidx.compose.material.HTDmd.aXYSYCVY(date, androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(NZ3tK.vY04b(mY3jR, z12, (Function1) objSgXstV), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(20))), j11, null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(4)), AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), sFMiYa2, i12 & 14, 0, 65528);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j12 = j13;
                    z13 = z14;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    if ((i11 & 2) != 0) {
                        i12 &= -113;
                    }
                }
                j11 = jRtsRj;
                z12 = z11;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-457123632, i12, -1, "com.paytm.android.chat.ui.components.message.DateMessage (DateMessage.kt:37)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), null, false, 3, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 5, null), "mlp-chat-date-item");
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
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR4.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                function2AXYSYCVY = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.message.I1KGSb0S
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return QChIE25g.zDWsfFRp((androidx.compose.ui.JQAVH) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                long j14 = j11;
                sFMiYa2 = sFMiYaMK94T;
                boolean z15 = z12;
                androidx.compose.material.HTDmd.aXYSYCVY(date, androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(NZ3tK.vY04b(mY3jR3, z12, (Function1) objSgXstV), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(20))), j11, null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(4)), AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), sFMiYa2, i12 & 14, 0, 65528);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j12 = j14;
                z13 = z15;
            } else {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
                j12 = jRtsRj;
                z13 = z11;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.UjGBKKw
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return QChIE25g.ivfTYNl(date, j12, z13, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        z11 = z10;
        if ((i12 & 147) == 146) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if ((i11 & 2) != 0) {
                    jRtsRj = AppUtilKt.rtsRj(Kc.AAnYcst.backgroundNeutralWeak, sFMiYaMK94T, 0);
                    i12 &= -113;
                }
                if (i13 != 0) {
                    j11 = jRtsRj;
                    z12 = false;
                } else {
                    j11 = jRtsRj;
                    z12 = z11;
                }
            } else {
                if ((i11 & 2) != 0) {
                    jRtsRj = AppUtilKt.rtsRj(Kc.AAnYcst.backgroundNeutralWeak, sFMiYaMK94T, 0);
                    i12 &= -113;
                }
                if (i13 != 0) {
                    j11 = jRtsRj;
                    z12 = false;
                } else {
                    j11 = jRtsRj;
                    z12 = z11;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-457123632, i12, -1, "com.paytm.android.chat.ui.components.message.DateMessage (DateMessage.kt:37)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR5, 0.0f, 1, null), null, false, 3, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 5, null), "mlp-chat-date-item");
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a3);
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
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR6.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR6.dUI84());
            function2AXYSYCVY = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR6.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.message.I1KGSb0S
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return QChIE25g.zDWsfFRp((androidx.compose.ui.JQAVH) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            long j15 = j11;
            sFMiYa2 = sFMiYaMK94T;
            boolean z16 = z12;
            androidx.compose.material.HTDmd.aXYSYCVY(date, androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(NZ3tK.vY04b(mY3jR5, z12, (Function1) objSgXstV), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(20))), j11, null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(4)), AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), sFMiYa2, i12 & 14, 0, 65528);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            j12 = j15;
            z13 = z16;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if ((i11 & 2) != 0) {
                    jRtsRj = AppUtilKt.rtsRj(Kc.AAnYcst.backgroundNeutralWeak, sFMiYaMK94T, 0);
                    i12 &= -113;
                }
                if (i13 != 0) {
                    j11 = jRtsRj;
                    z12 = false;
                } else {
                    j11 = jRtsRj;
                    z12 = z11;
                }
            } else {
                if ((i11 & 2) != 0) {
                    jRtsRj = AppUtilKt.rtsRj(Kc.AAnYcst.backgroundNeutralWeak, sFMiYaMK94T, 0);
                    i12 &= -113;
                }
                if (i13 != 0) {
                    j11 = jRtsRj;
                    z12 = false;
                } else {
                    j11 = jRtsRj;
                    z12 = z11;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-457123632, i12, -1, "com.paytm.android.chat.ui.components.message.DateMessage (DateMessage.kt:37)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR7 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR7, 0.0f, 1, null), null, false, 3, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 5, null), "mlp-chat-date-item");
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a4);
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
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn4, mY3jR8.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR8.dUI84());
            function2AXYSYCVY = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR8.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.message.I1KGSb0S
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return QChIE25g.zDWsfFRp((androidx.compose.ui.JQAVH) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            long j16 = j11;
            sFMiYa2 = sFMiYaMK94T;
            boolean z17 = z12;
            androidx.compose.material.HTDmd.aXYSYCVY(date, androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(NZ3tK.vY04b(mY3jR7, z12, (Function1) objSgXstV), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(20))), j11, null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(4)), AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), sFMiYa2, i12 & 14, 0, 65528);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            j12 = j16;
            z13 = z17;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.UjGBKKw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QChIE25g.ivfTYNl(date, j12, z13, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(String str, long j10, boolean z10, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        eLbhX59K(str, j10, z10, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.JQAVH zDWsfFRp(androidx.compose.ui.JQAVH conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return androidx.compose.ui.draw.AXWzg4r.aXYSYCVY(conditional, fxz8mb.GU39Hcg.qLLw0g(6), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(20)), false, 0L, 0L, 28, null);
    }
}
