package com.paytm.android.chat.ui.components.common;

import android.content.Context;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.graphics.ZwLPSrZ;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class RkdvoZ {
    /* JADX WARN: Code duplicated, block: B:104:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x013a  */
    /* JADX WARN: Code duplicated, block: B:106:0x013d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0141  */
    /* JADX WARN: Code duplicated, block: B:110:0x0146  */
    /* JADX WARN: Code duplicated, block: B:112:0x0158  */
    /* JADX WARN: Code duplicated, block: B:115:0x0168  */
    /* JADX WARN: Code duplicated, block: B:116:0x0170  */
    /* JADX WARN: Code duplicated, block: B:118:0x0173  */
    /* JADX WARN: Code duplicated, block: B:120:0x017c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0180  */
    /* JADX WARN: Code duplicated, block: B:123:0x0184  */
    /* JADX WARN: Code duplicated, block: B:124:0x0186  */
    /* JADX WARN: Code duplicated, block: B:127:0x018e  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:132:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:140:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:145:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:149:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:152:0x021b  */
    /* JADX WARN: Code duplicated, block: B:153:0x0245  */
    /* JADX WARN: Code duplicated, block: B:155:0x0248  */
    /* JADX WARN: Code duplicated, block: B:156:0x0272  */
    /* JADX WARN: Code duplicated, block: B:159:0x0284  */
    /* JADX WARN: Code duplicated, block: B:163:0x0293  */
    /* JADX WARN: Code duplicated, block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00be  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:90:0x0101  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:94:0x010f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0112  */
    /* JADX WARN: Code duplicated, block: B:99:0x0122  */
    public static final void eLbhX59K(final String imageUrl, androidx.compose.ui.graphics.painter.LNd998w lNd998w, final String contentDescription, androidx.compose.ui.JQAVH jqavh, Function1 function1, androidx.compose.ui.RFQ3AA8 rfq3aa8, androidx.compose.ui.layout.Lx1jI lx1jI, float f10, CpUzy cpUzy, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.graphics.painter.LNd998w lNd998w2;
        int i13;
        int i14;
        androidx.compose.ui.JQAVH jqavh2;
        int i15;
        int i16;
        Function1 function2;
        int i17;
        int i18;
        androidx.compose.ui.RFQ3AA8 rfq3aa9;
        int i19;
        int i20;
        androidx.compose.ui.layout.Lx1jI lx1jIIvfTYNl;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        androidx.compose.ui.graphics.painter.LNd998w lNd998w3;
        androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl;
        float f11;
        CpUzy cpUzy2;
        Context context;
        int i26;
        boolean zANB31q;
        Object objSgXstV;
        Object obj;
        ZwLPSrZ zwLPSrZIvfTYNl;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh3;
        final androidx.compose.ui.graphics.painter.LNd998w lNd998w4;
        final CpUzy cpUzy3;
        final float f12;
        final androidx.compose.ui.layout.Lx1jI lx1jI2;
        final androidx.compose.ui.RFQ3AA8 rfq3aa10;
        Object objSgXstV2;
        final Function1 function3;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(571316114);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(imageUrl) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i27 = i11 & 2;
        if (i27 == 0) {
            if ((i10 & 48) == 0) {
                lNd998w2 = lNd998w;
                i12 |= sFMiYaMK94T.aNB31q(lNd998w2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
            } else if ((i10 & 384) == 0) {
                if (sFMiYaMK94T.mTWLV(contentDescription)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            i14 = i11 & 8;
            if (i14 != 0) {
                if ((i10 & 3072) == 0) {
                    jqavh2 = jqavh;
                    if (sFMiYaMK94T.mTWLV(jqavh2)) {
                        i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i15;
                }
                i16 = i11 & 16;
                if (i16 != 0) {
                    if ((i10 & 24576) == 0) {
                        function2 = function1;
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i17 = 8192;
                        }
                        i12 |= i17;
                    }
                    i18 = i11 & 32;
                    if (i18 != 0) {
                        i12 |= 196608;
                        rfq3aa9 = rfq3aa8;
                    } else {
                        rfq3aa9 = rfq3aa8;
                        if ((i10 & 196608) == 0) {
                            if (sFMiYaMK94T.mTWLV(rfq3aa9)) {
                                i19 = 131072;
                            } else {
                                i19 = 65536;
                            }
                            i12 |= i19;
                        }
                    }
                    i20 = i11 & 64;
                    if (i20 != 0) {
                        i12 |= 1572864;
                        lx1jIIvfTYNl = lx1jI;
                    } else {
                        lx1jIIvfTYNl = lx1jI;
                        if ((i10 & 1572864) == 0) {
                            if (sFMiYaMK94T.mTWLV(lx1jIIvfTYNl)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i12 |= i21;
                        }
                    }
                    i22 = i11 & 128;
                    if (i22 != 0) {
                        i12 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        if (sFMiYaMK94T.oyaOvpOs(f10)) {
                            i23 = 8388608;
                        } else {
                            i23 = 4194304;
                        }
                        i12 |= i23;
                    }
                    i24 = i11 & 256;
                    if (i24 != 0) {
                        if ((i10 & 100663296) == 0) {
                            if (sFMiYaMK94T.mTWLV(cpUzy)) {
                                i25 = 67108864;
                            } else {
                                i25 = 33554432;
                            }
                            i12 |= i25;
                        }
                        if ((i12 & 38347923) == 38347922 || !sFMiYaMK94T.aXYSYCVY()) {
                            if (i27 != 0) {
                                lNd998w3 = null;
                            } else {
                                lNd998w3 = lNd998w2;
                            }
                            if (i14 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i16 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV2 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV2);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                function2 = (Function1) objSgXstV2;
                            }
                            if (i18 != 0) {
                                rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                            } else {
                                rfq3aa8IvfTYNl = rfq3aa9;
                            }
                            if (i20 != 0) {
                                lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                            }
                            if (i22 != 0) {
                                f11 = 1.0f;
                            } else {
                                f11 = f10;
                            }
                            if (i24 != 0) {
                                cpUzy2 = null;
                            } else {
                                cpUzy2 = cpUzy;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                            }
                            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                            i26 = i12 >> 6;
                            int i28 = ((i12 << 3) & 112) | (i26 & 896);
                            sFMiYaMK94T.rJCQt16(-1344466369);
                            sFMiYaMK94T.rJCQt16(-1746271574);
                            zANB31q = ((((i28 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i28 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i28 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i28 & 384) == 256);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (!zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                obj = null;
                                objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            } else {
                                obj = null;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            QwG7ExJ qwG7ExJYxejkub = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                            sFMiYaMK94T.uYRSwDm();
                            zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub);
                            if (zwLPSrZIvfTYNl != null) {
                                sFMiYaMK94T.rJCQt16(-876415672);
                                int i29 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                                sFMiYa2 = sFMiYaMK94T;
                                jqavh3 = jqavh2;
                                androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i29, 128);
                                sFMiYa2.uYRSwDm();
                                lNd998w4 = lNd998w3;
                            } else {
                                sFMiYa2 = sFMiYaMK94T;
                                if (lNd998w3 != null) {
                                    sFMiYa2.rJCQt16(-876278683);
                                    int i30 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                                    jqavh3 = jqavh2;
                                    lNd998w4 = lNd998w3;
                                    androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i30, 0);
                                    sFMiYa2 = sFMiYa2;
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    jqavh3 = jqavh2;
                                    lNd998w4 = lNd998w3;
                                    sFMiYa2.rJCQt16(-876083600);
                                    sFMiYa2.uYRSwDm();
                                }
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            cpUzy3 = cpUzy2;
                            f12 = f11;
                            lx1jI2 = lx1jIIvfTYNl;
                            rfq3aa10 = rfq3aa8IvfTYNl;
                        } else {
                            sFMiYaMK94T.qLLw0g();
                            f12 = f10;
                            lNd998w4 = lNd998w2;
                            jqavh3 = jqavh2;
                            lx1jI2 = lx1jIIvfTYNl;
                            rfq3aa10 = rfq3aa9;
                            sFMiYa2 = sFMiYaMK94T;
                            cpUzy3 = cpUzy;
                        }
                        function3 = function2;
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.LksRT6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return RkdvoZ.osx7Pl0E(imageUrl, lNd998w4, contentDescription, jqavh3, function3, rfq3aa10, lx1jI2, f12, cpUzy3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                                }
                            });
                        }
                    }
                    i12 |= 100663296;
                    if ((i12 & 38347923) == 38347922) {
                        if (i27 != 0) {
                            lNd998w3 = null;
                        } else {
                            lNd998w3 = lNd998w2;
                        }
                        if (i14 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i16 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function2 = (Function1) objSgXstV2;
                        }
                        if (i18 != 0) {
                            rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                        } else {
                            rfq3aa8IvfTYNl = rfq3aa9;
                        }
                        if (i20 != 0) {
                            lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                        }
                        if (i22 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f10;
                        }
                        if (i24 != 0) {
                            cpUzy2 = null;
                        } else {
                            cpUzy2 = cpUzy;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                        }
                        context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        i26 = i12 >> 6;
                        int i210 = ((i12 << 3) & 112) | (i26 & 896);
                        sFMiYaMK94T.rJCQt16(-1344466369);
                        sFMiYaMK94T.rJCQt16(-1746271574);
                        zANB31q = ((((i210 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i210 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i210 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i210 & 384) == 256);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (zANB31q) {
                            obj = null;
                            objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            obj = null;
                            objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        QwG7ExJ qwG7ExJYxejkub2 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                        sFMiYaMK94T.uYRSwDm();
                        zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub2);
                        if (zwLPSrZIvfTYNl != null) {
                            sFMiYaMK94T.rJCQt16(-876415672);
                            int i211 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            sFMiYa2 = sFMiYaMK94T;
                            jqavh3 = jqavh2;
                            androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i211, 128);
                            sFMiYa2.uYRSwDm();
                            lNd998w4 = lNd998w3;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            if (lNd998w3 != null) {
                                sFMiYa2.rJCQt16(-876278683);
                                int i31 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                                jqavh3 = jqavh2;
                                lNd998w4 = lNd998w3;
                                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i31, 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                jqavh3 = jqavh2;
                                lNd998w4 = lNd998w3;
                                sFMiYa2.rJCQt16(-876083600);
                                sFMiYa2.uYRSwDm();
                            }
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        cpUzy3 = cpUzy2;
                        f12 = f11;
                        lx1jI2 = lx1jIIvfTYNl;
                        rfq3aa10 = rfq3aa8IvfTYNl;
                    } else {
                        if (i27 != 0) {
                            lNd998w3 = null;
                        } else {
                            lNd998w3 = lNd998w2;
                        }
                        if (i14 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i16 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function2 = (Function1) objSgXstV2;
                        }
                        if (i18 != 0) {
                            rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                        } else {
                            rfq3aa8IvfTYNl = rfq3aa9;
                        }
                        if (i20 != 0) {
                            lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                        }
                        if (i22 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f10;
                        }
                        if (i24 != 0) {
                            cpUzy2 = null;
                        } else {
                            cpUzy2 = cpUzy;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                        }
                        context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        i26 = i12 >> 6;
                        int i212 = ((i12 << 3) & 112) | (i26 & 896);
                        sFMiYaMK94T.rJCQt16(-1344466369);
                        sFMiYaMK94T.rJCQt16(-1746271574);
                        zANB31q = ((((i212 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i212 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i212 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i212 & 384) == 256);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (zANB31q) {
                            obj = null;
                            objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            obj = null;
                            objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        QwG7ExJ qwG7ExJYxejkub3 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                        sFMiYaMK94T.uYRSwDm();
                        zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub3);
                        if (zwLPSrZIvfTYNl != null) {
                            sFMiYaMK94T.rJCQt16(-876415672);
                            int i213 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            sFMiYa2 = sFMiYaMK94T;
                            jqavh3 = jqavh2;
                            androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i213, 128);
                            sFMiYa2.uYRSwDm();
                            lNd998w4 = lNd998w3;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            if (lNd998w3 != null) {
                                sFMiYa2.rJCQt16(-876278683);
                                int i32 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                                jqavh3 = jqavh2;
                                lNd998w4 = lNd998w3;
                                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i32, 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                jqavh3 = jqavh2;
                                lNd998w4 = lNd998w3;
                                sFMiYa2.rJCQt16(-876083600);
                                sFMiYa2.uYRSwDm();
                            }
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        cpUzy3 = cpUzy2;
                        f12 = f11;
                        lx1jI2 = lx1jIIvfTYNl;
                        rfq3aa10 = rfq3aa8IvfTYNl;
                    }
                    function3 = function2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.LksRT6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return RkdvoZ.osx7Pl0E(imageUrl, lNd998w4, contentDescription, jqavh3, function3, rfq3aa10, lx1jI2, f12, cpUzy3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i12 |= 24576;
                function2 = function1;
                i18 = i11 & 32;
                if (i18 != 0) {
                    i12 |= 196608;
                    rfq3aa9 = rfq3aa8;
                } else {
                    rfq3aa9 = rfq3aa8;
                    if ((i10 & 196608) == 0) {
                        if (sFMiYaMK94T.mTWLV(rfq3aa9)) {
                            i19 = 131072;
                        } else {
                            i19 = 65536;
                        }
                        i12 |= i19;
                    }
                }
                i20 = i11 & 64;
                if (i20 != 0) {
                    i12 |= 1572864;
                    lx1jIIvfTYNl = lx1jI;
                } else {
                    lx1jIIvfTYNl = lx1jI;
                    if ((i10 & 1572864) == 0) {
                        if (sFMiYaMK94T.mTWLV(lx1jIIvfTYNl)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                }
                i22 = i11 & 128;
                if (i22 != 0) {
                    i12 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f10)) {
                        i23 = 8388608;
                    } else {
                        i23 = 4194304;
                    }
                    i12 |= i23;
                }
                i24 = i11 & 256;
                if (i24 != 0) {
                    if ((i10 & 100663296) == 0) {
                        if (sFMiYaMK94T.mTWLV(cpUzy)) {
                            i25 = 67108864;
                        } else {
                            i25 = 33554432;
                        }
                        i12 |= i25;
                    }
                    if ((i12 & 38347923) == 38347922) {
                        if (i27 != 0) {
                            lNd998w3 = null;
                        } else {
                            lNd998w3 = lNd998w2;
                        }
                        if (i14 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i16 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function2 = (Function1) objSgXstV2;
                        }
                        if (i18 != 0) {
                            rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                        } else {
                            rfq3aa8IvfTYNl = rfq3aa9;
                        }
                        if (i20 != 0) {
                            lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                        }
                        if (i22 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f10;
                        }
                        if (i24 != 0) {
                            cpUzy2 = null;
                        } else {
                            cpUzy2 = cpUzy;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                        }
                        context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        i26 = i12 >> 6;
                        int i214 = ((i12 << 3) & 112) | (i26 & 896);
                        sFMiYaMK94T.rJCQt16(-1344466369);
                        sFMiYaMK94T.rJCQt16(-1746271574);
                        zANB31q = ((((i214 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i214 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i214 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i214 & 384) == 256);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (zANB31q) {
                            obj = null;
                            objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            obj = null;
                            objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        QwG7ExJ qwG7ExJYxejkub4 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                        sFMiYaMK94T.uYRSwDm();
                        zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub4);
                        if (zwLPSrZIvfTYNl != null) {
                            sFMiYaMK94T.rJCQt16(-876415672);
                            int i215 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            sFMiYa2 = sFMiYaMK94T;
                            jqavh3 = jqavh2;
                            androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i215, 128);
                            sFMiYa2.uYRSwDm();
                            lNd998w4 = lNd998w3;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            if (lNd998w3 != null) {
                                sFMiYa2.rJCQt16(-876278683);
                                int i33 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                                jqavh3 = jqavh2;
                                lNd998w4 = lNd998w3;
                                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i33, 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                jqavh3 = jqavh2;
                                lNd998w4 = lNd998w3;
                                sFMiYa2.rJCQt16(-876083600);
                                sFMiYa2.uYRSwDm();
                            }
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        cpUzy3 = cpUzy2;
                        f12 = f11;
                        lx1jI2 = lx1jIIvfTYNl;
                        rfq3aa10 = rfq3aa8IvfTYNl;
                    } else {
                        if (i27 != 0) {
                            lNd998w3 = null;
                        } else {
                            lNd998w3 = lNd998w2;
                        }
                        if (i14 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i16 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function2 = (Function1) objSgXstV2;
                        }
                        if (i18 != 0) {
                            rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                        } else {
                            rfq3aa8IvfTYNl = rfq3aa9;
                        }
                        if (i20 != 0) {
                            lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                        }
                        if (i22 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f10;
                        }
                        if (i24 != 0) {
                            cpUzy2 = null;
                        } else {
                            cpUzy2 = cpUzy;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                        }
                        context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        i26 = i12 >> 6;
                        int i216 = ((i12 << 3) & 112) | (i26 & 896);
                        sFMiYaMK94T.rJCQt16(-1344466369);
                        sFMiYaMK94T.rJCQt16(-1746271574);
                        zANB31q = ((((i216 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i216 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i216 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i216 & 384) == 256);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (zANB31q) {
                            obj = null;
                            objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            obj = null;
                            objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        QwG7ExJ qwG7ExJYxejkub5 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                        sFMiYaMK94T.uYRSwDm();
                        zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub5);
                        if (zwLPSrZIvfTYNl != null) {
                            sFMiYaMK94T.rJCQt16(-876415672);
                            int i217 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            sFMiYa2 = sFMiYaMK94T;
                            jqavh3 = jqavh2;
                            androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i217, 128);
                            sFMiYa2.uYRSwDm();
                            lNd998w4 = lNd998w3;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            if (lNd998w3 != null) {
                                sFMiYa2.rJCQt16(-876278683);
                                int i34 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                                jqavh3 = jqavh2;
                                lNd998w4 = lNd998w3;
                                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i34, 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                jqavh3 = jqavh2;
                                lNd998w4 = lNd998w3;
                                sFMiYa2.rJCQt16(-876083600);
                                sFMiYa2.uYRSwDm();
                            }
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        cpUzy3 = cpUzy2;
                        f12 = f11;
                        lx1jI2 = lx1jIIvfTYNl;
                        rfq3aa10 = rfq3aa8IvfTYNl;
                    }
                    function3 = function2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.LksRT6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return RkdvoZ.osx7Pl0E(imageUrl, lNd998w4, contentDescription, jqavh3, function3, rfq3aa10, lx1jI2, f12, cpUzy3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i12 |= 100663296;
                if ((i12 & 38347923) == 38347922) {
                    if (i27 != 0) {
                        lNd998w3 = null;
                    } else {
                        lNd998w3 = lNd998w2;
                    }
                    if (i14 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function1) objSgXstV2;
                    }
                    if (i18 != 0) {
                        rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                    } else {
                        rfq3aa8IvfTYNl = rfq3aa9;
                    }
                    if (i20 != 0) {
                        lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                    }
                    if (i22 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f10;
                    }
                    if (i24 != 0) {
                        cpUzy2 = null;
                    } else {
                        cpUzy2 = cpUzy;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    i26 = i12 >> 6;
                    int i218 = ((i12 << 3) & 112) | (i26 & 896);
                    sFMiYaMK94T.rJCQt16(-1344466369);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    zANB31q = ((((i218 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i218 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i218 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i218 & 384) == 256);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zANB31q) {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    QwG7ExJ qwG7ExJYxejkub6 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                    sFMiYaMK94T.uYRSwDm();
                    zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub6);
                    if (zwLPSrZIvfTYNl != null) {
                        sFMiYaMK94T.rJCQt16(-876415672);
                        int i219 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        sFMiYa2 = sFMiYaMK94T;
                        jqavh3 = jqavh2;
                        androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i219, 128);
                        sFMiYa2.uYRSwDm();
                        lNd998w4 = lNd998w3;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        if (lNd998w3 != null) {
                            sFMiYa2.rJCQt16(-876278683);
                            int i35 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i35, 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            sFMiYa2.rJCQt16(-876083600);
                            sFMiYa2.uYRSwDm();
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    cpUzy3 = cpUzy2;
                    f12 = f11;
                    lx1jI2 = lx1jIIvfTYNl;
                    rfq3aa10 = rfq3aa8IvfTYNl;
                } else {
                    if (i27 != 0) {
                        lNd998w3 = null;
                    } else {
                        lNd998w3 = lNd998w2;
                    }
                    if (i14 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function1) objSgXstV2;
                    }
                    if (i18 != 0) {
                        rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                    } else {
                        rfq3aa8IvfTYNl = rfq3aa9;
                    }
                    if (i20 != 0) {
                        lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                    }
                    if (i22 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f10;
                    }
                    if (i24 != 0) {
                        cpUzy2 = null;
                    } else {
                        cpUzy2 = cpUzy;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    i26 = i12 >> 6;
                    int i2110 = ((i12 << 3) & 112) | (i26 & 896);
                    sFMiYaMK94T.rJCQt16(-1344466369);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    zANB31q = ((((i2110 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i2110 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i2110 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i2110 & 384) == 256);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zANB31q) {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    QwG7ExJ qwG7ExJYxejkub7 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                    sFMiYaMK94T.uYRSwDm();
                    zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub7);
                    if (zwLPSrZIvfTYNl != null) {
                        sFMiYaMK94T.rJCQt16(-876415672);
                        int i2111 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        sFMiYa2 = sFMiYaMK94T;
                        jqavh3 = jqavh2;
                        androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i2111, 128);
                        sFMiYa2.uYRSwDm();
                        lNd998w4 = lNd998w3;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        if (lNd998w3 != null) {
                            sFMiYa2.rJCQt16(-876278683);
                            int i36 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i36, 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            sFMiYa2.rJCQt16(-876083600);
                            sFMiYa2.uYRSwDm();
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    cpUzy3 = cpUzy2;
                    f12 = f11;
                    lx1jI2 = lx1jIIvfTYNl;
                    rfq3aa10 = rfq3aa8IvfTYNl;
                }
                function3 = function2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.LksRT6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return RkdvoZ.osx7Pl0E(imageUrl, lNd998w4, contentDescription, jqavh3, function3, rfq3aa10, lx1jI2, f12, cpUzy3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            jqavh2 = jqavh;
            i16 = i11 & 16;
            if (i16 != 0) {
                if ((i10 & 24576) == 0) {
                    function2 = function1;
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i17 = 8192;
                    }
                    i12 |= i17;
                }
                i18 = i11 & 32;
                if (i18 != 0) {
                    i12 |= 196608;
                    rfq3aa9 = rfq3aa8;
                } else {
                    rfq3aa9 = rfq3aa8;
                    if ((i10 & 196608) == 0) {
                        if (sFMiYaMK94T.mTWLV(rfq3aa9)) {
                            i19 = 131072;
                        } else {
                            i19 = 65536;
                        }
                        i12 |= i19;
                    }
                }
                i20 = i11 & 64;
                if (i20 != 0) {
                    i12 |= 1572864;
                    lx1jIIvfTYNl = lx1jI;
                } else {
                    lx1jIIvfTYNl = lx1jI;
                    if ((i10 & 1572864) == 0) {
                        if (sFMiYaMK94T.mTWLV(lx1jIIvfTYNl)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                }
                i22 = i11 & 128;
                if (i22 != 0) {
                    i12 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f10)) {
                        i23 = 8388608;
                    } else {
                        i23 = 4194304;
                    }
                    i12 |= i23;
                }
                i24 = i11 & 256;
                if (i24 != 0) {
                    if ((i10 & 100663296) == 0) {
                        if (sFMiYaMK94T.mTWLV(cpUzy)) {
                            i25 = 67108864;
                        } else {
                            i25 = 33554432;
                        }
                        i12 |= i25;
                    }
                    if ((i12 & 38347923) == 38347922) {
                        if (i27 != 0) {
                            lNd998w3 = null;
                        } else {
                            lNd998w3 = lNd998w2;
                        }
                        if (i14 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i16 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function2 = (Function1) objSgXstV2;
                        }
                        if (i18 != 0) {
                            rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                        } else {
                            rfq3aa8IvfTYNl = rfq3aa9;
                        }
                        if (i20 != 0) {
                            lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                        }
                        if (i22 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f10;
                        }
                        if (i24 != 0) {
                            cpUzy2 = null;
                        } else {
                            cpUzy2 = cpUzy;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                        }
                        context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        i26 = i12 >> 6;
                        int i2112 = ((i12 << 3) & 112) | (i26 & 896);
                        sFMiYaMK94T.rJCQt16(-1344466369);
                        sFMiYaMK94T.rJCQt16(-1746271574);
                        zANB31q = ((((i2112 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i2112 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i2112 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i2112 & 384) == 256);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (zANB31q) {
                            obj = null;
                            objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            obj = null;
                            objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        QwG7ExJ qwG7ExJYxejkub8 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                        sFMiYaMK94T.uYRSwDm();
                        zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub8);
                        if (zwLPSrZIvfTYNl != null) {
                            sFMiYaMK94T.rJCQt16(-876415672);
                            int i2113 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            sFMiYa2 = sFMiYaMK94T;
                            jqavh3 = jqavh2;
                            androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i2113, 128);
                            sFMiYa2.uYRSwDm();
                            lNd998w4 = lNd998w3;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            if (lNd998w3 != null) {
                                sFMiYa2.rJCQt16(-876278683);
                                int i37 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                                jqavh3 = jqavh2;
                                lNd998w4 = lNd998w3;
                                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i37, 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                jqavh3 = jqavh2;
                                lNd998w4 = lNd998w3;
                                sFMiYa2.rJCQt16(-876083600);
                                sFMiYa2.uYRSwDm();
                            }
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        cpUzy3 = cpUzy2;
                        f12 = f11;
                        lx1jI2 = lx1jIIvfTYNl;
                        rfq3aa10 = rfq3aa8IvfTYNl;
                    } else {
                        if (i27 != 0) {
                            lNd998w3 = null;
                        } else {
                            lNd998w3 = lNd998w2;
                        }
                        if (i14 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i16 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function2 = (Function1) objSgXstV2;
                        }
                        if (i18 != 0) {
                            rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                        } else {
                            rfq3aa8IvfTYNl = rfq3aa9;
                        }
                        if (i20 != 0) {
                            lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                        }
                        if (i22 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f10;
                        }
                        if (i24 != 0) {
                            cpUzy2 = null;
                        } else {
                            cpUzy2 = cpUzy;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                        }
                        context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        i26 = i12 >> 6;
                        int i2114 = ((i12 << 3) & 112) | (i26 & 896);
                        sFMiYaMK94T.rJCQt16(-1344466369);
                        sFMiYaMK94T.rJCQt16(-1746271574);
                        zANB31q = ((((i2114 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i2114 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i2114 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i2114 & 384) == 256);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (zANB31q) {
                            obj = null;
                            objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            obj = null;
                            objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        QwG7ExJ qwG7ExJYxejkub9 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                        sFMiYaMK94T.uYRSwDm();
                        zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub9);
                        if (zwLPSrZIvfTYNl != null) {
                            sFMiYaMK94T.rJCQt16(-876415672);
                            int i2115 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            sFMiYa2 = sFMiYaMK94T;
                            jqavh3 = jqavh2;
                            androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i2115, 128);
                            sFMiYa2.uYRSwDm();
                            lNd998w4 = lNd998w3;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            if (lNd998w3 != null) {
                                sFMiYa2.rJCQt16(-876278683);
                                int i38 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                                jqavh3 = jqavh2;
                                lNd998w4 = lNd998w3;
                                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i38, 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                jqavh3 = jqavh2;
                                lNd998w4 = lNd998w3;
                                sFMiYa2.rJCQt16(-876083600);
                                sFMiYa2.uYRSwDm();
                            }
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        cpUzy3 = cpUzy2;
                        f12 = f11;
                        lx1jI2 = lx1jIIvfTYNl;
                        rfq3aa10 = rfq3aa8IvfTYNl;
                    }
                    function3 = function2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.LksRT6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return RkdvoZ.osx7Pl0E(imageUrl, lNd998w4, contentDescription, jqavh3, function3, rfq3aa10, lx1jI2, f12, cpUzy3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i12 |= 100663296;
                if ((i12 & 38347923) == 38347922) {
                    if (i27 != 0) {
                        lNd998w3 = null;
                    } else {
                        lNd998w3 = lNd998w2;
                    }
                    if (i14 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function1) objSgXstV2;
                    }
                    if (i18 != 0) {
                        rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                    } else {
                        rfq3aa8IvfTYNl = rfq3aa9;
                    }
                    if (i20 != 0) {
                        lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                    }
                    if (i22 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f10;
                    }
                    if (i24 != 0) {
                        cpUzy2 = null;
                    } else {
                        cpUzy2 = cpUzy;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    i26 = i12 >> 6;
                    int i2116 = ((i12 << 3) & 112) | (i26 & 896);
                    sFMiYaMK94T.rJCQt16(-1344466369);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    zANB31q = ((((i2116 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i2116 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i2116 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i2116 & 384) == 256);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zANB31q) {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    QwG7ExJ qwG7ExJYxejkub10 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                    sFMiYaMK94T.uYRSwDm();
                    zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub10);
                    if (zwLPSrZIvfTYNl != null) {
                        sFMiYaMK94T.rJCQt16(-876415672);
                        int i2117 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        sFMiYa2 = sFMiYaMK94T;
                        jqavh3 = jqavh2;
                        androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i2117, 128);
                        sFMiYa2.uYRSwDm();
                        lNd998w4 = lNd998w3;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        if (lNd998w3 != null) {
                            sFMiYa2.rJCQt16(-876278683);
                            int i39 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i39, 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            sFMiYa2.rJCQt16(-876083600);
                            sFMiYa2.uYRSwDm();
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    cpUzy3 = cpUzy2;
                    f12 = f11;
                    lx1jI2 = lx1jIIvfTYNl;
                    rfq3aa10 = rfq3aa8IvfTYNl;
                } else {
                    if (i27 != 0) {
                        lNd998w3 = null;
                    } else {
                        lNd998w3 = lNd998w2;
                    }
                    if (i14 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function1) objSgXstV2;
                    }
                    if (i18 != 0) {
                        rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                    } else {
                        rfq3aa8IvfTYNl = rfq3aa9;
                    }
                    if (i20 != 0) {
                        lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                    }
                    if (i22 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f10;
                    }
                    if (i24 != 0) {
                        cpUzy2 = null;
                    } else {
                        cpUzy2 = cpUzy;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    i26 = i12 >> 6;
                    int i2118 = ((i12 << 3) & 112) | (i26 & 896);
                    sFMiYaMK94T.rJCQt16(-1344466369);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    zANB31q = ((((i2118 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i2118 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i2118 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i2118 & 384) == 256);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zANB31q) {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    QwG7ExJ qwG7ExJYxejkub11 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                    sFMiYaMK94T.uYRSwDm();
                    zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub11);
                    if (zwLPSrZIvfTYNl != null) {
                        sFMiYaMK94T.rJCQt16(-876415672);
                        int i2119 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        sFMiYa2 = sFMiYaMK94T;
                        jqavh3 = jqavh2;
                        androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i2119, 128);
                        sFMiYa2.uYRSwDm();
                        lNd998w4 = lNd998w3;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        if (lNd998w3 != null) {
                            sFMiYa2.rJCQt16(-876278683);
                            int i310 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i310, 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            sFMiYa2.rJCQt16(-876083600);
                            sFMiYa2.uYRSwDm();
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    cpUzy3 = cpUzy2;
                    f12 = f11;
                    lx1jI2 = lx1jIIvfTYNl;
                    rfq3aa10 = rfq3aa8IvfTYNl;
                }
                function3 = function2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.LksRT6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return RkdvoZ.osx7Pl0E(imageUrl, lNd998w4, contentDescription, jqavh3, function3, rfq3aa10, lx1jI2, f12, cpUzy3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i12 |= 24576;
            function2 = function1;
            i18 = i11 & 32;
            if (i18 != 0) {
                i12 |= 196608;
                rfq3aa9 = rfq3aa8;
            } else {
                rfq3aa9 = rfq3aa8;
                if ((i10 & 196608) == 0) {
                    if (sFMiYaMK94T.mTWLV(rfq3aa9)) {
                        i19 = 131072;
                    } else {
                        i19 = 65536;
                    }
                    i12 |= i19;
                }
            }
            i20 = i11 & 64;
            if (i20 != 0) {
                i12 |= 1572864;
                lx1jIIvfTYNl = lx1jI;
            } else {
                lx1jIIvfTYNl = lx1jI;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(lx1jIIvfTYNl)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
            }
            i22 = i11 & 128;
            if (i22 != 0) {
                i12 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(f10)) {
                    i23 = 8388608;
                } else {
                    i23 = 4194304;
                }
                i12 |= i23;
            }
            i24 = i11 & 256;
            if (i24 != 0) {
                if ((i10 & 100663296) == 0) {
                    if (sFMiYaMK94T.mTWLV(cpUzy)) {
                        i25 = 67108864;
                    } else {
                        i25 = 33554432;
                    }
                    i12 |= i25;
                }
                if ((i12 & 38347923) == 38347922) {
                    if (i27 != 0) {
                        lNd998w3 = null;
                    } else {
                        lNd998w3 = lNd998w2;
                    }
                    if (i14 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function1) objSgXstV2;
                    }
                    if (i18 != 0) {
                        rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                    } else {
                        rfq3aa8IvfTYNl = rfq3aa9;
                    }
                    if (i20 != 0) {
                        lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                    }
                    if (i22 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f10;
                    }
                    if (i24 != 0) {
                        cpUzy2 = null;
                    } else {
                        cpUzy2 = cpUzy;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    i26 = i12 >> 6;
                    int i21110 = ((i12 << 3) & 112) | (i26 & 896);
                    sFMiYaMK94T.rJCQt16(-1344466369);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    zANB31q = ((((i21110 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i21110 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i21110 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i21110 & 384) == 256);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zANB31q) {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    QwG7ExJ qwG7ExJYxejkub12 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                    sFMiYaMK94T.uYRSwDm();
                    zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub12);
                    if (zwLPSrZIvfTYNl != null) {
                        sFMiYaMK94T.rJCQt16(-876415672);
                        int i21111 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        sFMiYa2 = sFMiYaMK94T;
                        jqavh3 = jqavh2;
                        androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i21111, 128);
                        sFMiYa2.uYRSwDm();
                        lNd998w4 = lNd998w3;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        if (lNd998w3 != null) {
                            sFMiYa2.rJCQt16(-876278683);
                            int i311 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i311, 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            sFMiYa2.rJCQt16(-876083600);
                            sFMiYa2.uYRSwDm();
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    cpUzy3 = cpUzy2;
                    f12 = f11;
                    lx1jI2 = lx1jIIvfTYNl;
                    rfq3aa10 = rfq3aa8IvfTYNl;
                } else {
                    if (i27 != 0) {
                        lNd998w3 = null;
                    } else {
                        lNd998w3 = lNd998w2;
                    }
                    if (i14 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function1) objSgXstV2;
                    }
                    if (i18 != 0) {
                        rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                    } else {
                        rfq3aa8IvfTYNl = rfq3aa9;
                    }
                    if (i20 != 0) {
                        lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                    }
                    if (i22 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f10;
                    }
                    if (i24 != 0) {
                        cpUzy2 = null;
                    } else {
                        cpUzy2 = cpUzy;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    i26 = i12 >> 6;
                    int i21112 = ((i12 << 3) & 112) | (i26 & 896);
                    sFMiYaMK94T.rJCQt16(-1344466369);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    zANB31q = ((((i21112 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i21112 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i21112 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i21112 & 384) == 256);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zANB31q) {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    QwG7ExJ qwG7ExJYxejkub13 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                    sFMiYaMK94T.uYRSwDm();
                    zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub13);
                    if (zwLPSrZIvfTYNl != null) {
                        sFMiYaMK94T.rJCQt16(-876415672);
                        int i21113 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        sFMiYa2 = sFMiYaMK94T;
                        jqavh3 = jqavh2;
                        androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i21113, 128);
                        sFMiYa2.uYRSwDm();
                        lNd998w4 = lNd998w3;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        if (lNd998w3 != null) {
                            sFMiYa2.rJCQt16(-876278683);
                            int i312 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i312, 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            sFMiYa2.rJCQt16(-876083600);
                            sFMiYa2.uYRSwDm();
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    cpUzy3 = cpUzy2;
                    f12 = f11;
                    lx1jI2 = lx1jIIvfTYNl;
                    rfq3aa10 = rfq3aa8IvfTYNl;
                }
                function3 = function2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.LksRT6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return RkdvoZ.osx7Pl0E(imageUrl, lNd998w4, contentDescription, jqavh3, function3, rfq3aa10, lx1jI2, f12, cpUzy3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i12 |= 100663296;
            if ((i12 & 38347923) == 38347922) {
                if (i27 != 0) {
                    lNd998w3 = null;
                } else {
                    lNd998w3 = lNd998w2;
                }
                if (i14 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function1) objSgXstV2;
                }
                if (i18 != 0) {
                    rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                } else {
                    rfq3aa8IvfTYNl = rfq3aa9;
                }
                if (i20 != 0) {
                    lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                }
                if (i22 != 0) {
                    f11 = 1.0f;
                } else {
                    f11 = f10;
                }
                if (i24 != 0) {
                    cpUzy2 = null;
                } else {
                    cpUzy2 = cpUzy;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                i26 = i12 >> 6;
                int i21114 = ((i12 << 3) & 112) | (i26 & 896);
                sFMiYaMK94T.rJCQt16(-1344466369);
                sFMiYaMK94T.rJCQt16(-1746271574);
                zANB31q = ((((i21114 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i21114 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i21114 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i21114 & 384) == 256);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    obj = null;
                    objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    obj = null;
                    objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                QwG7ExJ qwG7ExJYxejkub14 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                sFMiYaMK94T.uYRSwDm();
                zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub14);
                if (zwLPSrZIvfTYNl != null) {
                    sFMiYaMK94T.rJCQt16(-876415672);
                    int i21115 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                    sFMiYa2 = sFMiYaMK94T;
                    jqavh3 = jqavh2;
                    androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i21115, 128);
                    sFMiYa2.uYRSwDm();
                    lNd998w4 = lNd998w3;
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    if (lNd998w3 != null) {
                        sFMiYa2.rJCQt16(-876278683);
                        int i313 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        jqavh3 = jqavh2;
                        lNd998w4 = lNd998w3;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i313, 0);
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.uYRSwDm();
                    } else {
                        jqavh3 = jqavh2;
                        lNd998w4 = lNd998w3;
                        sFMiYa2.rJCQt16(-876083600);
                        sFMiYa2.uYRSwDm();
                    }
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                cpUzy3 = cpUzy2;
                f12 = f11;
                lx1jI2 = lx1jIIvfTYNl;
                rfq3aa10 = rfq3aa8IvfTYNl;
            } else {
                if (i27 != 0) {
                    lNd998w3 = null;
                } else {
                    lNd998w3 = lNd998w2;
                }
                if (i14 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function1) objSgXstV2;
                }
                if (i18 != 0) {
                    rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                } else {
                    rfq3aa8IvfTYNl = rfq3aa9;
                }
                if (i20 != 0) {
                    lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                }
                if (i22 != 0) {
                    f11 = 1.0f;
                } else {
                    f11 = f10;
                }
                if (i24 != 0) {
                    cpUzy2 = null;
                } else {
                    cpUzy2 = cpUzy;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                i26 = i12 >> 6;
                int i21116 = ((i12 << 3) & 112) | (i26 & 896);
                sFMiYaMK94T.rJCQt16(-1344466369);
                sFMiYaMK94T.rJCQt16(-1746271574);
                zANB31q = ((((i21116 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i21116 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i21116 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i21116 & 384) == 256);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    obj = null;
                    objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    obj = null;
                    objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                QwG7ExJ qwG7ExJYxejkub15 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                sFMiYaMK94T.uYRSwDm();
                zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub15);
                if (zwLPSrZIvfTYNl != null) {
                    sFMiYaMK94T.rJCQt16(-876415672);
                    int i21117 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                    sFMiYa2 = sFMiYaMK94T;
                    jqavh3 = jqavh2;
                    androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i21117, 128);
                    sFMiYa2.uYRSwDm();
                    lNd998w4 = lNd998w3;
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    if (lNd998w3 != null) {
                        sFMiYa2.rJCQt16(-876278683);
                        int i314 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        jqavh3 = jqavh2;
                        lNd998w4 = lNd998w3;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i314, 0);
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.uYRSwDm();
                    } else {
                        jqavh3 = jqavh2;
                        lNd998w4 = lNd998w3;
                        sFMiYa2.rJCQt16(-876083600);
                        sFMiYa2.uYRSwDm();
                    }
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                cpUzy3 = cpUzy2;
                f12 = f11;
                lx1jI2 = lx1jIIvfTYNl;
                rfq3aa10 = rfq3aa8IvfTYNl;
            }
            function3 = function2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.LksRT6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return RkdvoZ.osx7Pl0E(imageUrl, lNd998w4, contentDescription, jqavh3, function3, rfq3aa10, lx1jI2, f12, cpUzy3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        lNd998w2 = lNd998w;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            if (sFMiYaMK94T.mTWLV(contentDescription)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        i14 = i11 & 8;
        if (i14 != 0) {
            if ((i10 & 3072) == 0) {
                jqavh2 = jqavh;
                if (sFMiYaMK94T.mTWLV(jqavh2)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i15;
            }
            i16 = i11 & 16;
            if (i16 != 0) {
                if ((i10 & 24576) == 0) {
                    function2 = function1;
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i17 = 8192;
                    }
                    i12 |= i17;
                }
                i18 = i11 & 32;
                if (i18 != 0) {
                    i12 |= 196608;
                    rfq3aa9 = rfq3aa8;
                } else {
                    rfq3aa9 = rfq3aa8;
                    if ((i10 & 196608) == 0) {
                        if (sFMiYaMK94T.mTWLV(rfq3aa9)) {
                            i19 = 131072;
                        } else {
                            i19 = 65536;
                        }
                        i12 |= i19;
                    }
                }
                i20 = i11 & 64;
                if (i20 != 0) {
                    i12 |= 1572864;
                    lx1jIIvfTYNl = lx1jI;
                } else {
                    lx1jIIvfTYNl = lx1jI;
                    if ((i10 & 1572864) == 0) {
                        if (sFMiYaMK94T.mTWLV(lx1jIIvfTYNl)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                }
                i22 = i11 & 128;
                if (i22 != 0) {
                    i12 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f10)) {
                        i23 = 8388608;
                    } else {
                        i23 = 4194304;
                    }
                    i12 |= i23;
                }
                i24 = i11 & 256;
                if (i24 != 0) {
                    if ((i10 & 100663296) == 0) {
                        if (sFMiYaMK94T.mTWLV(cpUzy)) {
                            i25 = 67108864;
                        } else {
                            i25 = 33554432;
                        }
                        i12 |= i25;
                    }
                    if ((i12 & 38347923) == 38347922) {
                        if (i27 != 0) {
                            lNd998w3 = null;
                        } else {
                            lNd998w3 = lNd998w2;
                        }
                        if (i14 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i16 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function2 = (Function1) objSgXstV2;
                        }
                        if (i18 != 0) {
                            rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                        } else {
                            rfq3aa8IvfTYNl = rfq3aa9;
                        }
                        if (i20 != 0) {
                            lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                        }
                        if (i22 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f10;
                        }
                        if (i24 != 0) {
                            cpUzy2 = null;
                        } else {
                            cpUzy2 = cpUzy;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                        }
                        context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        i26 = i12 >> 6;
                        int i21118 = ((i12 << 3) & 112) | (i26 & 896);
                        sFMiYaMK94T.rJCQt16(-1344466369);
                        sFMiYaMK94T.rJCQt16(-1746271574);
                        zANB31q = ((((i21118 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i21118 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i21118 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i21118 & 384) == 256);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (zANB31q) {
                            obj = null;
                            objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            obj = null;
                            objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        QwG7ExJ qwG7ExJYxejkub16 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                        sFMiYaMK94T.uYRSwDm();
                        zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub16);
                        if (zwLPSrZIvfTYNl != null) {
                            sFMiYaMK94T.rJCQt16(-876415672);
                            int i21119 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            sFMiYa2 = sFMiYaMK94T;
                            jqavh3 = jqavh2;
                            androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i21119, 128);
                            sFMiYa2.uYRSwDm();
                            lNd998w4 = lNd998w3;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            if (lNd998w3 != null) {
                                sFMiYa2.rJCQt16(-876278683);
                                int i315 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                                jqavh3 = jqavh2;
                                lNd998w4 = lNd998w3;
                                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i315, 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                jqavh3 = jqavh2;
                                lNd998w4 = lNd998w3;
                                sFMiYa2.rJCQt16(-876083600);
                                sFMiYa2.uYRSwDm();
                            }
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        cpUzy3 = cpUzy2;
                        f12 = f11;
                        lx1jI2 = lx1jIIvfTYNl;
                        rfq3aa10 = rfq3aa8IvfTYNl;
                    } else {
                        if (i27 != 0) {
                            lNd998w3 = null;
                        } else {
                            lNd998w3 = lNd998w2;
                        }
                        if (i14 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i16 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function2 = (Function1) objSgXstV2;
                        }
                        if (i18 != 0) {
                            rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                        } else {
                            rfq3aa8IvfTYNl = rfq3aa9;
                        }
                        if (i20 != 0) {
                            lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                        }
                        if (i22 != 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = f10;
                        }
                        if (i24 != 0) {
                            cpUzy2 = null;
                        } else {
                            cpUzy2 = cpUzy;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                        }
                        context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        i26 = i12 >> 6;
                        int i211110 = ((i12 << 3) & 112) | (i26 & 896);
                        sFMiYaMK94T.rJCQt16(-1344466369);
                        sFMiYaMK94T.rJCQt16(-1746271574);
                        zANB31q = ((((i211110 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i211110 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i211110 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i211110 & 384) == 256);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (zANB31q) {
                            obj = null;
                            objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            obj = null;
                            objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        QwG7ExJ qwG7ExJYxejkub17 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                        sFMiYaMK94T.uYRSwDm();
                        zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub17);
                        if (zwLPSrZIvfTYNl != null) {
                            sFMiYaMK94T.rJCQt16(-876415672);
                            int i211111 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            sFMiYa2 = sFMiYaMK94T;
                            jqavh3 = jqavh2;
                            androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i211111, 128);
                            sFMiYa2.uYRSwDm();
                            lNd998w4 = lNd998w3;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            if (lNd998w3 != null) {
                                sFMiYa2.rJCQt16(-876278683);
                                int i316 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                                jqavh3 = jqavh2;
                                lNd998w4 = lNd998w3;
                                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i316, 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                jqavh3 = jqavh2;
                                lNd998w4 = lNd998w3;
                                sFMiYa2.rJCQt16(-876083600);
                                sFMiYa2.uYRSwDm();
                            }
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        cpUzy3 = cpUzy2;
                        f12 = f11;
                        lx1jI2 = lx1jIIvfTYNl;
                        rfq3aa10 = rfq3aa8IvfTYNl;
                    }
                    function3 = function2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.LksRT6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return RkdvoZ.osx7Pl0E(imageUrl, lNd998w4, contentDescription, jqavh3, function3, rfq3aa10, lx1jI2, f12, cpUzy3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i12 |= 100663296;
                if ((i12 & 38347923) == 38347922) {
                    if (i27 != 0) {
                        lNd998w3 = null;
                    } else {
                        lNd998w3 = lNd998w2;
                    }
                    if (i14 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function1) objSgXstV2;
                    }
                    if (i18 != 0) {
                        rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                    } else {
                        rfq3aa8IvfTYNl = rfq3aa9;
                    }
                    if (i20 != 0) {
                        lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                    }
                    if (i22 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f10;
                    }
                    if (i24 != 0) {
                        cpUzy2 = null;
                    } else {
                        cpUzy2 = cpUzy;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    i26 = i12 >> 6;
                    int i211112 = ((i12 << 3) & 112) | (i26 & 896);
                    sFMiYaMK94T.rJCQt16(-1344466369);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    zANB31q = ((((i211112 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i211112 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i211112 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i211112 & 384) == 256);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zANB31q) {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    QwG7ExJ qwG7ExJYxejkub18 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                    sFMiYaMK94T.uYRSwDm();
                    zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub18);
                    if (zwLPSrZIvfTYNl != null) {
                        sFMiYaMK94T.rJCQt16(-876415672);
                        int i211113 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        sFMiYa2 = sFMiYaMK94T;
                        jqavh3 = jqavh2;
                        androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i211113, 128);
                        sFMiYa2.uYRSwDm();
                        lNd998w4 = lNd998w3;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        if (lNd998w3 != null) {
                            sFMiYa2.rJCQt16(-876278683);
                            int i317 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i317, 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            sFMiYa2.rJCQt16(-876083600);
                            sFMiYa2.uYRSwDm();
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    cpUzy3 = cpUzy2;
                    f12 = f11;
                    lx1jI2 = lx1jIIvfTYNl;
                    rfq3aa10 = rfq3aa8IvfTYNl;
                } else {
                    if (i27 != 0) {
                        lNd998w3 = null;
                    } else {
                        lNd998w3 = lNd998w2;
                    }
                    if (i14 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function1) objSgXstV2;
                    }
                    if (i18 != 0) {
                        rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                    } else {
                        rfq3aa8IvfTYNl = rfq3aa9;
                    }
                    if (i20 != 0) {
                        lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                    }
                    if (i22 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f10;
                    }
                    if (i24 != 0) {
                        cpUzy2 = null;
                    } else {
                        cpUzy2 = cpUzy;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    i26 = i12 >> 6;
                    int i211114 = ((i12 << 3) & 112) | (i26 & 896);
                    sFMiYaMK94T.rJCQt16(-1344466369);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    zANB31q = ((((i211114 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i211114 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i211114 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i211114 & 384) == 256);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zANB31q) {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    QwG7ExJ qwG7ExJYxejkub19 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                    sFMiYaMK94T.uYRSwDm();
                    zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub19);
                    if (zwLPSrZIvfTYNl != null) {
                        sFMiYaMK94T.rJCQt16(-876415672);
                        int i211115 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        sFMiYa2 = sFMiYaMK94T;
                        jqavh3 = jqavh2;
                        androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i211115, 128);
                        sFMiYa2.uYRSwDm();
                        lNd998w4 = lNd998w3;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        if (lNd998w3 != null) {
                            sFMiYa2.rJCQt16(-876278683);
                            int i318 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i318, 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            sFMiYa2.rJCQt16(-876083600);
                            sFMiYa2.uYRSwDm();
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    cpUzy3 = cpUzy2;
                    f12 = f11;
                    lx1jI2 = lx1jIIvfTYNl;
                    rfq3aa10 = rfq3aa8IvfTYNl;
                }
                function3 = function2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.LksRT6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return RkdvoZ.osx7Pl0E(imageUrl, lNd998w4, contentDescription, jqavh3, function3, rfq3aa10, lx1jI2, f12, cpUzy3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i12 |= 24576;
            function2 = function1;
            i18 = i11 & 32;
            if (i18 != 0) {
                i12 |= 196608;
                rfq3aa9 = rfq3aa8;
            } else {
                rfq3aa9 = rfq3aa8;
                if ((i10 & 196608) == 0) {
                    if (sFMiYaMK94T.mTWLV(rfq3aa9)) {
                        i19 = 131072;
                    } else {
                        i19 = 65536;
                    }
                    i12 |= i19;
                }
            }
            i20 = i11 & 64;
            if (i20 != 0) {
                i12 |= 1572864;
                lx1jIIvfTYNl = lx1jI;
            } else {
                lx1jIIvfTYNl = lx1jI;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(lx1jIIvfTYNl)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
            }
            i22 = i11 & 128;
            if (i22 != 0) {
                i12 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(f10)) {
                    i23 = 8388608;
                } else {
                    i23 = 4194304;
                }
                i12 |= i23;
            }
            i24 = i11 & 256;
            if (i24 != 0) {
                if ((i10 & 100663296) == 0) {
                    if (sFMiYaMK94T.mTWLV(cpUzy)) {
                        i25 = 67108864;
                    } else {
                        i25 = 33554432;
                    }
                    i12 |= i25;
                }
                if ((i12 & 38347923) == 38347922) {
                    if (i27 != 0) {
                        lNd998w3 = null;
                    } else {
                        lNd998w3 = lNd998w2;
                    }
                    if (i14 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function1) objSgXstV2;
                    }
                    if (i18 != 0) {
                        rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                    } else {
                        rfq3aa8IvfTYNl = rfq3aa9;
                    }
                    if (i20 != 0) {
                        lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                    }
                    if (i22 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f10;
                    }
                    if (i24 != 0) {
                        cpUzy2 = null;
                    } else {
                        cpUzy2 = cpUzy;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    i26 = i12 >> 6;
                    int i211116 = ((i12 << 3) & 112) | (i26 & 896);
                    sFMiYaMK94T.rJCQt16(-1344466369);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    zANB31q = ((((i211116 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i211116 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i211116 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i211116 & 384) == 256);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zANB31q) {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    QwG7ExJ qwG7ExJYxejkub110 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                    sFMiYaMK94T.uYRSwDm();
                    zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub110);
                    if (zwLPSrZIvfTYNl != null) {
                        sFMiYaMK94T.rJCQt16(-876415672);
                        int i211117 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        sFMiYa2 = sFMiYaMK94T;
                        jqavh3 = jqavh2;
                        androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i211117, 128);
                        sFMiYa2.uYRSwDm();
                        lNd998w4 = lNd998w3;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        if (lNd998w3 != null) {
                            sFMiYa2.rJCQt16(-876278683);
                            int i319 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i319, 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            sFMiYa2.rJCQt16(-876083600);
                            sFMiYa2.uYRSwDm();
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    cpUzy3 = cpUzy2;
                    f12 = f11;
                    lx1jI2 = lx1jIIvfTYNl;
                    rfq3aa10 = rfq3aa8IvfTYNl;
                } else {
                    if (i27 != 0) {
                        lNd998w3 = null;
                    } else {
                        lNd998w3 = lNd998w2;
                    }
                    if (i14 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function1) objSgXstV2;
                    }
                    if (i18 != 0) {
                        rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                    } else {
                        rfq3aa8IvfTYNl = rfq3aa9;
                    }
                    if (i20 != 0) {
                        lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                    }
                    if (i22 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f10;
                    }
                    if (i24 != 0) {
                        cpUzy2 = null;
                    } else {
                        cpUzy2 = cpUzy;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    i26 = i12 >> 6;
                    int i211118 = ((i12 << 3) & 112) | (i26 & 896);
                    sFMiYaMK94T.rJCQt16(-1344466369);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    zANB31q = ((((i211118 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i211118 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i211118 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i211118 & 384) == 256);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zANB31q) {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    QwG7ExJ qwG7ExJYxejkub111 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                    sFMiYaMK94T.uYRSwDm();
                    zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub111);
                    if (zwLPSrZIvfTYNl != null) {
                        sFMiYaMK94T.rJCQt16(-876415672);
                        int i211119 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        sFMiYa2 = sFMiYaMK94T;
                        jqavh3 = jqavh2;
                        androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i211119, 128);
                        sFMiYa2.uYRSwDm();
                        lNd998w4 = lNd998w3;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        if (lNd998w3 != null) {
                            sFMiYa2.rJCQt16(-876278683);
                            int i3110 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i3110, 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            sFMiYa2.rJCQt16(-876083600);
                            sFMiYa2.uYRSwDm();
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    cpUzy3 = cpUzy2;
                    f12 = f11;
                    lx1jI2 = lx1jIIvfTYNl;
                    rfq3aa10 = rfq3aa8IvfTYNl;
                }
                function3 = function2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.LksRT6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return RkdvoZ.osx7Pl0E(imageUrl, lNd998w4, contentDescription, jqavh3, function3, rfq3aa10, lx1jI2, f12, cpUzy3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i12 |= 100663296;
            if ((i12 & 38347923) == 38347922) {
                if (i27 != 0) {
                    lNd998w3 = null;
                } else {
                    lNd998w3 = lNd998w2;
                }
                if (i14 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function1) objSgXstV2;
                }
                if (i18 != 0) {
                    rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                } else {
                    rfq3aa8IvfTYNl = rfq3aa9;
                }
                if (i20 != 0) {
                    lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                }
                if (i22 != 0) {
                    f11 = 1.0f;
                } else {
                    f11 = f10;
                }
                if (i24 != 0) {
                    cpUzy2 = null;
                } else {
                    cpUzy2 = cpUzy;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                i26 = i12 >> 6;
                int i2111110 = ((i12 << 3) & 112) | (i26 & 896);
                sFMiYaMK94T.rJCQt16(-1344466369);
                sFMiYaMK94T.rJCQt16(-1746271574);
                zANB31q = ((((i2111110 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i2111110 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i2111110 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i2111110 & 384) == 256);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    obj = null;
                    objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    obj = null;
                    objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                QwG7ExJ qwG7ExJYxejkub112 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                sFMiYaMK94T.uYRSwDm();
                zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub112);
                if (zwLPSrZIvfTYNl != null) {
                    sFMiYaMK94T.rJCQt16(-876415672);
                    int i2111111 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                    sFMiYa2 = sFMiYaMK94T;
                    jqavh3 = jqavh2;
                    androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i2111111, 128);
                    sFMiYa2.uYRSwDm();
                    lNd998w4 = lNd998w3;
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    if (lNd998w3 != null) {
                        sFMiYa2.rJCQt16(-876278683);
                        int i3111 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        jqavh3 = jqavh2;
                        lNd998w4 = lNd998w3;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i3111, 0);
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.uYRSwDm();
                    } else {
                        jqavh3 = jqavh2;
                        lNd998w4 = lNd998w3;
                        sFMiYa2.rJCQt16(-876083600);
                        sFMiYa2.uYRSwDm();
                    }
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                cpUzy3 = cpUzy2;
                f12 = f11;
                lx1jI2 = lx1jIIvfTYNl;
                rfq3aa10 = rfq3aa8IvfTYNl;
            } else {
                if (i27 != 0) {
                    lNd998w3 = null;
                } else {
                    lNd998w3 = lNd998w2;
                }
                if (i14 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function1) objSgXstV2;
                }
                if (i18 != 0) {
                    rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                } else {
                    rfq3aa8IvfTYNl = rfq3aa9;
                }
                if (i20 != 0) {
                    lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                }
                if (i22 != 0) {
                    f11 = 1.0f;
                } else {
                    f11 = f10;
                }
                if (i24 != 0) {
                    cpUzy2 = null;
                } else {
                    cpUzy2 = cpUzy;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                i26 = i12 >> 6;
                int i2111112 = ((i12 << 3) & 112) | (i26 & 896);
                sFMiYaMK94T.rJCQt16(-1344466369);
                sFMiYaMK94T.rJCQt16(-1746271574);
                zANB31q = ((((i2111112 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i2111112 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i2111112 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i2111112 & 384) == 256);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    obj = null;
                    objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    obj = null;
                    objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                QwG7ExJ qwG7ExJYxejkub113 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                sFMiYaMK94T.uYRSwDm();
                zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub113);
                if (zwLPSrZIvfTYNl != null) {
                    sFMiYaMK94T.rJCQt16(-876415672);
                    int i2111113 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                    sFMiYa2 = sFMiYaMK94T;
                    jqavh3 = jqavh2;
                    androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i2111113, 128);
                    sFMiYa2.uYRSwDm();
                    lNd998w4 = lNd998w3;
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    if (lNd998w3 != null) {
                        sFMiYa2.rJCQt16(-876278683);
                        int i3112 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        jqavh3 = jqavh2;
                        lNd998w4 = lNd998w3;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i3112, 0);
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.uYRSwDm();
                    } else {
                        jqavh3 = jqavh2;
                        lNd998w4 = lNd998w3;
                        sFMiYa2.rJCQt16(-876083600);
                        sFMiYa2.uYRSwDm();
                    }
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                cpUzy3 = cpUzy2;
                f12 = f11;
                lx1jI2 = lx1jIIvfTYNl;
                rfq3aa10 = rfq3aa8IvfTYNl;
            }
            function3 = function2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.LksRT6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return RkdvoZ.osx7Pl0E(imageUrl, lNd998w4, contentDescription, jqavh3, function3, rfq3aa10, lx1jI2, f12, cpUzy3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        jqavh2 = jqavh;
        i16 = i11 & 16;
        if (i16 != 0) {
            if ((i10 & 24576) == 0) {
                function2 = function1;
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i17 = 8192;
                }
                i12 |= i17;
            }
            i18 = i11 & 32;
            if (i18 != 0) {
                i12 |= 196608;
                rfq3aa9 = rfq3aa8;
            } else {
                rfq3aa9 = rfq3aa8;
                if ((i10 & 196608) == 0) {
                    if (sFMiYaMK94T.mTWLV(rfq3aa9)) {
                        i19 = 131072;
                    } else {
                        i19 = 65536;
                    }
                    i12 |= i19;
                }
            }
            i20 = i11 & 64;
            if (i20 != 0) {
                i12 |= 1572864;
                lx1jIIvfTYNl = lx1jI;
            } else {
                lx1jIIvfTYNl = lx1jI;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(lx1jIIvfTYNl)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
            }
            i22 = i11 & 128;
            if (i22 != 0) {
                i12 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(f10)) {
                    i23 = 8388608;
                } else {
                    i23 = 4194304;
                }
                i12 |= i23;
            }
            i24 = i11 & 256;
            if (i24 != 0) {
                if ((i10 & 100663296) == 0) {
                    if (sFMiYaMK94T.mTWLV(cpUzy)) {
                        i25 = 67108864;
                    } else {
                        i25 = 33554432;
                    }
                    i12 |= i25;
                }
                if ((i12 & 38347923) == 38347922) {
                    if (i27 != 0) {
                        lNd998w3 = null;
                    } else {
                        lNd998w3 = lNd998w2;
                    }
                    if (i14 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function1) objSgXstV2;
                    }
                    if (i18 != 0) {
                        rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                    } else {
                        rfq3aa8IvfTYNl = rfq3aa9;
                    }
                    if (i20 != 0) {
                        lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                    }
                    if (i22 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f10;
                    }
                    if (i24 != 0) {
                        cpUzy2 = null;
                    } else {
                        cpUzy2 = cpUzy;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    i26 = i12 >> 6;
                    int i2111114 = ((i12 << 3) & 112) | (i26 & 896);
                    sFMiYaMK94T.rJCQt16(-1344466369);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    zANB31q = ((((i2111114 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i2111114 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i2111114 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i2111114 & 384) == 256);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zANB31q) {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    QwG7ExJ qwG7ExJYxejkub114 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                    sFMiYaMK94T.uYRSwDm();
                    zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub114);
                    if (zwLPSrZIvfTYNl != null) {
                        sFMiYaMK94T.rJCQt16(-876415672);
                        int i2111115 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        sFMiYa2 = sFMiYaMK94T;
                        jqavh3 = jqavh2;
                        androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i2111115, 128);
                        sFMiYa2.uYRSwDm();
                        lNd998w4 = lNd998w3;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        if (lNd998w3 != null) {
                            sFMiYa2.rJCQt16(-876278683);
                            int i3113 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i3113, 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            sFMiYa2.rJCQt16(-876083600);
                            sFMiYa2.uYRSwDm();
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    cpUzy3 = cpUzy2;
                    f12 = f11;
                    lx1jI2 = lx1jIIvfTYNl;
                    rfq3aa10 = rfq3aa8IvfTYNl;
                } else {
                    if (i27 != 0) {
                        lNd998w3 = null;
                    } else {
                        lNd998w3 = lNd998w2;
                    }
                    if (i14 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function1) objSgXstV2;
                    }
                    if (i18 != 0) {
                        rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                    } else {
                        rfq3aa8IvfTYNl = rfq3aa9;
                    }
                    if (i20 != 0) {
                        lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                    }
                    if (i22 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = f10;
                    }
                    if (i24 != 0) {
                        cpUzy2 = null;
                    } else {
                        cpUzy2 = cpUzy;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    i26 = i12 >> 6;
                    int i2111116 = ((i12 << 3) & 112) | (i26 & 896);
                    sFMiYaMK94T.rJCQt16(-1344466369);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    zANB31q = ((((i2111116 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i2111116 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i2111116 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i2111116 & 384) == 256);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zANB31q) {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        obj = null;
                        objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    QwG7ExJ qwG7ExJYxejkub115 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                    sFMiYaMK94T.uYRSwDm();
                    zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub115);
                    if (zwLPSrZIvfTYNl != null) {
                        sFMiYaMK94T.rJCQt16(-876415672);
                        int i2111117 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        sFMiYa2 = sFMiYaMK94T;
                        jqavh3 = jqavh2;
                        androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i2111117, 128);
                        sFMiYa2.uYRSwDm();
                        lNd998w4 = lNd998w3;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        if (lNd998w3 != null) {
                            sFMiYa2.rJCQt16(-876278683);
                            int i3114 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i3114, 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            jqavh3 = jqavh2;
                            lNd998w4 = lNd998w3;
                            sFMiYa2.rJCQt16(-876083600);
                            sFMiYa2.uYRSwDm();
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    cpUzy3 = cpUzy2;
                    f12 = f11;
                    lx1jI2 = lx1jIIvfTYNl;
                    rfq3aa10 = rfq3aa8IvfTYNl;
                }
                function3 = function2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.LksRT6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return RkdvoZ.osx7Pl0E(imageUrl, lNd998w4, contentDescription, jqavh3, function3, rfq3aa10, lx1jI2, f12, cpUzy3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i12 |= 100663296;
            if ((i12 & 38347923) == 38347922) {
                if (i27 != 0) {
                    lNd998w3 = null;
                } else {
                    lNd998w3 = lNd998w2;
                }
                if (i14 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function1) objSgXstV2;
                }
                if (i18 != 0) {
                    rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                } else {
                    rfq3aa8IvfTYNl = rfq3aa9;
                }
                if (i20 != 0) {
                    lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                }
                if (i22 != 0) {
                    f11 = 1.0f;
                } else {
                    f11 = f10;
                }
                if (i24 != 0) {
                    cpUzy2 = null;
                } else {
                    cpUzy2 = cpUzy;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                i26 = i12 >> 6;
                int i2111118 = ((i12 << 3) & 112) | (i26 & 896);
                sFMiYaMK94T.rJCQt16(-1344466369);
                sFMiYaMK94T.rJCQt16(-1746271574);
                zANB31q = ((((i2111118 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i2111118 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i2111118 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i2111118 & 384) == 256);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    obj = null;
                    objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    obj = null;
                    objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                QwG7ExJ qwG7ExJYxejkub116 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                sFMiYaMK94T.uYRSwDm();
                zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub116);
                if (zwLPSrZIvfTYNl != null) {
                    sFMiYaMK94T.rJCQt16(-876415672);
                    int i2111119 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                    sFMiYa2 = sFMiYaMK94T;
                    jqavh3 = jqavh2;
                    androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i2111119, 128);
                    sFMiYa2.uYRSwDm();
                    lNd998w4 = lNd998w3;
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    if (lNd998w3 != null) {
                        sFMiYa2.rJCQt16(-876278683);
                        int i3115 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        jqavh3 = jqavh2;
                        lNd998w4 = lNd998w3;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i3115, 0);
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.uYRSwDm();
                    } else {
                        jqavh3 = jqavh2;
                        lNd998w4 = lNd998w3;
                        sFMiYa2.rJCQt16(-876083600);
                        sFMiYa2.uYRSwDm();
                    }
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                cpUzy3 = cpUzy2;
                f12 = f11;
                lx1jI2 = lx1jIIvfTYNl;
                rfq3aa10 = rfq3aa8IvfTYNl;
            } else {
                if (i27 != 0) {
                    lNd998w3 = null;
                } else {
                    lNd998w3 = lNd998w2;
                }
                if (i14 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function1) objSgXstV2;
                }
                if (i18 != 0) {
                    rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                } else {
                    rfq3aa8IvfTYNl = rfq3aa9;
                }
                if (i20 != 0) {
                    lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                }
                if (i22 != 0) {
                    f11 = 1.0f;
                } else {
                    f11 = f10;
                }
                if (i24 != 0) {
                    cpUzy2 = null;
                } else {
                    cpUzy2 = cpUzy;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                i26 = i12 >> 6;
                int i21111110 = ((i12 << 3) & 112) | (i26 & 896);
                sFMiYaMK94T.rJCQt16(-1344466369);
                sFMiYaMK94T.rJCQt16(-1746271574);
                zANB31q = ((((i21111110 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i21111110 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i21111110 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i21111110 & 384) == 256);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    obj = null;
                    objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    obj = null;
                    objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                QwG7ExJ qwG7ExJYxejkub117 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                sFMiYaMK94T.uYRSwDm();
                zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub117);
                if (zwLPSrZIvfTYNl != null) {
                    sFMiYaMK94T.rJCQt16(-876415672);
                    int i21111111 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                    sFMiYa2 = sFMiYaMK94T;
                    jqavh3 = jqavh2;
                    androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i21111111, 128);
                    sFMiYa2.uYRSwDm();
                    lNd998w4 = lNd998w3;
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    if (lNd998w3 != null) {
                        sFMiYa2.rJCQt16(-876278683);
                        int i3116 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        jqavh3 = jqavh2;
                        lNd998w4 = lNd998w3;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i3116, 0);
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.uYRSwDm();
                    } else {
                        jqavh3 = jqavh2;
                        lNd998w4 = lNd998w3;
                        sFMiYa2.rJCQt16(-876083600);
                        sFMiYa2.uYRSwDm();
                    }
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                cpUzy3 = cpUzy2;
                f12 = f11;
                lx1jI2 = lx1jIIvfTYNl;
                rfq3aa10 = rfq3aa8IvfTYNl;
            }
            function3 = function2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.LksRT6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return RkdvoZ.osx7Pl0E(imageUrl, lNd998w4, contentDescription, jqavh3, function3, rfq3aa10, lx1jI2, f12, cpUzy3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i12 |= 24576;
        function2 = function1;
        i18 = i11 & 32;
        if (i18 != 0) {
            i12 |= 196608;
            rfq3aa9 = rfq3aa8;
        } else {
            rfq3aa9 = rfq3aa8;
            if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.mTWLV(rfq3aa9)) {
                    i19 = 131072;
                } else {
                    i19 = 65536;
                }
                i12 |= i19;
            }
        }
        i20 = i11 & 64;
        if (i20 != 0) {
            i12 |= 1572864;
            lx1jIIvfTYNl = lx1jI;
        } else {
            lx1jIIvfTYNl = lx1jI;
            if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.mTWLV(lx1jIIvfTYNl)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
        }
        i22 = i11 & 128;
        if (i22 != 0) {
            i12 |= 12582912;
        } else if ((i10 & 12582912) == 0) {
            if (sFMiYaMK94T.oyaOvpOs(f10)) {
                i23 = 8388608;
            } else {
                i23 = 4194304;
            }
            i12 |= i23;
        }
        i24 = i11 & 256;
        if (i24 != 0) {
            if ((i10 & 100663296) == 0) {
                if (sFMiYaMK94T.mTWLV(cpUzy)) {
                    i25 = 67108864;
                } else {
                    i25 = 33554432;
                }
                i12 |= i25;
            }
            if ((i12 & 38347923) == 38347922) {
                if (i27 != 0) {
                    lNd998w3 = null;
                } else {
                    lNd998w3 = lNd998w2;
                }
                if (i14 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function1) objSgXstV2;
                }
                if (i18 != 0) {
                    rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                } else {
                    rfq3aa8IvfTYNl = rfq3aa9;
                }
                if (i20 != 0) {
                    lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                }
                if (i22 != 0) {
                    f11 = 1.0f;
                } else {
                    f11 = f10;
                }
                if (i24 != 0) {
                    cpUzy2 = null;
                } else {
                    cpUzy2 = cpUzy;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                i26 = i12 >> 6;
                int i21111112 = ((i12 << 3) & 112) | (i26 & 896);
                sFMiYaMK94T.rJCQt16(-1344466369);
                sFMiYaMK94T.rJCQt16(-1746271574);
                zANB31q = ((((i21111112 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i21111112 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i21111112 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i21111112 & 384) == 256);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    obj = null;
                    objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    obj = null;
                    objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                QwG7ExJ qwG7ExJYxejkub118 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                sFMiYaMK94T.uYRSwDm();
                zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub118);
                if (zwLPSrZIvfTYNl != null) {
                    sFMiYaMK94T.rJCQt16(-876415672);
                    int i21111113 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                    sFMiYa2 = sFMiYaMK94T;
                    jqavh3 = jqavh2;
                    androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i21111113, 128);
                    sFMiYa2.uYRSwDm();
                    lNd998w4 = lNd998w3;
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    if (lNd998w3 != null) {
                        sFMiYa2.rJCQt16(-876278683);
                        int i3117 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        jqavh3 = jqavh2;
                        lNd998w4 = lNd998w3;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i3117, 0);
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.uYRSwDm();
                    } else {
                        jqavh3 = jqavh2;
                        lNd998w4 = lNd998w3;
                        sFMiYa2.rJCQt16(-876083600);
                        sFMiYa2.uYRSwDm();
                    }
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                cpUzy3 = cpUzy2;
                f12 = f11;
                lx1jI2 = lx1jIIvfTYNl;
                rfq3aa10 = rfq3aa8IvfTYNl;
            } else {
                if (i27 != 0) {
                    lNd998w3 = null;
                } else {
                    lNd998w3 = lNd998w2;
                }
                if (i14 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function1) objSgXstV2;
                }
                if (i18 != 0) {
                    rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                } else {
                    rfq3aa8IvfTYNl = rfq3aa9;
                }
                if (i20 != 0) {
                    lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                }
                if (i22 != 0) {
                    f11 = 1.0f;
                } else {
                    f11 = f10;
                }
                if (i24 != 0) {
                    cpUzy2 = null;
                } else {
                    cpUzy2 = cpUzy;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                i26 = i12 >> 6;
                int i21111114 = ((i12 << 3) & 112) | (i26 & 896);
                sFMiYaMK94T.rJCQt16(-1344466369);
                sFMiYaMK94T.rJCQt16(-1746271574);
                zANB31q = ((((i21111114 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i21111114 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i21111114 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i21111114 & 384) == 256);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    obj = null;
                    objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    obj = null;
                    objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                QwG7ExJ qwG7ExJYxejkub119 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
                sFMiYaMK94T.uYRSwDm();
                zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub119);
                if (zwLPSrZIvfTYNl != null) {
                    sFMiYaMK94T.rJCQt16(-876415672);
                    int i21111115 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                    sFMiYa2 = sFMiYaMK94T;
                    jqavh3 = jqavh2;
                    androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i21111115, 128);
                    sFMiYa2.uYRSwDm();
                    lNd998w4 = lNd998w3;
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    if (lNd998w3 != null) {
                        sFMiYa2.rJCQt16(-876278683);
                        int i3118 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                        jqavh3 = jqavh2;
                        lNd998w4 = lNd998w3;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i3118, 0);
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.uYRSwDm();
                    } else {
                        jqavh3 = jqavh2;
                        lNd998w4 = lNd998w3;
                        sFMiYa2.rJCQt16(-876083600);
                        sFMiYa2.uYRSwDm();
                    }
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                cpUzy3 = cpUzy2;
                f12 = f11;
                lx1jI2 = lx1jIIvfTYNl;
                rfq3aa10 = rfq3aa8IvfTYNl;
            }
            function3 = function2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.LksRT6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return RkdvoZ.osx7Pl0E(imageUrl, lNd998w4, contentDescription, jqavh3, function3, rfq3aa10, lx1jI2, f12, cpUzy3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i12 |= 100663296;
        if ((i12 & 38347923) == 38347922) {
            if (i27 != 0) {
                lNd998w3 = null;
            } else {
                lNd998w3 = lNd998w2;
            }
            if (i14 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (i16 != 0) {
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                function2 = (Function1) objSgXstV2;
            }
            if (i18 != 0) {
                rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
            } else {
                rfq3aa8IvfTYNl = rfq3aa9;
            }
            if (i20 != 0) {
                lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
            }
            if (i22 != 0) {
                f11 = 1.0f;
            } else {
                f11 = f10;
            }
            if (i24 != 0) {
                cpUzy2 = null;
            } else {
                cpUzy2 = cpUzy;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            i26 = i12 >> 6;
            int i21111116 = ((i12 << 3) & 112) | (i26 & 896);
            sFMiYaMK94T.rJCQt16(-1344466369);
            sFMiYaMK94T.rJCQt16(-1746271574);
            zANB31q = ((((i21111116 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i21111116 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i21111116 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i21111116 & 384) == 256);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                obj = null;
                objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                obj = null;
                objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            QwG7ExJ qwG7ExJYxejkub1110 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
            sFMiYaMK94T.uYRSwDm();
            zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub1110);
            if (zwLPSrZIvfTYNl != null) {
                sFMiYaMK94T.rJCQt16(-876415672);
                int i21111117 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                sFMiYa2 = sFMiYaMK94T;
                jqavh3 = jqavh2;
                androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i21111117, 128);
                sFMiYa2.uYRSwDm();
                lNd998w4 = lNd998w3;
            } else {
                sFMiYa2 = sFMiYaMK94T;
                if (lNd998w3 != null) {
                    sFMiYa2.rJCQt16(-876278683);
                    int i3119 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                    jqavh3 = jqavh2;
                    lNd998w4 = lNd998w3;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i3119, 0);
                    sFMiYa2 = sFMiYa2;
                    sFMiYa2.uYRSwDm();
                } else {
                    jqavh3 = jqavh2;
                    lNd998w4 = lNd998w3;
                    sFMiYa2.rJCQt16(-876083600);
                    sFMiYa2.uYRSwDm();
                }
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            cpUzy3 = cpUzy2;
            f12 = f11;
            lx1jI2 = lx1jIIvfTYNl;
            rfq3aa10 = rfq3aa8IvfTYNl;
        } else {
            if (i27 != 0) {
                lNd998w3 = null;
            } else {
                lNd998w3 = lNd998w2;
            }
            if (i14 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (i16 != 0) {
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.H8UuVVi
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return RkdvoZ.zDWsfFRp((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                function2 = (Function1) objSgXstV2;
            }
            if (i18 != 0) {
                rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
            } else {
                rfq3aa8IvfTYNl = rfq3aa9;
            }
            if (i20 != 0) {
                lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
            }
            if (i22 != 0) {
                f11 = 1.0f;
            } else {
                f11 = f10;
            }
            if (i24 != 0) {
                cpUzy2 = null;
            } else {
                cpUzy2 = cpUzy;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(571316114, i12, -1, "com.paytm.android.chat.ui.components.common.PaytmNetworkImage (PaytmImage.kt:49)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            i26 = i12 >> 6;
            int i21111118 = ((i12 << 3) & 112) | (i26 & 896);
            sFMiYaMK94T.rJCQt16(-1344466369);
            sFMiYaMK94T.rJCQt16(-1746271574);
            zANB31q = ((((i21111118 & 112) ^ 48) <= 32 && sFMiYaMK94T.mTWLV(imageUrl)) || (i21111118 & 48) == 32) | sFMiYaMK94T.aNB31q(context) | ((((i21111118 & 896) ^ 384) <= 256 && sFMiYaMK94T.mTWLV(function2)) || (i21111118 & 384) == 256);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                obj = null;
                objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                obj = null;
                objSgXstV = new com.paytm.android.chat.utils.Qq2TyU2J(imageUrl, context, function2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            QwG7ExJ qwG7ExJYxejkub1111 = SvaBAkIt.yxejkub(obj, (Function2) objSgXstV, sFMiYaMK94T, 6);
            sFMiYaMK94T.uYRSwDm();
            zwLPSrZIvfTYNl = ivfTYNl(qwG7ExJYxejkub1111);
            if (zwLPSrZIvfTYNl != null) {
                sFMiYaMK94T.rJCQt16(-876415672);
                int i21111119 = ((i12 >> 3) & 1008) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                sFMiYa2 = sFMiYaMK94T;
                jqavh3 = jqavh2;
                androidx.compose.foundation.O0DWnU.eLbhX59K(zwLPSrZIvfTYNl, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, 0, sFMiYa2, i21111119, 128);
                sFMiYa2.uYRSwDm();
                lNd998w4 = lNd998w3;
            } else {
                sFMiYa2 = sFMiYaMK94T;
                if (lNd998w3 != null) {
                    sFMiYa2.rJCQt16(-876278683);
                    int i31110 = ((i12 >> 3) & 1022) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26);
                    jqavh3 = jqavh2;
                    lNd998w4 = lNd998w3;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998w4, contentDescription, jqavh3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, sFMiYa2, i31110, 0);
                    sFMiYa2 = sFMiYa2;
                    sFMiYa2.uYRSwDm();
                } else {
                    jqavh3 = jqavh2;
                    lNd998w4 = lNd998w3;
                    sFMiYa2.rJCQt16(-876083600);
                    sFMiYa2.uYRSwDm();
                }
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            cpUzy3 = cpUzy2;
            f12 = f11;
            lx1jI2 = lx1jIIvfTYNl;
            rfq3aa10 = rfq3aa8IvfTYNl;
        }
        function3 = function2;
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.LksRT6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return RkdvoZ.osx7Pl0E(imageUrl, lNd998w4, contentDescription, jqavh3, function3, rfq3aa10, lx1jI2, f12, cpUzy3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final ZwLPSrZ ivfTYNl(QwG7ExJ qwG7ExJ) {
        return (ZwLPSrZ) qwG7ExJ.getValue();
    }

    public static final Unit osx7Pl0E(String str, androidx.compose.ui.graphics.painter.LNd998w lNd998w, String str2, androidx.compose.ui.JQAVH jqavh, Function1 function1, androidx.compose.ui.RFQ3AA8 rfq3aa8, androidx.compose.ui.layout.Lx1jI lx1jI, float f10, CpUzy cpUzy, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        eLbhX59K(str, lNd998w, str2, jqavh, function1, rfq3aa8, lx1jI, f10, cpUzy, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jR) {
        Intrinsics.checkNotNullParameter(c1237MY3jR, "<this>");
        return Unit.INSTANCE;
    }
}
