package net.one97.paytm.passbook.consolidatedtags.presentation.component;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.platform.S9Hj6Bxi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class U080F {
    /* JADX WARN: Code duplicated, block: B:30:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x0092  */
    /* JADX WARN: Code duplicated, block: B:41:0x009b  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    public static final void aXYSYCVY(final Function0 onClick, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        final androidx.compose.ui.JQAVH jqavh3;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1622627402);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(onClick) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i12 & 19) == 18 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i13 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1622627402, i12, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SetSpendLimitCta (SetSpendLimitCta.kt:17)");
                }
                net.one97.paytm.design.v3.components.compose.U080F.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_tag_detail_set_spend_limit, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(jqavh3, "net.one97.paytm:id/ts-revamp-set-spend-limit"), 0, 1, false, onClick, 0, null, null, null, sFMiYaMK94T, ((i12 << 15) & 458752) | 3072, 980);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh3 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.SFMiYa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return U080F.eLbhX59K(onClick, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i12 & 19) == 18) {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1622627402, i12, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SetSpendLimitCta (SetSpendLimitCta.kt:17)");
            }
            net.one97.paytm.design.v3.components.compose.U080F.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_tag_detail_set_spend_limit, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(jqavh3, "net.one97.paytm:id/ts-revamp-set-spend-limit"), 0, 1, false, onClick, 0, null, null, null, sFMiYaMK94T, ((i12 << 15) & 458752) | 3072, 980);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1622627402, i12, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SetSpendLimitCta (SetSpendLimitCta.kt:17)");
            }
            net.one97.paytm.design.v3.components.compose.U080F.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_tag_detail_set_spend_limit, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(jqavh3, "net.one97.paytm:id/ts-revamp-set-spend-limit"), 0, 1, false, onClick, 0, null, null, null, sFMiYaMK94T, ((i12 << 15) & 458752) | 3072, 980);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.SFMiYa
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return U080F.eLbhX59K(onClick, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(Function0 function0, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        aXYSYCVY(function0, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
