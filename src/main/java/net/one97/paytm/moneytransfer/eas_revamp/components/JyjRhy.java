package net.one97.paytm.moneytransfer.eas_revamp.components;

import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class JyjRhy {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ androidx.compose.ui.JQAVH vo5p9AUA;

        public MY3jR(String str, androidx.compose.ui.JQAVH jqavh) {
            this.njNibPNp = str;
            this.vo5p9AUA = jqavh;
        }

        public final void eszJ2B0a(androidx.compose.foundation.layout.Lx1jI Bitmap, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(Bitmap, "$this$Bitmap");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(912341584, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.FallbackBankImage.<anonymous> (FallbackBankImage.kt:29)");
            }
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.moneytransfer.NUIvmoc.ic_mt_default_bank, sFMiYa, 0), this.njNibPNp, this.vo5p9AUA, null, null, 0.0f, null, sFMiYa, 0, 120);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.Lx1jI) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    /* JADX WARN: Code duplicated, block: B:56:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00da  */
    /* JADX WARN: Code duplicated, block: B:78:0x017e  */
    /* JADX WARN: Code duplicated, block: B:82:0x018a  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public static final void eLbhX59K(final androidx.compose.ui.JQAVH modifier, Integer num, final String str, String str2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        Integer num2;
        int i13;
        int i14;
        String str3;
        int i15;
        Integer num3;
        String str4;
        String str5;
        final String str6;
        final Integer num4;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2093281962);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(modifier) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 == 0) {
            if ((i10 & 48) == 0) {
                num2 = num;
                i12 |= sFMiYaMK94T.mTWLV(num2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
            } else if ((i10 & 384) == 0) {
                if (sFMiYaMK94T.mTWLV(str)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            i14 = i11 & 8;
            if (i14 != 0) {
                if ((i10 & 3072) == 0) {
                    str3 = str2;
                    if (sFMiYaMK94T.mTWLV(str3)) {
                        i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i15;
                }
                if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i16 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i14 != 0) {
                        str3 = null;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2093281962, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.FallbackBankImage (FallbackBankImage.kt:15)");
                    }
                    if (num3 != null) {
                        sFMiYaMK94T.rJCQt16(211816803);
                        androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(num3.intValue(), sFMiYaMK94T, (i12 >> 3) & 14);
                        int i17 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                        str5 = str3;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i17, 120);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        str4 = str3;
                        if (str != null || StringsKt.isBlank(str)) {
                            sFMiYaMK94T.rJCQt16(212610000);
                            int i18 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                            str5 = str4;
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.moneytransfer.NUIvmoc.ic_mt_default_bank, sFMiYaMK94T, 0), str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i18, 120);
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(212056092);
                            com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
                            String str7 = str4 == null ? "" : str4;
                            androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
                            sFMiYaMK94T.rJCQt16(-1101535930);
                            Object objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Kb9URZ
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return JyjRhy.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            hicDZW.oZ7qYn(str, null, (Function1) objSgXstV, str7, modifier, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(912341584, true, new MY3jR(str4, modifier), sFMiYaMK94T, 54), null, lx1jIEszJ2B0a, 0.0f, null, null, sFMiYaMK94T, ((i12 >> 6) & 14) | 102236544 | ((i12 << 12) & 57344), com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3746);
                            sFMiYaMK94T = sFMiYaMK94T;
                            sFMiYaMK94T.uYRSwDm();
                            str5 = str4;
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str6 = str5;
                    num4 = num3;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    num4 = num2;
                    str6 = str3;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.QwG7ExJ
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JyjRhy.ivfTYNl(modifier, num4, str, str6, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            str3 = str2;
            if ((i12 & 1171) == 1170) {
                if (i16 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                if (i14 != 0) {
                    str3 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2093281962, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.FallbackBankImage (FallbackBankImage.kt:15)");
                }
                if (num3 != null) {
                    sFMiYaMK94T.rJCQt16(211816803);
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K2 = yse280u.N1vNRFSd.eLbhX59K(num3.intValue(), sFMiYaMK94T, (i12 >> 3) & 14);
                    int i19 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                    str5 = str3;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K2, str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i19, 120);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    str4 = str3;
                    if (str != null) {
                        sFMiYaMK94T.rJCQt16(212610000);
                        int i110 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                        str5 = str4;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.moneytransfer.NUIvmoc.ic_mt_default_bank, sFMiYaMK94T, 0), str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i110, 120);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(212610000);
                        int i111 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                        str5 = str4;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.moneytransfer.NUIvmoc.ic_mt_default_bank, sFMiYaMK94T, 0), str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i111, 120);
                        sFMiYaMK94T.uYRSwDm();
                    }
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str6 = str5;
                num4 = num3;
            } else {
                if (i16 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                if (i14 != 0) {
                    str3 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2093281962, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.FallbackBankImage (FallbackBankImage.kt:15)");
                }
                if (num3 != null) {
                    sFMiYaMK94T.rJCQt16(211816803);
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K3 = yse280u.N1vNRFSd.eLbhX59K(num3.intValue(), sFMiYaMK94T, (i12 >> 3) & 14);
                    int i112 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                    str5 = str3;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K3, str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i112, 120);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    str4 = str3;
                    if (str != null) {
                        sFMiYaMK94T.rJCQt16(212610000);
                        int i113 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                        str5 = str4;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.moneytransfer.NUIvmoc.ic_mt_default_bank, sFMiYaMK94T, 0), str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i113, 120);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(212610000);
                        int i114 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                        str5 = str4;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.moneytransfer.NUIvmoc.ic_mt_default_bank, sFMiYaMK94T, 0), str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i114, 120);
                        sFMiYaMK94T.uYRSwDm();
                    }
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str6 = str5;
                num4 = num3;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.QwG7ExJ
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JyjRhy.ivfTYNl(modifier, num4, str, str6, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        num2 = num;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            if (sFMiYaMK94T.mTWLV(str)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        i14 = i11 & 8;
        if (i14 != 0) {
            if ((i10 & 3072) == 0) {
                str3 = str2;
                if (sFMiYaMK94T.mTWLV(str3)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i15;
            }
            if ((i12 & 1171) == 1170) {
                if (i16 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                if (i14 != 0) {
                    str3 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2093281962, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.FallbackBankImage (FallbackBankImage.kt:15)");
                }
                if (num3 != null) {
                    sFMiYaMK94T.rJCQt16(211816803);
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K4 = yse280u.N1vNRFSd.eLbhX59K(num3.intValue(), sFMiYaMK94T, (i12 >> 3) & 14);
                    int i115 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                    str5 = str3;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K4, str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i115, 120);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    str4 = str3;
                    if (str != null) {
                        sFMiYaMK94T.rJCQt16(212610000);
                        int i116 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                        str5 = str4;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.moneytransfer.NUIvmoc.ic_mt_default_bank, sFMiYaMK94T, 0), str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i116, 120);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(212610000);
                        int i117 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                        str5 = str4;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.moneytransfer.NUIvmoc.ic_mt_default_bank, sFMiYaMK94T, 0), str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i117, 120);
                        sFMiYaMK94T.uYRSwDm();
                    }
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str6 = str5;
                num4 = num3;
            } else {
                if (i16 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                if (i14 != 0) {
                    str3 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2093281962, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.FallbackBankImage (FallbackBankImage.kt:15)");
                }
                if (num3 != null) {
                    sFMiYaMK94T.rJCQt16(211816803);
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K5 = yse280u.N1vNRFSd.eLbhX59K(num3.intValue(), sFMiYaMK94T, (i12 >> 3) & 14);
                    int i118 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                    str5 = str3;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K5, str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i118, 120);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    str4 = str3;
                    if (str != null) {
                        sFMiYaMK94T.rJCQt16(212610000);
                        int i119 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                        str5 = str4;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.moneytransfer.NUIvmoc.ic_mt_default_bank, sFMiYaMK94T, 0), str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i119, 120);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(212610000);
                        int i1110 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                        str5 = str4;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.moneytransfer.NUIvmoc.ic_mt_default_bank, sFMiYaMK94T, 0), str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i1110, 120);
                        sFMiYaMK94T.uYRSwDm();
                    }
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str6 = str5;
                num4 = num3;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.QwG7ExJ
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JyjRhy.ivfTYNl(modifier, num4, str, str6, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        str3 = str2;
        if ((i12 & 1171) == 1170) {
            if (i16 != 0) {
                num3 = null;
            } else {
                num3 = num2;
            }
            if (i14 != 0) {
                str3 = null;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2093281962, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.FallbackBankImage (FallbackBankImage.kt:15)");
            }
            if (num3 != null) {
                sFMiYaMK94T.rJCQt16(211816803);
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K6 = yse280u.N1vNRFSd.eLbhX59K(num3.intValue(), sFMiYaMK94T, (i12 >> 3) & 14);
                int i1111 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                str5 = str3;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K6, str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i1111, 120);
                sFMiYaMK94T.uYRSwDm();
            } else {
                str4 = str3;
                if (str != null) {
                    sFMiYaMK94T.rJCQt16(212610000);
                    int i1112 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                    str5 = str4;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.moneytransfer.NUIvmoc.ic_mt_default_bank, sFMiYaMK94T, 0), str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i1112, 120);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(212610000);
                    int i1113 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                    str5 = str4;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.moneytransfer.NUIvmoc.ic_mt_default_bank, sFMiYaMK94T, 0), str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i1113, 120);
                    sFMiYaMK94T.uYRSwDm();
                }
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str6 = str5;
            num4 = num3;
        } else {
            if (i16 != 0) {
                num3 = null;
            } else {
                num3 = num2;
            }
            if (i14 != 0) {
                str3 = null;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2093281962, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.FallbackBankImage (FallbackBankImage.kt:15)");
            }
            if (num3 != null) {
                sFMiYaMK94T.rJCQt16(211816803);
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K7 = yse280u.N1vNRFSd.eLbhX59K(num3.intValue(), sFMiYaMK94T, (i12 >> 3) & 14);
                int i1114 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                str5 = str3;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K7, str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i1114, 120);
                sFMiYaMK94T.uYRSwDm();
            } else {
                str4 = str3;
                if (str != null) {
                    sFMiYaMK94T.rJCQt16(212610000);
                    int i1115 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                    str5 = str4;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.moneytransfer.NUIvmoc.ic_mt_default_bank, sFMiYaMK94T, 0), str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i1115, 120);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(212610000);
                    int i1116 = ((i12 >> 6) & 112) | ((i12 << 6) & 896);
                    str5 = str4;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.moneytransfer.NUIvmoc.ic_mt_default_bank, sFMiYaMK94T, 0), str5, modifier, null, null, 0.0f, null, sFMiYaMK94T, i1116, 120);
                    sFMiYaMK94T.uYRSwDm();
                }
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str6 = str5;
            num4 = num3;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.QwG7ExJ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JyjRhy.ivfTYNl(modifier, num4, str, str6, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(androidx.compose.ui.JQAVH jqavh, Integer num, String str, String str2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        eLbhX59K(jqavh, num, str, str2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR zDWsfFRp(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.e13FQ6(true).asrpyB(false);
    }
}
