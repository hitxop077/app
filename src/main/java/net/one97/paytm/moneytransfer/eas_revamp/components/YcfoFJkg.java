package net.one97.paytm.moneytransfer.eas_revamp.components;

import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class YcfoFJkg {
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00da  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:90:0x010a  */
    /* JADX WARN: Code duplicated, block: B:93:0x012c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0137  */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    public static final void eLbhX59K(androidx.compose.ui.JQAVH jqavh, long j10, float f10, float f11, float f12, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        long jUYRSwDm;
        float fQLLw0g;
        int i13;
        float fQLLw0g2;
        int i14;
        float fQLLw0g3;
        androidx.compose.ui.JQAVH jqavh3;
        final long j11;
        final float f13;
        final float f14;
        final float f15;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2002563107);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            jUYRSwDm = j10;
            i12 |= ((i11 & 2) == 0 && sFMiYaMK94T.bsO5Vo(jUYRSwDm)) ? 32 : 16;
        } else {
            jUYRSwDm = j10;
        }
        int i16 = i11 & 4;
        if (i16 == 0) {
            if ((i10 & 384) == 0) {
                fQLLw0g = f10;
                i12 |= sFMiYaMK94T.oyaOvpOs(fQLLw0g) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    fQLLw0g2 = f11;
                    if (sFMiYaMK94T.oyaOvpOs(fQLLw0g2)) {
                        i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i14;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        fQLLw0g3 = f12;
                        int i17 = sFMiYaMK94T.oyaOvpOs(fQLLw0g3) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                        i12 |= i17;
                    } else {
                        fQLLw0g3 = f12;
                    }
                    i12 |= i17;
                } else {
                    fQLLw0g3 = f12;
                }
                if ((i12 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                        if (i15 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 2) != 0) {
                            jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralWeak, sFMiYaMK94T, 0);
                            i12 &= -113;
                        }
                        if (i16 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
                        }
                        if (i13 != 0) {
                            fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(4);
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(fQLLw0g2 / 2);
                        }
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        if ((i11 & 2) != 0) {
                            i12 &= -113;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                        }
                        jqavh3 = jqavh2;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(2002563107, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.GrabberUi (MTBottomsheetWithGrabber.kt:62)");
                    }
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(jqavh3, fQLLw0g), fQLLw0g2), jUYRSwDm, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g3)), sFMiYaMK94T, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    sFMiYaMK94T.qLLw0g();
                    jqavh3 = jqavh2;
                }
                j11 = jUYRSwDm;
                f13 = fQLLw0g;
                f14 = fQLLw0g2;
                f15 = fQLLw0g3;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final androidx.compose.ui.JQAVH jqavh4 = jqavh3;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.DbVfpSJ
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return YcfoFJkg.zDWsfFRp(jqavh4, j11, f13, f14, f15, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            fQLLw0g2 = f11;
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    fQLLw0g3 = f12;
                    if (sFMiYaMK94T.oyaOvpOs(fQLLw0g3)) {
                    }
                    i12 |= i17;
                } else {
                    fQLLw0g3 = f12;
                }
                i12 |= i17;
            } else {
                fQLLw0g3 = f12;
            }
            if ((i12 & 9363) == 9362) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 2) != 0) {
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralWeak, sFMiYaMK94T, 0);
                        i12 &= -113;
                    }
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
                    }
                    if (i13 != 0) {
                        fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(4);
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(fQLLw0g2 / 2);
                    }
                } else {
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 2) != 0) {
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralWeak, sFMiYaMK94T, 0);
                        i12 &= -113;
                    }
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
                    }
                    if (i13 != 0) {
                        fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(4);
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(fQLLw0g2 / 2);
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2002563107, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.GrabberUi (MTBottomsheetWithGrabber.kt:62)");
                }
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(jqavh3, fQLLw0g), fQLLw0g2), jUYRSwDm, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g3)), sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 2) != 0) {
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralWeak, sFMiYaMK94T, 0);
                        i12 &= -113;
                    }
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
                    }
                    if (i13 != 0) {
                        fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(4);
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(fQLLw0g2 / 2);
                    }
                } else {
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 2) != 0) {
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralWeak, sFMiYaMK94T, 0);
                        i12 &= -113;
                    }
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
                    }
                    if (i13 != 0) {
                        fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(4);
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(fQLLw0g2 / 2);
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2002563107, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.GrabberUi (MTBottomsheetWithGrabber.kt:62)");
                }
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(jqavh3, fQLLw0g), fQLLw0g2), jUYRSwDm, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g3)), sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            j11 = jUYRSwDm;
            f13 = fQLLw0g;
            f14 = fQLLw0g2;
            f15 = fQLLw0g3;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.DbVfpSJ
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return YcfoFJkg.zDWsfFRp(jqavh5, j11, f13, f14, f15, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        fQLLw0g = f10;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                fQLLw0g2 = f11;
                if (sFMiYaMK94T.oyaOvpOs(fQLLw0g2)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    fQLLw0g3 = f12;
                    if (sFMiYaMK94T.oyaOvpOs(fQLLw0g3)) {
                    }
                    i12 |= i17;
                } else {
                    fQLLw0g3 = f12;
                }
                i12 |= i17;
            } else {
                fQLLw0g3 = f12;
            }
            if ((i12 & 9363) == 9362) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 2) != 0) {
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralWeak, sFMiYaMK94T, 0);
                        i12 &= -113;
                    }
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
                    }
                    if (i13 != 0) {
                        fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(4);
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(fQLLw0g2 / 2);
                    }
                } else {
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 2) != 0) {
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralWeak, sFMiYaMK94T, 0);
                        i12 &= -113;
                    }
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
                    }
                    if (i13 != 0) {
                        fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(4);
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(fQLLw0g2 / 2);
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2002563107, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.GrabberUi (MTBottomsheetWithGrabber.kt:62)");
                }
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(jqavh3, fQLLw0g), fQLLw0g2), jUYRSwDm, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g3)), sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 2) != 0) {
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralWeak, sFMiYaMK94T, 0);
                        i12 &= -113;
                    }
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
                    }
                    if (i13 != 0) {
                        fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(4);
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(fQLLw0g2 / 2);
                    }
                } else {
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 2) != 0) {
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralWeak, sFMiYaMK94T, 0);
                        i12 &= -113;
                    }
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
                    }
                    if (i13 != 0) {
                        fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(4);
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(fQLLw0g2 / 2);
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2002563107, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.GrabberUi (MTBottomsheetWithGrabber.kt:62)");
                }
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(jqavh3, fQLLw0g), fQLLw0g2), jUYRSwDm, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g3)), sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            j11 = jUYRSwDm;
            f13 = fQLLw0g;
            f14 = fQLLw0g2;
            f15 = fQLLw0g3;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.DbVfpSJ
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return YcfoFJkg.zDWsfFRp(jqavh6, j11, f13, f14, f15, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        fQLLw0g2 = f11;
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                fQLLw0g3 = f12;
                if (sFMiYaMK94T.oyaOvpOs(fQLLw0g3)) {
                }
                i12 |= i17;
            } else {
                fQLLw0g3 = f12;
            }
            i12 |= i17;
        } else {
            fQLLw0g3 = f12;
        }
        if ((i12 & 9363) == 9362) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 2) != 0) {
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralWeak, sFMiYaMK94T, 0);
                    i12 &= -113;
                }
                if (i16 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
                }
                if (i13 != 0) {
                    fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(4);
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(fQLLw0g2 / 2);
                }
            } else {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 2) != 0) {
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralWeak, sFMiYaMK94T, 0);
                    i12 &= -113;
                }
                if (i16 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
                }
                if (i13 != 0) {
                    fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(4);
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(fQLLw0g2 / 2);
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2002563107, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.GrabberUi (MTBottomsheetWithGrabber.kt:62)");
            }
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(jqavh3, fQLLw0g), fQLLw0g2), jUYRSwDm, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g3)), sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 2) != 0) {
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralWeak, sFMiYaMK94T, 0);
                    i12 &= -113;
                }
                if (i16 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
                }
                if (i13 != 0) {
                    fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(4);
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(fQLLw0g2 / 2);
                }
            } else {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 2) != 0) {
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralWeak, sFMiYaMK94T, 0);
                    i12 &= -113;
                }
                if (i16 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
                }
                if (i13 != 0) {
                    fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(4);
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(fQLLw0g2 / 2);
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2002563107, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.GrabberUi (MTBottomsheetWithGrabber.kt:62)");
            }
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(jqavh3, fQLLw0g), fQLLw0g2), jUYRSwDm, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g3)), sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        j11 = jUYRSwDm;
        f13 = fQLLw0g;
        f14 = fQLLw0g2;
        f15 = fQLLw0g3;
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final androidx.compose.ui.JQAVH jqavh7 = jqavh3;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.DbVfpSJ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return YcfoFJkg.zDWsfFRp(jqavh7, j11, f13, f14, f15, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void ivfTYNl(androidx.compose.ui.JQAVH jqavh, final Function2 content, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        final androidx.compose.ui.JQAVH jqavh3;
        Intrinsics.checkNotNullParameter(content, "content");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-651840712);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(content) ? 32 : 16;
        }
        int i14 = i12;
        if ((i14 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh3 = jqavh2;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-651840712, i14, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.MTBottomSheetWithGrabber (MTBottomsheetWithGrabber.kt:33)");
            }
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI84 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84();
            float f10 = 16;
            float f11 = 12;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.VaiTyLF.osx7Pl0E(androidx.compose.ui.input.nestedscroll.RFQ3AA8.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null), androidx.compose.ui.platform.FtzTzIH2.oZ7qYn(null, sFMiYaMK94T, 0, 1), null, 2, null), androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1), false, null, false, 14, null), r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 12, null)), C7hy1o.uYRSwDm(Kc.AAnYcst.surface2, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 12, null)), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, 13, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), aAnYcstDUI84, sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            jqavh3 = jqavh4;
            eLbhX59K(null, 0L, 0.0f, 0.0f, 0.0f, sFMiYaMK94T, 0, 31);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
            content.invoke(sFMiYaMK94T, Integer.valueOf((i14 >> 3) & 14));
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Mck3C6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return YcfoFJkg.osx7Pl0E(jqavh3, content, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit osx7Pl0E(androidx.compose.ui.JQAVH jqavh, Function2 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        ivfTYNl(jqavh, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(androidx.compose.ui.JQAVH jqavh, long j10, float f10, float f11, float f12, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        eLbhX59K(jqavh, j10, f10, f11, f12, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
