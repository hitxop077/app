package com.paytm.android.chat.ui.components.common;

import androidx.compose.material.HTDmd;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IY86dI;
import com.paytm.network.utils.RedirectTrail;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class SFMiYa {
    /* JADX WARN: Code duplicated, block: B:101:0x0146  */
    /* JADX WARN: Code duplicated, block: B:103:0x0151  */
    /* JADX WARN: Code duplicated, block: B:105:0x0157  */
    /* JADX WARN: Code duplicated, block: B:107:0x015d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0160  */
    /* JADX WARN: Code duplicated, block: B:112:0x0169  */
    /* JADX WARN: Code duplicated, block: B:114:0x0170  */
    /* JADX WARN: Code duplicated, block: B:116:0x0176  */
    /* JADX WARN: Code duplicated, block: B:118:0x017c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0181  */
    /* JADX WARN: Code duplicated, block: B:123:0x0188  */
    /* JADX WARN: Code duplicated, block: B:125:0x018d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0193  */
    /* JADX WARN: Code duplicated, block: B:129:0x0199  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:137:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:140:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:142:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:148:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:152:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:157:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:159:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:161:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:163:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:164:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:168:0x0208  */
    /* JADX WARN: Code duplicated, block: B:170:0x020f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0213  */
    /* JADX WARN: Code duplicated, block: B:174:0x021d  */
    /* JADX WARN: Code duplicated, block: B:175:0x0220  */
    /* JADX WARN: Code duplicated, block: B:179:0x0228  */
    /* JADX WARN: Code duplicated, block: B:180:0x022d  */
    /* JADX WARN: Code duplicated, block: B:182:0x0233  */
    /* JADX WARN: Code duplicated, block: B:184:0x0239  */
    /* JADX WARN: Code duplicated, block: B:185:0x023c  */
    /* JADX WARN: Code duplicated, block: B:189:0x0244  */
    /* JADX WARN: Code duplicated, block: B:190:0x0249  */
    /* JADX WARN: Code duplicated, block: B:192:0x024f  */
    /* JADX WARN: Code duplicated, block: B:194:0x0255  */
    /* JADX WARN: Code duplicated, block: B:195:0x0258  */
    /* JADX WARN: Code duplicated, block: B:199:0x0260  */
    /* JADX WARN: Code duplicated, block: B:201:0x0266  */
    /* JADX WARN: Code duplicated, block: B:204:0x026f  */
    /* JADX WARN: Code duplicated, block: B:206:0x0274  */
    /* JADX WARN: Code duplicated, block: B:209:0x0280  */
    /* JADX WARN: Code duplicated, block: B:215:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:217:0x02be  */
    /* JADX WARN: Code duplicated, block: B:224:0x02f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:225:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:227:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:228:0x032e  */
    /* JADX WARN: Code duplicated, block: B:230:0x0332  */
    /* JADX WARN: Code duplicated, block: B:232:0x0337  */
    /* JADX WARN: Code duplicated, block: B:233:0x033e  */
    /* JADX WARN: Code duplicated, block: B:235:0x0342  */
    /* JADX WARN: Code duplicated, block: B:237:0x034a  */
    /* JADX WARN: Code duplicated, block: B:238:0x034c  */
    /* JADX WARN: Code duplicated, block: B:240:0x0350  */
    /* JADX WARN: Code duplicated, block: B:242:0x0353  */
    /* JADX WARN: Code duplicated, block: B:243:0x0355  */
    /* JADX WARN: Code duplicated, block: B:245:0x0359  */
    /* JADX WARN: Code duplicated, block: B:246:0x0360  */
    /* JADX WARN: Code duplicated, block: B:248:0x0364  */
    /* JADX WARN: Code duplicated, block: B:249:0x0366  */
    /* JADX WARN: Code duplicated, block: B:251:0x036a  */
    /* JADX WARN: Code duplicated, block: B:252:0x036d  */
    /* JADX WARN: Code duplicated, block: B:254:0x0371  */
    /* JADX WARN: Code duplicated, block: B:255:0x0378  */
    /* JADX WARN: Code duplicated, block: B:257:0x037c  */
    /* JADX WARN: Code duplicated, block: B:259:0x0384  */
    /* JADX WARN: Code duplicated, block: B:261:0x0388  */
    /* JADX WARN: Code duplicated, block: B:262:0x038c  */
    /* JADX WARN: Code duplicated, block: B:264:0x0390  */
    /* JADX WARN: Code duplicated, block: B:265:0x0395  */
    /* JADX WARN: Code duplicated, block: B:267:0x0399  */
    /* JADX WARN: Code duplicated, block: B:269:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:271:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:274:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:276:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:279:0x040b  */
    /* JADX WARN: Code duplicated, block: B:282:0x0422  */
    /* JADX WARN: Code duplicated, block: B:285:0x042c  */
    /* JADX WARN: Code duplicated, block: B:289:0x045d  */
    /* JADX WARN: Code duplicated, block: B:291:0x0465 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:300:0x0480  */
    /* JADX WARN: Code duplicated, block: B:304:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:308:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:313:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00be  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00de  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:80:0x0109  */
    /* JADX WARN: Code duplicated, block: B:82:0x0110  */
    /* JADX WARN: Code duplicated, block: B:84:0x0116  */
    /* JADX WARN: Code duplicated, block: B:86:0x011c  */
    /* JADX WARN: Code duplicated, block: B:87:0x011f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0128  */
    /* JADX WARN: Code duplicated, block: B:92:0x012d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0133  */
    /* JADX WARN: Code duplicated, block: B:96:0x0139  */
    /* JADX WARN: Code duplicated, block: B:97:0x013c  */
    public static final void eLbhX59K(final String text, String str, androidx.compose.ui.text.EY5bX eY5bX, androidx.compose.ui.JQAVH jqavh, long j10, long j11, androidx.compose.ui.text.font.IMpOqqn iMpOqqn, androidx.compose.ui.text.font.ZKBAd zKBAd, androidx.compose.ui.text.font.VI3TfJlk vI3TfJlk, long j12, androidx.compose.ui.text.style.Lx1jI lx1jI, androidx.compose.ui.text.style.JQAVH jqavh2, long j13, int i10, boolean z10, int i11, Map map, Function1 function1, androidx.compose.ui.text.ZTkvew3 zTkvew3, androidx.compose.runtime.SFMiYa sFMiYa, final int i12, final int i13, final int i14) {
        int i15;
        String str2;
        int i16;
        int i17;
        int i18;
        androidx.compose.ui.text.EY5bX eY5bX2;
        boolean z11;
        androidx.compose.ui.JQAVH jqavh3;
        int i19;
        int i20;
        int i21;
        long jEszJ2B0a;
        int i22;
        int i23;
        int i24;
        int i25;
        androidx.compose.ui.text.font.ZKBAd zKBAd2;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int iEszJ2B0a;
        int i39;
        int i40;
        boolean z12;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        int i47;
        int i48;
        androidx.compose.ui.text.EY5bX eY5bX3;
        long jOsx7Pl0E;
        androidx.compose.ui.text.font.IMpOqqn iMpOqqn2;
        androidx.compose.ui.text.font.VI3TfJlk vI3TfJlk2;
        long jEszJ2B0a2;
        androidx.compose.ui.text.style.Lx1jI lx1jI2;
        androidx.compose.ui.text.style.JQAVH jqavh4;
        long jEszJ2B0a3;
        int i49;
        Map mapEmptyMap;
        Function1 function2;
        androidx.compose.ui.text.ZTkvew3 zTkvew4;
        boolean z13;
        int i50;
        int i51;
        long j14;
        androidx.compose.ui.text.style.Lx1jI lx1jI3;
        Map map2;
        long j15;
        long j16;
        int i52;
        int i53;
        androidx.compose.ui.text.font.VI3TfJlk vI3TfJlk3;
        androidx.compose.ui.text.font.ZKBAd zKBAd3;
        androidx.compose.ui.text.style.JQAVH jqavh5;
        long j17;
        androidx.compose.ui.JQAVH jqavh6;
        Object objSgXstV;
        String lowerCase;
        int i54;
        boolean z14;
        androidx.compose.ui.text.LNd998w.MY3jR mY3jR;
        int i55;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final String str3;
        final androidx.compose.ui.text.EY5bX eY5bX4;
        final androidx.compose.ui.JQAVH jqavh7;
        final long j18;
        final long j19;
        final androidx.compose.ui.text.font.IMpOqqn iMpOqqn3;
        final androidx.compose.ui.text.font.ZKBAd zKBAd4;
        final androidx.compose.ui.text.font.VI3TfJlk vI3TfJlk4;
        final long j20;
        final androidx.compose.ui.text.style.Lx1jI lx1jI4;
        final androidx.compose.ui.text.style.JQAVH jqavh8;
        final long j21;
        final int i56;
        final boolean z15;
        final int i57;
        final Map map3;
        final Function1 function3;
        final androidx.compose.ui.text.ZTkvew3 zTkvew5;
        char cCharAt;
        OTtpwH oTtpwHNyeBEo;
        int i58;
        Intrinsics.checkNotNullParameter(text, "text");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1738717028);
        if ((i14 & 1) != 0) {
            i15 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            i15 = i12 | (sFMiYaMK94T.mTWLV(text) ? 4 : 2);
        } else {
            i15 = i12;
        }
        int i59 = i14 & 2;
        if (i59 != 0) {
            str2 = str;
            i17 = i15 | 48;
            i16 = 16;
        } else {
            str2 = str;
            if ((i12 & 48) == 0) {
                i16 = 16;
                i15 |= sFMiYaMK94T.mTWLV(str2) ? 32 : 16;
            } else {
                i16 = 16;
            }
            i17 = i15;
        }
        int i60 = i14 & 4;
        if (i60 != 0) {
            i17 |= 384;
            eY5bX2 = eY5bX;
            i18 = 100663296;
        } else {
            i18 = 100663296;
            if ((i12 & 384) == 0) {
                eY5bX2 = eY5bX;
                i17 |= sFMiYaMK94T.mTWLV(eY5bX2) ? 256 : 128;
            } else {
                eY5bX2 = eY5bX;
            }
        }
        int i61 = i14 & 8;
        if (i61 == 0) {
            z11 = true;
            if ((i12 & 3072) == 0) {
                jqavh3 = jqavh;
                i17 |= sFMiYaMK94T.mTWLV(jqavh3) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i19 = i14 & 16;
            if (i19 != 0) {
                i17 |= 24576;
            } else if ((i12 & 24576) == 0) {
                if (sFMiYaMK94T.bsO5Vo(j10)) {
                    i20 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i20 = 8192;
                }
                i17 |= i20;
            }
            i21 = i14 & 32;
            if (i21 != 0) {
                i17 |= 196608;
                jEszJ2B0a = j11;
            } else {
                jEszJ2B0a = j11;
                if ((i12 & 196608) == 0) {
                    if (sFMiYaMK94T.bsO5Vo(jEszJ2B0a)) {
                        i22 = 131072;
                    } else {
                        i22 = 65536;
                    }
                    i17 |= i22;
                }
            }
            i23 = i14 & 64;
            if (i23 != 0) {
                i17 |= 1572864;
            } else if ((i12 & 1572864) == 0) {
                if (sFMiYaMK94T.mTWLV(iMpOqqn)) {
                    i24 = 1048576;
                } else {
                    i24 = 524288;
                }
                i17 |= i24;
            }
            i25 = i14 & 128;
            if (i25 != 0) {
                i17 |= 12582912;
                zKBAd2 = zKBAd;
            } else {
                zKBAd2 = zKBAd;
                if ((i12 & 12582912) == 0) {
                    if (sFMiYaMK94T.mTWLV(zKBAd2)) {
                        i26 = 8388608;
                    } else {
                        i26 = 4194304;
                    }
                    i17 |= i26;
                }
            }
            i27 = i14 & 256;
            if (i27 != 0) {
                i17 |= i18;
            } else if ((i12 & i18) == 0) {
                if (sFMiYaMK94T.mTWLV(vI3TfJlk)) {
                    i28 = 67108864;
                } else {
                    i28 = 33554432;
                }
                i17 |= i28;
            }
            i29 = i14 & ConstantsKt.MINIMUM_BLOCK_SIZE;
            if (i29 != 0) {
                i17 |= 805306368;
            } else if ((i12 & 805306368) == 0) {
                if (sFMiYaMK94T.bsO5Vo(j12)) {
                    i30 = 536870912;
                } else {
                    i30 = 268435456;
                }
                i17 |= i30;
            }
            i31 = i14 & RedirectTrail.MAX_SERIALIZED_LEN;
            if (i31 != 0) {
                i32 = i13 | 6;
            } else if ((i13 & 6) == 0) {
                i32 = i13 | (sFMiYaMK94T.mTWLV(lx1jI) ? 4 : 2);
            } else {
                i32 = i13;
            }
            i33 = i14 & EmiUtil.EMI_PLAN_REQUEST_CODE;
            if (i33 != 0) {
                i32 |= 48;
            } else if ((i13 & 48) == 0) {
                if (sFMiYaMK94T.mTWLV(jqavh2)) {
                    i16 = 32;
                }
                i32 |= i16;
            }
            i34 = i32;
            i35 = i14 & 4096;
            if (i35 != 0) {
                i36 = i34 | 384;
            } else if ((i13 & 384) == 0) {
                if (sFMiYaMK94T.bsO5Vo(j13)) {
                    i37 = 256;
                } else {
                    i37 = 128;
                }
                i36 = i34 | i37;
            } else {
                i36 = i34;
            }
            i38 = i14 & 8192;
            if (i38 != 0) {
                if ((i13 & 3072) == 0) {
                    iEszJ2B0a = i10;
                    if (sFMiYaMK94T.n84TFkA9(iEszJ2B0a)) {
                        i39 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i39 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i36 |= i39;
                }
                i40 = i14 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                if (i40 != 0) {
                    if ((i13 & 24576) == 0) {
                        z12 = z10;
                        if (sFMiYaMK94T.rtsRj(z12)) {
                            i41 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i41 = 8192;
                        }
                        i36 |= i41;
                    }
                    i42 = i14 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
                    if (i42 != 0) {
                        if ((i13 & 196608) == 0) {
                            int i62 = i36;
                            if (sFMiYaMK94T.n84TFkA9(i11)) {
                                i43 = 131072;
                            } else {
                                i43 = 65536;
                            }
                            i44 = i62 | i43;
                        }
                        i45 = i14 & 65536;
                        if (i45 != 0) {
                            i44 |= 1572864;
                        } else if ((i13 & 1572864) == 0) {
                            if (sFMiYaMK94T.aNB31q(map)) {
                                i46 = 1048576;
                            } else {
                                i46 = 524288;
                            }
                            i44 |= i46;
                        }
                        i47 = i14 & 131072;
                        if (i47 != 0) {
                            i44 |= 12582912;
                        } else if ((i13 & 12582912) == 0) {
                            if (sFMiYaMK94T.aNB31q(function1)) {
                                i48 = 8388608;
                            } else {
                                i48 = 4194304;
                            }
                            i44 |= i48;
                        }
                        if ((i13 & i18) != 0) {
                            if ((i14 & 262144) == 0 || !sFMiYaMK94T.mTWLV(zTkvew3)) {
                                i58 = 33554432;
                            } else {
                                i58 = 67108864;
                            }
                            i44 |= i58;
                        }
                        if ((i17 & 306783379) != 306783378 && (i44 & 38347923) == 38347922 && sFMiYaMK94T.aXYSYCVY()) {
                            sFMiYaMK94T.qLLw0g();
                            lx1jI4 = lx1jI;
                            j21 = j13;
                            i57 = i11;
                            map3 = map;
                            function3 = function1;
                            zTkvew5 = zTkvew3;
                            z15 = z12;
                            sFMiYa2 = sFMiYaMK94T;
                            i56 = iEszJ2B0a;
                            j19 = jEszJ2B0a;
                            zKBAd4 = zKBAd2;
                            jqavh7 = jqavh3;
                            str3 = str2;
                            eY5bX4 = eY5bX2;
                            j18 = j10;
                            iMpOqqn3 = iMpOqqn;
                            vI3TfJlk4 = vI3TfJlk;
                            j20 = j12;
                            jqavh8 = jqavh2;
                        } else {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i12 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                                if (i59 != 0) {
                                    str2 = "";
                                }
                                if (i60 != 0) {
                                    eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                                } else {
                                    eY5bX3 = eY5bX2;
                                }
                                if (i61 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i19 != 0) {
                                    jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                                } else {
                                    jOsx7Pl0E = j10;
                                }
                                if (i21 != 0) {
                                    jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                                }
                                if (i23 != 0) {
                                    iMpOqqn2 = null;
                                } else {
                                    iMpOqqn2 = iMpOqqn;
                                }
                                if (i25 != 0) {
                                    zKBAd2 = null;
                                }
                                if (i27 != 0) {
                                    vI3TfJlk2 = null;
                                } else {
                                    vI3TfJlk2 = vI3TfJlk;
                                }
                                if (i29 != 0) {
                                    jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                                } else {
                                    jEszJ2B0a2 = j12;
                                }
                                if (i31 != 0) {
                                    lx1jI2 = null;
                                } else {
                                    lx1jI2 = lx1jI;
                                }
                                if (i33 != 0) {
                                    jqavh4 = null;
                                } else {
                                    jqavh4 = jqavh2;
                                }
                                if (i35 != 0) {
                                    jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                                } else {
                                    jEszJ2B0a3 = j13;
                                }
                                if (i38 != 0) {
                                    iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                                }
                                if (i40 != 0) {
                                    z12 = z11;
                                }
                                if (i42 != 0) {
                                    i49 = IntCompanionObject.MAX_VALUE;
                                } else {
                                    i49 = i11;
                                }
                                if (i45 != 0) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = map;
                                }
                                if (i47 != 0) {
                                    sFMiYaMK94T.rJCQt16(1849434622);
                                    objSgXstV = sFMiYaMK94T.sgXstV();
                                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV);
                                    }
                                    function2 = (Function1) objSgXstV;
                                    sFMiYaMK94T.uYRSwDm();
                                } else {
                                    function2 = function1;
                                }
                                if ((i14 & 262144) != 0) {
                                    i44 &= -234881025;
                                    zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                                } else {
                                    zTkvew4 = zTkvew3;
                                }
                                z13 = z12;
                                i50 = i49;
                                i51 = iEszJ2B0a;
                                j14 = jEszJ2B0a;
                                lx1jI3 = lx1jI2;
                                map2 = mapEmptyMap;
                                j15 = jOsx7Pl0E;
                                j16 = jEszJ2B0a2;
                                i52 = i44;
                                eY5bX2 = eY5bX3;
                                i53 = -1738717028;
                                vI3TfJlk3 = vI3TfJlk2;
                                zKBAd3 = zKBAd2;
                                jqavh5 = jqavh4;
                                j17 = jEszJ2B0a3;
                                jqavh6 = jqavh3;
                            } else {
                                sFMiYaMK94T.qLLw0g();
                                if ((i14 & 262144) != 0) {
                                    i44 &= -234881025;
                                }
                                j15 = j10;
                                iMpOqqn2 = iMpOqqn;
                                vI3TfJlk3 = vI3TfJlk;
                                j16 = j12;
                                lx1jI3 = lx1jI;
                                jqavh5 = jqavh2;
                                i50 = i11;
                                map2 = map;
                                function2 = function1;
                                zTkvew4 = zTkvew3;
                                z13 = z12;
                                i51 = iEszJ2B0a;
                                j14 = jEszJ2B0a;
                                zKBAd3 = zKBAd2;
                                jqavh6 = jqavh3;
                                i52 = i44;
                                i53 = -1738717028;
                                j17 = j13;
                            }
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                            }
                            Locale locale = Locale.ROOT;
                            lowerCase = str2.toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            i54 = 0;
                            if (StringsKt.isBlank(lowerCase) && StringsKt.contains(text, lowerCase, z11)) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            String lowerCase2 = text.toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) lowerCase2, lowerCase, 0, false, 6, (Object) null);
                            int length = lowerCase.length() + iIndexOf$default;
                            mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                            i55 = 0;
                            while (i54 < text.length()) {
                                cCharAt = text.charAt(i54);
                                int i63 = i55 + 1;
                                if (z14 || iIndexOf$default > i55 || i55 >= length) {
                                    mY3jR.zPJpxWz(String.valueOf(cCharAt));
                                } else {
                                    int iMTWLV = mY3jR.mTWLV(eY5bX2);
                                    try {
                                        mY3jR.zPJpxWz(String.valueOf(cCharAt));
                                        Unit unit = Unit.INSTANCE;
                                        mY3jR.uTIfLNK0(iMTWLV);
                                    } catch (Throwable th2) {
                                        mY3jR.uTIfLNK0(iMTWLV);
                                        throw th2;
                                    }
                                }
                                i54++;
                                i55 = i63;
                            }
                            int i64 = i52 << 24;
                            int i65 = (i52 >> 6) & 8190;
                            int i66 = i52 >> 3;
                            sFMiYa2 = sFMiYaMK94T;
                            HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i64) | (i64 & 1879048192), i65 | (458752 & i66) | (3670016 & i66) | (i66 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            str3 = str2;
                            eY5bX4 = eY5bX2;
                            jqavh7 = jqavh6;
                            j18 = j15;
                            j19 = j14;
                            iMpOqqn3 = iMpOqqn2;
                            zKBAd4 = zKBAd3;
                            vI3TfJlk4 = vI3TfJlk3;
                            j20 = j16;
                            lx1jI4 = lx1jI3;
                            jqavh8 = jqavh5;
                            j21 = j17;
                            i56 = i51;
                            z15 = z13;
                            i57 = i50;
                            map3 = map2;
                            function3 = function2;
                            zTkvew5 = zTkvew4;
                        }
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.VVpVRy
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return SFMiYa.ivfTYNl(text, str3, eY5bX4, jqavh7, j18, j19, iMpOqqn3, zKBAd4, vI3TfJlk4, j20, lx1jI4, jqavh8, j21, i56, z15, i57, map3, function3, zTkvew5, i12, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i36 |= 196608;
                    i44 = i36;
                    i45 = i14 & 65536;
                    if (i45 != 0) {
                        i44 |= 1572864;
                    } else if ((i13 & 1572864) == 0) {
                        if (sFMiYaMK94T.aNB31q(map)) {
                            i46 = 1048576;
                        } else {
                            i46 = 524288;
                        }
                        i44 |= i46;
                    }
                    i47 = i14 & 131072;
                    if (i47 != 0) {
                        i44 |= 12582912;
                    } else if ((i13 & 12582912) == 0) {
                        if (sFMiYaMK94T.aNB31q(function1)) {
                            i48 = 8388608;
                        } else {
                            i48 = 4194304;
                        }
                        i44 |= i48;
                    }
                    if ((i13 & i18) != 0) {
                        if ((i14 & 262144) == 0) {
                            i58 = 33554432;
                        } else {
                            i58 = 33554432;
                        }
                        i44 |= i58;
                    }
                    if ((i17 & 306783379) != 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i12 & 1) != 0) {
                            if (i59 != 0) {
                                str2 = "";
                            }
                            if (i60 != 0) {
                                eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                            } else {
                                eY5bX3 = eY5bX2;
                            }
                            if (i61 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i19 != 0) {
                                jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                            } else {
                                jOsx7Pl0E = j10;
                            }
                            if (i21 != 0) {
                                jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            }
                            if (i23 != 0) {
                                iMpOqqn2 = null;
                            } else {
                                iMpOqqn2 = iMpOqqn;
                            }
                            if (i25 != 0) {
                                zKBAd2 = null;
                            }
                            if (i27 != 0) {
                                vI3TfJlk2 = null;
                            } else {
                                vI3TfJlk2 = vI3TfJlk;
                            }
                            if (i29 != 0) {
                                jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a2 = j12;
                            }
                            if (i31 != 0) {
                                lx1jI2 = null;
                            } else {
                                lx1jI2 = lx1jI;
                            }
                            if (i33 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i35 != 0) {
                                jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a3 = j13;
                            }
                            if (i38 != 0) {
                                iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i40 != 0) {
                                z12 = z11;
                            }
                            if (i42 != 0) {
                                i49 = IntCompanionObject.MAX_VALUE;
                            } else {
                                i49 = i11;
                            }
                            if (i45 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i47 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            if ((i14 & 262144) != 0) {
                                i44 &= -234881025;
                                zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            } else {
                                zTkvew4 = zTkvew3;
                            }
                            z13 = z12;
                            i50 = i49;
                            i51 = iEszJ2B0a;
                            j14 = jEszJ2B0a;
                            lx1jI3 = lx1jI2;
                            map2 = mapEmptyMap;
                            j15 = jOsx7Pl0E;
                            j16 = jEszJ2B0a2;
                            i52 = i44;
                            eY5bX2 = eY5bX3;
                            i53 = -1738717028;
                            vI3TfJlk3 = vI3TfJlk2;
                            zKBAd3 = zKBAd2;
                            jqavh5 = jqavh4;
                            j17 = jEszJ2B0a3;
                            jqavh6 = jqavh3;
                        } else {
                            if (i59 != 0) {
                                str2 = "";
                            }
                            if (i60 != 0) {
                                eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                            } else {
                                eY5bX3 = eY5bX2;
                            }
                            if (i61 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i19 != 0) {
                                jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                            } else {
                                jOsx7Pl0E = j10;
                            }
                            if (i21 != 0) {
                                jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            }
                            if (i23 != 0) {
                                iMpOqqn2 = null;
                            } else {
                                iMpOqqn2 = iMpOqqn;
                            }
                            if (i25 != 0) {
                                zKBAd2 = null;
                            }
                            if (i27 != 0) {
                                vI3TfJlk2 = null;
                            } else {
                                vI3TfJlk2 = vI3TfJlk;
                            }
                            if (i29 != 0) {
                                jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a2 = j12;
                            }
                            if (i31 != 0) {
                                lx1jI2 = null;
                            } else {
                                lx1jI2 = lx1jI;
                            }
                            if (i33 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i35 != 0) {
                                jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a3 = j13;
                            }
                            if (i38 != 0) {
                                iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i40 != 0) {
                                z12 = z11;
                            }
                            if (i42 != 0) {
                                i49 = IntCompanionObject.MAX_VALUE;
                            } else {
                                i49 = i11;
                            }
                            if (i45 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i47 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            if ((i14 & 262144) != 0) {
                                i44 &= -234881025;
                                zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            } else {
                                zTkvew4 = zTkvew3;
                            }
                            z13 = z12;
                            i50 = i49;
                            i51 = iEszJ2B0a;
                            j14 = jEszJ2B0a;
                            lx1jI3 = lx1jI2;
                            map2 = mapEmptyMap;
                            j15 = jOsx7Pl0E;
                            j16 = jEszJ2B0a2;
                            i52 = i44;
                            eY5bX2 = eY5bX3;
                            i53 = -1738717028;
                            vI3TfJlk3 = vI3TfJlk2;
                            zKBAd3 = zKBAd2;
                            jqavh5 = jqavh4;
                            j17 = jEszJ2B0a3;
                            jqavh6 = jqavh3;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                        }
                        Locale locale2 = Locale.ROOT;
                        lowerCase = str2.toLowerCase(locale2);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        i54 = 0;
                        if (StringsKt.isBlank(lowerCase)) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        String lowerCase3 = text.toLowerCase(locale2);
                        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) lowerCase3, lowerCase, 0, false, 6, (Object) null);
                        int length2 = lowerCase.length() + iIndexOf$default2;
                        mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                        i55 = 0;
                        while (i54 < text.length()) {
                            cCharAt = text.charAt(i54);
                            int i67 = i55 + 1;
                            if (z14) {
                                mY3jR.zPJpxWz(String.valueOf(cCharAt));
                            } else {
                                mY3jR.zPJpxWz(String.valueOf(cCharAt));
                            }
                            i54++;
                            i55 = i67;
                        }
                        int i68 = i52 << 24;
                        int i69 = (i52 >> 6) & 8190;
                        int i610 = i52 >> 3;
                        sFMiYa2 = sFMiYaMK94T;
                        HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i68) | (i68 & 1879048192), i69 | (458752 & i610) | (3670016 & i610) | (i610 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        str3 = str2;
                        eY5bX4 = eY5bX2;
                        jqavh7 = jqavh6;
                        j18 = j15;
                        j19 = j14;
                        iMpOqqn3 = iMpOqqn2;
                        zKBAd4 = zKBAd3;
                        vI3TfJlk4 = vI3TfJlk3;
                        j20 = j16;
                        lx1jI4 = lx1jI3;
                        jqavh8 = jqavh5;
                        j21 = j17;
                        i56 = i51;
                        z15 = z13;
                        i57 = i50;
                        map3 = map2;
                        function3 = function2;
                        zTkvew5 = zTkvew4;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i12 & 1) != 0) {
                            if (i59 != 0) {
                                str2 = "";
                            }
                            if (i60 != 0) {
                                eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                            } else {
                                eY5bX3 = eY5bX2;
                            }
                            if (i61 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i19 != 0) {
                                jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                            } else {
                                jOsx7Pl0E = j10;
                            }
                            if (i21 != 0) {
                                jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            }
                            if (i23 != 0) {
                                iMpOqqn2 = null;
                            } else {
                                iMpOqqn2 = iMpOqqn;
                            }
                            if (i25 != 0) {
                                zKBAd2 = null;
                            }
                            if (i27 != 0) {
                                vI3TfJlk2 = null;
                            } else {
                                vI3TfJlk2 = vI3TfJlk;
                            }
                            if (i29 != 0) {
                                jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a2 = j12;
                            }
                            if (i31 != 0) {
                                lx1jI2 = null;
                            } else {
                                lx1jI2 = lx1jI;
                            }
                            if (i33 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i35 != 0) {
                                jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a3 = j13;
                            }
                            if (i38 != 0) {
                                iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i40 != 0) {
                                z12 = z11;
                            }
                            if (i42 != 0) {
                                i49 = IntCompanionObject.MAX_VALUE;
                            } else {
                                i49 = i11;
                            }
                            if (i45 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i47 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            if ((i14 & 262144) != 0) {
                                i44 &= -234881025;
                                zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            } else {
                                zTkvew4 = zTkvew3;
                            }
                            z13 = z12;
                            i50 = i49;
                            i51 = iEszJ2B0a;
                            j14 = jEszJ2B0a;
                            lx1jI3 = lx1jI2;
                            map2 = mapEmptyMap;
                            j15 = jOsx7Pl0E;
                            j16 = jEszJ2B0a2;
                            i52 = i44;
                            eY5bX2 = eY5bX3;
                            i53 = -1738717028;
                            vI3TfJlk3 = vI3TfJlk2;
                            zKBAd3 = zKBAd2;
                            jqavh5 = jqavh4;
                            j17 = jEszJ2B0a3;
                            jqavh6 = jqavh3;
                        } else {
                            if (i59 != 0) {
                                str2 = "";
                            }
                            if (i60 != 0) {
                                eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                            } else {
                                eY5bX3 = eY5bX2;
                            }
                            if (i61 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i19 != 0) {
                                jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                            } else {
                                jOsx7Pl0E = j10;
                            }
                            if (i21 != 0) {
                                jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            }
                            if (i23 != 0) {
                                iMpOqqn2 = null;
                            } else {
                                iMpOqqn2 = iMpOqqn;
                            }
                            if (i25 != 0) {
                                zKBAd2 = null;
                            }
                            if (i27 != 0) {
                                vI3TfJlk2 = null;
                            } else {
                                vI3TfJlk2 = vI3TfJlk;
                            }
                            if (i29 != 0) {
                                jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a2 = j12;
                            }
                            if (i31 != 0) {
                                lx1jI2 = null;
                            } else {
                                lx1jI2 = lx1jI;
                            }
                            if (i33 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i35 != 0) {
                                jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a3 = j13;
                            }
                            if (i38 != 0) {
                                iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i40 != 0) {
                                z12 = z11;
                            }
                            if (i42 != 0) {
                                i49 = IntCompanionObject.MAX_VALUE;
                            } else {
                                i49 = i11;
                            }
                            if (i45 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i47 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            if ((i14 & 262144) != 0) {
                                i44 &= -234881025;
                                zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            } else {
                                zTkvew4 = zTkvew3;
                            }
                            z13 = z12;
                            i50 = i49;
                            i51 = iEszJ2B0a;
                            j14 = jEszJ2B0a;
                            lx1jI3 = lx1jI2;
                            map2 = mapEmptyMap;
                            j15 = jOsx7Pl0E;
                            j16 = jEszJ2B0a2;
                            i52 = i44;
                            eY5bX2 = eY5bX3;
                            i53 = -1738717028;
                            vI3TfJlk3 = vI3TfJlk2;
                            zKBAd3 = zKBAd2;
                            jqavh5 = jqavh4;
                            j17 = jEszJ2B0a3;
                            jqavh6 = jqavh3;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                        }
                        Locale locale3 = Locale.ROOT;
                        lowerCase = str2.toLowerCase(locale3);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        i54 = 0;
                        if (StringsKt.isBlank(lowerCase)) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        String lowerCase4 = text.toLowerCase(locale3);
                        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                        int iIndexOf$default3 = StringsKt.indexOf$default((CharSequence) lowerCase4, lowerCase, 0, false, 6, (Object) null);
                        int length3 = lowerCase.length() + iIndexOf$default3;
                        mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                        i55 = 0;
                        while (i54 < text.length()) {
                            cCharAt = text.charAt(i54);
                            int i611 = i55 + 1;
                            if (z14) {
                                mY3jR.zPJpxWz(String.valueOf(cCharAt));
                            } else {
                                mY3jR.zPJpxWz(String.valueOf(cCharAt));
                            }
                            i54++;
                            i55 = i611;
                        }
                        int i612 = i52 << 24;
                        int i613 = (i52 >> 6) & 8190;
                        int i614 = i52 >> 3;
                        sFMiYa2 = sFMiYaMK94T;
                        HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i612) | (i612 & 1879048192), i613 | (458752 & i614) | (3670016 & i614) | (i614 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        str3 = str2;
                        eY5bX4 = eY5bX2;
                        jqavh7 = jqavh6;
                        j18 = j15;
                        j19 = j14;
                        iMpOqqn3 = iMpOqqn2;
                        zKBAd4 = zKBAd3;
                        vI3TfJlk4 = vI3TfJlk3;
                        j20 = j16;
                        lx1jI4 = lx1jI3;
                        jqavh8 = jqavh5;
                        j21 = j17;
                        i56 = i51;
                        z15 = z13;
                        i57 = i50;
                        map3 = map2;
                        function3 = function2;
                        zTkvew5 = zTkvew4;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.VVpVRy
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SFMiYa.ivfTYNl(text, str3, eY5bX4, jqavh7, j18, j19, iMpOqqn3, zKBAd4, vI3TfJlk4, j20, lx1jI4, jqavh8, j21, i56, z15, i57, map3, function3, zTkvew5, i12, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i36 |= 24576;
                z12 = z10;
                i42 = i14 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
                if (i42 != 0) {
                    if ((i13 & 196608) == 0) {
                        int i615 = i36;
                        if (sFMiYaMK94T.n84TFkA9(i11)) {
                            i43 = 131072;
                        } else {
                            i43 = 65536;
                        }
                        i44 = i615 | i43;
                    }
                    i45 = i14 & 65536;
                    if (i45 != 0) {
                        i44 |= 1572864;
                    } else if ((i13 & 1572864) == 0) {
                        if (sFMiYaMK94T.aNB31q(map)) {
                            i46 = 1048576;
                        } else {
                            i46 = 524288;
                        }
                        i44 |= i46;
                    }
                    i47 = i14 & 131072;
                    if (i47 != 0) {
                        i44 |= 12582912;
                    } else if ((i13 & 12582912) == 0) {
                        if (sFMiYaMK94T.aNB31q(function1)) {
                            i48 = 8388608;
                        } else {
                            i48 = 4194304;
                        }
                        i44 |= i48;
                    }
                    if ((i13 & i18) != 0) {
                        if ((i14 & 262144) == 0) {
                            i58 = 33554432;
                        } else {
                            i58 = 33554432;
                        }
                        i44 |= i58;
                    }
                    if ((i17 & 306783379) != 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i12 & 1) != 0) {
                            if (i59 != 0) {
                                str2 = "";
                            }
                            if (i60 != 0) {
                                eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                            } else {
                                eY5bX3 = eY5bX2;
                            }
                            if (i61 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i19 != 0) {
                                jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                            } else {
                                jOsx7Pl0E = j10;
                            }
                            if (i21 != 0) {
                                jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            }
                            if (i23 != 0) {
                                iMpOqqn2 = null;
                            } else {
                                iMpOqqn2 = iMpOqqn;
                            }
                            if (i25 != 0) {
                                zKBAd2 = null;
                            }
                            if (i27 != 0) {
                                vI3TfJlk2 = null;
                            } else {
                                vI3TfJlk2 = vI3TfJlk;
                            }
                            if (i29 != 0) {
                                jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a2 = j12;
                            }
                            if (i31 != 0) {
                                lx1jI2 = null;
                            } else {
                                lx1jI2 = lx1jI;
                            }
                            if (i33 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i35 != 0) {
                                jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a3 = j13;
                            }
                            if (i38 != 0) {
                                iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i40 != 0) {
                                z12 = z11;
                            }
                            if (i42 != 0) {
                                i49 = IntCompanionObject.MAX_VALUE;
                            } else {
                                i49 = i11;
                            }
                            if (i45 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i47 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            if ((i14 & 262144) != 0) {
                                i44 &= -234881025;
                                zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            } else {
                                zTkvew4 = zTkvew3;
                            }
                            z13 = z12;
                            i50 = i49;
                            i51 = iEszJ2B0a;
                            j14 = jEszJ2B0a;
                            lx1jI3 = lx1jI2;
                            map2 = mapEmptyMap;
                            j15 = jOsx7Pl0E;
                            j16 = jEszJ2B0a2;
                            i52 = i44;
                            eY5bX2 = eY5bX3;
                            i53 = -1738717028;
                            vI3TfJlk3 = vI3TfJlk2;
                            zKBAd3 = zKBAd2;
                            jqavh5 = jqavh4;
                            j17 = jEszJ2B0a3;
                            jqavh6 = jqavh3;
                        } else {
                            if (i59 != 0) {
                                str2 = "";
                            }
                            if (i60 != 0) {
                                eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                            } else {
                                eY5bX3 = eY5bX2;
                            }
                            if (i61 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i19 != 0) {
                                jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                            } else {
                                jOsx7Pl0E = j10;
                            }
                            if (i21 != 0) {
                                jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            }
                            if (i23 != 0) {
                                iMpOqqn2 = null;
                            } else {
                                iMpOqqn2 = iMpOqqn;
                            }
                            if (i25 != 0) {
                                zKBAd2 = null;
                            }
                            if (i27 != 0) {
                                vI3TfJlk2 = null;
                            } else {
                                vI3TfJlk2 = vI3TfJlk;
                            }
                            if (i29 != 0) {
                                jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a2 = j12;
                            }
                            if (i31 != 0) {
                                lx1jI2 = null;
                            } else {
                                lx1jI2 = lx1jI;
                            }
                            if (i33 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i35 != 0) {
                                jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a3 = j13;
                            }
                            if (i38 != 0) {
                                iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i40 != 0) {
                                z12 = z11;
                            }
                            if (i42 != 0) {
                                i49 = IntCompanionObject.MAX_VALUE;
                            } else {
                                i49 = i11;
                            }
                            if (i45 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i47 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            if ((i14 & 262144) != 0) {
                                i44 &= -234881025;
                                zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            } else {
                                zTkvew4 = zTkvew3;
                            }
                            z13 = z12;
                            i50 = i49;
                            i51 = iEszJ2B0a;
                            j14 = jEszJ2B0a;
                            lx1jI3 = lx1jI2;
                            map2 = mapEmptyMap;
                            j15 = jOsx7Pl0E;
                            j16 = jEszJ2B0a2;
                            i52 = i44;
                            eY5bX2 = eY5bX3;
                            i53 = -1738717028;
                            vI3TfJlk3 = vI3TfJlk2;
                            zKBAd3 = zKBAd2;
                            jqavh5 = jqavh4;
                            j17 = jEszJ2B0a3;
                            jqavh6 = jqavh3;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                        }
                        Locale locale4 = Locale.ROOT;
                        lowerCase = str2.toLowerCase(locale4);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        i54 = 0;
                        if (StringsKt.isBlank(lowerCase)) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        String lowerCase5 = text.toLowerCase(locale4);
                        Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                        int iIndexOf$default4 = StringsKt.indexOf$default((CharSequence) lowerCase5, lowerCase, 0, false, 6, (Object) null);
                        int length4 = lowerCase.length() + iIndexOf$default4;
                        mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                        i55 = 0;
                        while (i54 < text.length()) {
                            cCharAt = text.charAt(i54);
                            int i616 = i55 + 1;
                            if (z14) {
                                mY3jR.zPJpxWz(String.valueOf(cCharAt));
                            } else {
                                mY3jR.zPJpxWz(String.valueOf(cCharAt));
                            }
                            i54++;
                            i55 = i616;
                        }
                        int i617 = i52 << 24;
                        int i618 = (i52 >> 6) & 8190;
                        int i619 = i52 >> 3;
                        sFMiYa2 = sFMiYaMK94T;
                        HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i617) | (i617 & 1879048192), i618 | (458752 & i619) | (3670016 & i619) | (i619 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        str3 = str2;
                        eY5bX4 = eY5bX2;
                        jqavh7 = jqavh6;
                        j18 = j15;
                        j19 = j14;
                        iMpOqqn3 = iMpOqqn2;
                        zKBAd4 = zKBAd3;
                        vI3TfJlk4 = vI3TfJlk3;
                        j20 = j16;
                        lx1jI4 = lx1jI3;
                        jqavh8 = jqavh5;
                        j21 = j17;
                        i56 = i51;
                        z15 = z13;
                        i57 = i50;
                        map3 = map2;
                        function3 = function2;
                        zTkvew5 = zTkvew4;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i12 & 1) != 0) {
                            if (i59 != 0) {
                                str2 = "";
                            }
                            if (i60 != 0) {
                                eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                            } else {
                                eY5bX3 = eY5bX2;
                            }
                            if (i61 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i19 != 0) {
                                jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                            } else {
                                jOsx7Pl0E = j10;
                            }
                            if (i21 != 0) {
                                jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            }
                            if (i23 != 0) {
                                iMpOqqn2 = null;
                            } else {
                                iMpOqqn2 = iMpOqqn;
                            }
                            if (i25 != 0) {
                                zKBAd2 = null;
                            }
                            if (i27 != 0) {
                                vI3TfJlk2 = null;
                            } else {
                                vI3TfJlk2 = vI3TfJlk;
                            }
                            if (i29 != 0) {
                                jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a2 = j12;
                            }
                            if (i31 != 0) {
                                lx1jI2 = null;
                            } else {
                                lx1jI2 = lx1jI;
                            }
                            if (i33 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i35 != 0) {
                                jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a3 = j13;
                            }
                            if (i38 != 0) {
                                iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i40 != 0) {
                                z12 = z11;
                            }
                            if (i42 != 0) {
                                i49 = IntCompanionObject.MAX_VALUE;
                            } else {
                                i49 = i11;
                            }
                            if (i45 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i47 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            if ((i14 & 262144) != 0) {
                                i44 &= -234881025;
                                zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            } else {
                                zTkvew4 = zTkvew3;
                            }
                            z13 = z12;
                            i50 = i49;
                            i51 = iEszJ2B0a;
                            j14 = jEszJ2B0a;
                            lx1jI3 = lx1jI2;
                            map2 = mapEmptyMap;
                            j15 = jOsx7Pl0E;
                            j16 = jEszJ2B0a2;
                            i52 = i44;
                            eY5bX2 = eY5bX3;
                            i53 = -1738717028;
                            vI3TfJlk3 = vI3TfJlk2;
                            zKBAd3 = zKBAd2;
                            jqavh5 = jqavh4;
                            j17 = jEszJ2B0a3;
                            jqavh6 = jqavh3;
                        } else {
                            if (i59 != 0) {
                                str2 = "";
                            }
                            if (i60 != 0) {
                                eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                            } else {
                                eY5bX3 = eY5bX2;
                            }
                            if (i61 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i19 != 0) {
                                jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                            } else {
                                jOsx7Pl0E = j10;
                            }
                            if (i21 != 0) {
                                jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            }
                            if (i23 != 0) {
                                iMpOqqn2 = null;
                            } else {
                                iMpOqqn2 = iMpOqqn;
                            }
                            if (i25 != 0) {
                                zKBAd2 = null;
                            }
                            if (i27 != 0) {
                                vI3TfJlk2 = null;
                            } else {
                                vI3TfJlk2 = vI3TfJlk;
                            }
                            if (i29 != 0) {
                                jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a2 = j12;
                            }
                            if (i31 != 0) {
                                lx1jI2 = null;
                            } else {
                                lx1jI2 = lx1jI;
                            }
                            if (i33 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i35 != 0) {
                                jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a3 = j13;
                            }
                            if (i38 != 0) {
                                iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i40 != 0) {
                                z12 = z11;
                            }
                            if (i42 != 0) {
                                i49 = IntCompanionObject.MAX_VALUE;
                            } else {
                                i49 = i11;
                            }
                            if (i45 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i47 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            if ((i14 & 262144) != 0) {
                                i44 &= -234881025;
                                zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            } else {
                                zTkvew4 = zTkvew3;
                            }
                            z13 = z12;
                            i50 = i49;
                            i51 = iEszJ2B0a;
                            j14 = jEszJ2B0a;
                            lx1jI3 = lx1jI2;
                            map2 = mapEmptyMap;
                            j15 = jOsx7Pl0E;
                            j16 = jEszJ2B0a2;
                            i52 = i44;
                            eY5bX2 = eY5bX3;
                            i53 = -1738717028;
                            vI3TfJlk3 = vI3TfJlk2;
                            zKBAd3 = zKBAd2;
                            jqavh5 = jqavh4;
                            j17 = jEszJ2B0a3;
                            jqavh6 = jqavh3;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                        }
                        Locale locale5 = Locale.ROOT;
                        lowerCase = str2.toLowerCase(locale5);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        i54 = 0;
                        if (StringsKt.isBlank(lowerCase)) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        String lowerCase6 = text.toLowerCase(locale5);
                        Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
                        int iIndexOf$default5 = StringsKt.indexOf$default((CharSequence) lowerCase6, lowerCase, 0, false, 6, (Object) null);
                        int length5 = lowerCase.length() + iIndexOf$default5;
                        mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                        i55 = 0;
                        while (i54 < text.length()) {
                            cCharAt = text.charAt(i54);
                            int i6110 = i55 + 1;
                            if (z14) {
                                mY3jR.zPJpxWz(String.valueOf(cCharAt));
                            } else {
                                mY3jR.zPJpxWz(String.valueOf(cCharAt));
                            }
                            i54++;
                            i55 = i6110;
                        }
                        int i6111 = i52 << 24;
                        int i6112 = (i52 >> 6) & 8190;
                        int i6113 = i52 >> 3;
                        sFMiYa2 = sFMiYaMK94T;
                        HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i6111) | (i6111 & 1879048192), i6112 | (458752 & i6113) | (3670016 & i6113) | (i6113 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        str3 = str2;
                        eY5bX4 = eY5bX2;
                        jqavh7 = jqavh6;
                        j18 = j15;
                        j19 = j14;
                        iMpOqqn3 = iMpOqqn2;
                        zKBAd4 = zKBAd3;
                        vI3TfJlk4 = vI3TfJlk3;
                        j20 = j16;
                        lx1jI4 = lx1jI3;
                        jqavh8 = jqavh5;
                        j21 = j17;
                        i56 = i51;
                        z15 = z13;
                        i57 = i50;
                        map3 = map2;
                        function3 = function2;
                        zTkvew5 = zTkvew4;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.VVpVRy
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SFMiYa.ivfTYNl(text, str3, eY5bX4, jqavh7, j18, j19, iMpOqqn3, zKBAd4, vI3TfJlk4, j20, lx1jI4, jqavh8, j21, i56, z15, i57, map3, function3, zTkvew5, i12, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i36 |= 196608;
                i44 = i36;
                i45 = i14 & 65536;
                if (i45 != 0) {
                    i44 |= 1572864;
                } else if ((i13 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(map)) {
                        i46 = 1048576;
                    } else {
                        i46 = 524288;
                    }
                    i44 |= i46;
                }
                i47 = i14 & 131072;
                if (i47 != 0) {
                    i44 |= 12582912;
                } else if ((i13 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i48 = 8388608;
                    } else {
                        i48 = 4194304;
                    }
                    i44 |= i48;
                }
                if ((i13 & i18) != 0) {
                    if ((i14 & 262144) == 0) {
                        i58 = 33554432;
                    } else {
                        i58 = 33554432;
                    }
                    i44 |= i58;
                }
                if ((i17 & 306783379) != 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    } else {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                    }
                    Locale locale6 = Locale.ROOT;
                    lowerCase = str2.toLowerCase(locale6);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    i54 = 0;
                    if (StringsKt.isBlank(lowerCase)) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    String lowerCase7 = text.toLowerCase(locale6);
                    Intrinsics.checkNotNullExpressionValue(lowerCase7, "toLowerCase(...)");
                    int iIndexOf$default6 = StringsKt.indexOf$default((CharSequence) lowerCase7, lowerCase, 0, false, 6, (Object) null);
                    int length6 = lowerCase.length() + iIndexOf$default6;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    i55 = 0;
                    while (i54 < text.length()) {
                        cCharAt = text.charAt(i54);
                        int i6114 = i55 + 1;
                        if (z14) {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        } else {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        }
                        i54++;
                        i55 = i6114;
                    }
                    int i6115 = i52 << 24;
                    int i6116 = (i52 >> 6) & 8190;
                    int i6117 = i52 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i6115) | (i6115 & 1879048192), i6116 | (458752 & i6117) | (3670016 & i6117) | (i6117 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str3 = str2;
                    eY5bX4 = eY5bX2;
                    jqavh7 = jqavh6;
                    j18 = j15;
                    j19 = j14;
                    iMpOqqn3 = iMpOqqn2;
                    zKBAd4 = zKBAd3;
                    vI3TfJlk4 = vI3TfJlk3;
                    j20 = j16;
                    lx1jI4 = lx1jI3;
                    jqavh8 = jqavh5;
                    j21 = j17;
                    i56 = i51;
                    z15 = z13;
                    i57 = i50;
                    map3 = map2;
                    function3 = function2;
                    zTkvew5 = zTkvew4;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    } else {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                    }
                    Locale locale7 = Locale.ROOT;
                    lowerCase = str2.toLowerCase(locale7);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    i54 = 0;
                    if (StringsKt.isBlank(lowerCase)) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    String lowerCase8 = text.toLowerCase(locale7);
                    Intrinsics.checkNotNullExpressionValue(lowerCase8, "toLowerCase(...)");
                    int iIndexOf$default7 = StringsKt.indexOf$default((CharSequence) lowerCase8, lowerCase, 0, false, 6, (Object) null);
                    int length7 = lowerCase.length() + iIndexOf$default7;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    i55 = 0;
                    while (i54 < text.length()) {
                        cCharAt = text.charAt(i54);
                        int i6118 = i55 + 1;
                        if (z14) {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        } else {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        }
                        i54++;
                        i55 = i6118;
                    }
                    int i6119 = i52 << 24;
                    int i61110 = (i52 >> 6) & 8190;
                    int i61111 = i52 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i6119) | (i6119 & 1879048192), i61110 | (458752 & i61111) | (3670016 & i61111) | (i61111 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str3 = str2;
                    eY5bX4 = eY5bX2;
                    jqavh7 = jqavh6;
                    j18 = j15;
                    j19 = j14;
                    iMpOqqn3 = iMpOqqn2;
                    zKBAd4 = zKBAd3;
                    vI3TfJlk4 = vI3TfJlk3;
                    j20 = j16;
                    lx1jI4 = lx1jI3;
                    jqavh8 = jqavh5;
                    j21 = j17;
                    i56 = i51;
                    z15 = z13;
                    i57 = i50;
                    map3 = map2;
                    function3 = function2;
                    zTkvew5 = zTkvew4;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.VVpVRy
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SFMiYa.ivfTYNl(text, str3, eY5bX4, jqavh7, j18, j19, iMpOqqn3, zKBAd4, vI3TfJlk4, j20, lx1jI4, jqavh8, j21, i56, z15, i57, map3, function3, zTkvew5, i12, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i36 |= 3072;
            iEszJ2B0a = i10;
            i40 = i14 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            if (i40 != 0) {
                if ((i13 & 24576) == 0) {
                    z12 = z10;
                    if (sFMiYaMK94T.rtsRj(z12)) {
                        i41 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i41 = 8192;
                    }
                    i36 |= i41;
                }
                i42 = i14 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
                if (i42 != 0) {
                    if ((i13 & 196608) == 0) {
                        int i6120 = i36;
                        if (sFMiYaMK94T.n84TFkA9(i11)) {
                            i43 = 131072;
                        } else {
                            i43 = 65536;
                        }
                        i44 = i6120 | i43;
                    }
                    i45 = i14 & 65536;
                    if (i45 != 0) {
                        i44 |= 1572864;
                    } else if ((i13 & 1572864) == 0) {
                        if (sFMiYaMK94T.aNB31q(map)) {
                            i46 = 1048576;
                        } else {
                            i46 = 524288;
                        }
                        i44 |= i46;
                    }
                    i47 = i14 & 131072;
                    if (i47 != 0) {
                        i44 |= 12582912;
                    } else if ((i13 & 12582912) == 0) {
                        if (sFMiYaMK94T.aNB31q(function1)) {
                            i48 = 8388608;
                        } else {
                            i48 = 4194304;
                        }
                        i44 |= i48;
                    }
                    if ((i13 & i18) != 0) {
                        if ((i14 & 262144) == 0) {
                            i58 = 33554432;
                        } else {
                            i58 = 33554432;
                        }
                        i44 |= i58;
                    }
                    if ((i17 & 306783379) != 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i12 & 1) != 0) {
                            if (i59 != 0) {
                                str2 = "";
                            }
                            if (i60 != 0) {
                                eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                            } else {
                                eY5bX3 = eY5bX2;
                            }
                            if (i61 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i19 != 0) {
                                jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                            } else {
                                jOsx7Pl0E = j10;
                            }
                            if (i21 != 0) {
                                jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            }
                            if (i23 != 0) {
                                iMpOqqn2 = null;
                            } else {
                                iMpOqqn2 = iMpOqqn;
                            }
                            if (i25 != 0) {
                                zKBAd2 = null;
                            }
                            if (i27 != 0) {
                                vI3TfJlk2 = null;
                            } else {
                                vI3TfJlk2 = vI3TfJlk;
                            }
                            if (i29 != 0) {
                                jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a2 = j12;
                            }
                            if (i31 != 0) {
                                lx1jI2 = null;
                            } else {
                                lx1jI2 = lx1jI;
                            }
                            if (i33 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i35 != 0) {
                                jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a3 = j13;
                            }
                            if (i38 != 0) {
                                iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i40 != 0) {
                                z12 = z11;
                            }
                            if (i42 != 0) {
                                i49 = IntCompanionObject.MAX_VALUE;
                            } else {
                                i49 = i11;
                            }
                            if (i45 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i47 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            if ((i14 & 262144) != 0) {
                                i44 &= -234881025;
                                zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            } else {
                                zTkvew4 = zTkvew3;
                            }
                            z13 = z12;
                            i50 = i49;
                            i51 = iEszJ2B0a;
                            j14 = jEszJ2B0a;
                            lx1jI3 = lx1jI2;
                            map2 = mapEmptyMap;
                            j15 = jOsx7Pl0E;
                            j16 = jEszJ2B0a2;
                            i52 = i44;
                            eY5bX2 = eY5bX3;
                            i53 = -1738717028;
                            vI3TfJlk3 = vI3TfJlk2;
                            zKBAd3 = zKBAd2;
                            jqavh5 = jqavh4;
                            j17 = jEszJ2B0a3;
                            jqavh6 = jqavh3;
                        } else {
                            if (i59 != 0) {
                                str2 = "";
                            }
                            if (i60 != 0) {
                                eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                            } else {
                                eY5bX3 = eY5bX2;
                            }
                            if (i61 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i19 != 0) {
                                jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                            } else {
                                jOsx7Pl0E = j10;
                            }
                            if (i21 != 0) {
                                jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            }
                            if (i23 != 0) {
                                iMpOqqn2 = null;
                            } else {
                                iMpOqqn2 = iMpOqqn;
                            }
                            if (i25 != 0) {
                                zKBAd2 = null;
                            }
                            if (i27 != 0) {
                                vI3TfJlk2 = null;
                            } else {
                                vI3TfJlk2 = vI3TfJlk;
                            }
                            if (i29 != 0) {
                                jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a2 = j12;
                            }
                            if (i31 != 0) {
                                lx1jI2 = null;
                            } else {
                                lx1jI2 = lx1jI;
                            }
                            if (i33 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i35 != 0) {
                                jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a3 = j13;
                            }
                            if (i38 != 0) {
                                iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i40 != 0) {
                                z12 = z11;
                            }
                            if (i42 != 0) {
                                i49 = IntCompanionObject.MAX_VALUE;
                            } else {
                                i49 = i11;
                            }
                            if (i45 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i47 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            if ((i14 & 262144) != 0) {
                                i44 &= -234881025;
                                zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            } else {
                                zTkvew4 = zTkvew3;
                            }
                            z13 = z12;
                            i50 = i49;
                            i51 = iEszJ2B0a;
                            j14 = jEszJ2B0a;
                            lx1jI3 = lx1jI2;
                            map2 = mapEmptyMap;
                            j15 = jOsx7Pl0E;
                            j16 = jEszJ2B0a2;
                            i52 = i44;
                            eY5bX2 = eY5bX3;
                            i53 = -1738717028;
                            vI3TfJlk3 = vI3TfJlk2;
                            zKBAd3 = zKBAd2;
                            jqavh5 = jqavh4;
                            j17 = jEszJ2B0a3;
                            jqavh6 = jqavh3;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                        }
                        Locale locale8 = Locale.ROOT;
                        lowerCase = str2.toLowerCase(locale8);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        i54 = 0;
                        if (StringsKt.isBlank(lowerCase)) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        String lowerCase9 = text.toLowerCase(locale8);
                        Intrinsics.checkNotNullExpressionValue(lowerCase9, "toLowerCase(...)");
                        int iIndexOf$default8 = StringsKt.indexOf$default((CharSequence) lowerCase9, lowerCase, 0, false, 6, (Object) null);
                        int length8 = lowerCase.length() + iIndexOf$default8;
                        mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                        i55 = 0;
                        while (i54 < text.length()) {
                            cCharAt = text.charAt(i54);
                            int i61112 = i55 + 1;
                            if (z14) {
                                mY3jR.zPJpxWz(String.valueOf(cCharAt));
                            } else {
                                mY3jR.zPJpxWz(String.valueOf(cCharAt));
                            }
                            i54++;
                            i55 = i61112;
                        }
                        int i61113 = i52 << 24;
                        int i61114 = (i52 >> 6) & 8190;
                        int i61115 = i52 >> 3;
                        sFMiYa2 = sFMiYaMK94T;
                        HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i61113) | (i61113 & 1879048192), i61114 | (458752 & i61115) | (3670016 & i61115) | (i61115 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        str3 = str2;
                        eY5bX4 = eY5bX2;
                        jqavh7 = jqavh6;
                        j18 = j15;
                        j19 = j14;
                        iMpOqqn3 = iMpOqqn2;
                        zKBAd4 = zKBAd3;
                        vI3TfJlk4 = vI3TfJlk3;
                        j20 = j16;
                        lx1jI4 = lx1jI3;
                        jqavh8 = jqavh5;
                        j21 = j17;
                        i56 = i51;
                        z15 = z13;
                        i57 = i50;
                        map3 = map2;
                        function3 = function2;
                        zTkvew5 = zTkvew4;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i12 & 1) != 0) {
                            if (i59 != 0) {
                                str2 = "";
                            }
                            if (i60 != 0) {
                                eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                            } else {
                                eY5bX3 = eY5bX2;
                            }
                            if (i61 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i19 != 0) {
                                jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                            } else {
                                jOsx7Pl0E = j10;
                            }
                            if (i21 != 0) {
                                jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            }
                            if (i23 != 0) {
                                iMpOqqn2 = null;
                            } else {
                                iMpOqqn2 = iMpOqqn;
                            }
                            if (i25 != 0) {
                                zKBAd2 = null;
                            }
                            if (i27 != 0) {
                                vI3TfJlk2 = null;
                            } else {
                                vI3TfJlk2 = vI3TfJlk;
                            }
                            if (i29 != 0) {
                                jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a2 = j12;
                            }
                            if (i31 != 0) {
                                lx1jI2 = null;
                            } else {
                                lx1jI2 = lx1jI;
                            }
                            if (i33 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i35 != 0) {
                                jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a3 = j13;
                            }
                            if (i38 != 0) {
                                iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i40 != 0) {
                                z12 = z11;
                            }
                            if (i42 != 0) {
                                i49 = IntCompanionObject.MAX_VALUE;
                            } else {
                                i49 = i11;
                            }
                            if (i45 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i47 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            if ((i14 & 262144) != 0) {
                                i44 &= -234881025;
                                zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            } else {
                                zTkvew4 = zTkvew3;
                            }
                            z13 = z12;
                            i50 = i49;
                            i51 = iEszJ2B0a;
                            j14 = jEszJ2B0a;
                            lx1jI3 = lx1jI2;
                            map2 = mapEmptyMap;
                            j15 = jOsx7Pl0E;
                            j16 = jEszJ2B0a2;
                            i52 = i44;
                            eY5bX2 = eY5bX3;
                            i53 = -1738717028;
                            vI3TfJlk3 = vI3TfJlk2;
                            zKBAd3 = zKBAd2;
                            jqavh5 = jqavh4;
                            j17 = jEszJ2B0a3;
                            jqavh6 = jqavh3;
                        } else {
                            if (i59 != 0) {
                                str2 = "";
                            }
                            if (i60 != 0) {
                                eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                            } else {
                                eY5bX3 = eY5bX2;
                            }
                            if (i61 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i19 != 0) {
                                jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                            } else {
                                jOsx7Pl0E = j10;
                            }
                            if (i21 != 0) {
                                jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            }
                            if (i23 != 0) {
                                iMpOqqn2 = null;
                            } else {
                                iMpOqqn2 = iMpOqqn;
                            }
                            if (i25 != 0) {
                                zKBAd2 = null;
                            }
                            if (i27 != 0) {
                                vI3TfJlk2 = null;
                            } else {
                                vI3TfJlk2 = vI3TfJlk;
                            }
                            if (i29 != 0) {
                                jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a2 = j12;
                            }
                            if (i31 != 0) {
                                lx1jI2 = null;
                            } else {
                                lx1jI2 = lx1jI;
                            }
                            if (i33 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i35 != 0) {
                                jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a3 = j13;
                            }
                            if (i38 != 0) {
                                iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i40 != 0) {
                                z12 = z11;
                            }
                            if (i42 != 0) {
                                i49 = IntCompanionObject.MAX_VALUE;
                            } else {
                                i49 = i11;
                            }
                            if (i45 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i47 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            if ((i14 & 262144) != 0) {
                                i44 &= -234881025;
                                zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            } else {
                                zTkvew4 = zTkvew3;
                            }
                            z13 = z12;
                            i50 = i49;
                            i51 = iEszJ2B0a;
                            j14 = jEszJ2B0a;
                            lx1jI3 = lx1jI2;
                            map2 = mapEmptyMap;
                            j15 = jOsx7Pl0E;
                            j16 = jEszJ2B0a2;
                            i52 = i44;
                            eY5bX2 = eY5bX3;
                            i53 = -1738717028;
                            vI3TfJlk3 = vI3TfJlk2;
                            zKBAd3 = zKBAd2;
                            jqavh5 = jqavh4;
                            j17 = jEszJ2B0a3;
                            jqavh6 = jqavh3;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                        }
                        Locale locale9 = Locale.ROOT;
                        lowerCase = str2.toLowerCase(locale9);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        i54 = 0;
                        if (StringsKt.isBlank(lowerCase)) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        String lowerCase10 = text.toLowerCase(locale9);
                        Intrinsics.checkNotNullExpressionValue(lowerCase10, "toLowerCase(...)");
                        int iIndexOf$default9 = StringsKt.indexOf$default((CharSequence) lowerCase10, lowerCase, 0, false, 6, (Object) null);
                        int length9 = lowerCase.length() + iIndexOf$default9;
                        mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                        i55 = 0;
                        while (i54 < text.length()) {
                            cCharAt = text.charAt(i54);
                            int i61116 = i55 + 1;
                            if (z14) {
                                mY3jR.zPJpxWz(String.valueOf(cCharAt));
                            } else {
                                mY3jR.zPJpxWz(String.valueOf(cCharAt));
                            }
                            i54++;
                            i55 = i61116;
                        }
                        int i61117 = i52 << 24;
                        int i61118 = (i52 >> 6) & 8190;
                        int i61119 = i52 >> 3;
                        sFMiYa2 = sFMiYaMK94T;
                        HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i61117) | (i61117 & 1879048192), i61118 | (458752 & i61119) | (3670016 & i61119) | (i61119 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        str3 = str2;
                        eY5bX4 = eY5bX2;
                        jqavh7 = jqavh6;
                        j18 = j15;
                        j19 = j14;
                        iMpOqqn3 = iMpOqqn2;
                        zKBAd4 = zKBAd3;
                        vI3TfJlk4 = vI3TfJlk3;
                        j20 = j16;
                        lx1jI4 = lx1jI3;
                        jqavh8 = jqavh5;
                        j21 = j17;
                        i56 = i51;
                        z15 = z13;
                        i57 = i50;
                        map3 = map2;
                        function3 = function2;
                        zTkvew5 = zTkvew4;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.VVpVRy
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SFMiYa.ivfTYNl(text, str3, eY5bX4, jqavh7, j18, j19, iMpOqqn3, zKBAd4, vI3TfJlk4, j20, lx1jI4, jqavh8, j21, i56, z15, i57, map3, function3, zTkvew5, i12, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i36 |= 196608;
                i44 = i36;
                i45 = i14 & 65536;
                if (i45 != 0) {
                    i44 |= 1572864;
                } else if ((i13 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(map)) {
                        i46 = 1048576;
                    } else {
                        i46 = 524288;
                    }
                    i44 |= i46;
                }
                i47 = i14 & 131072;
                if (i47 != 0) {
                    i44 |= 12582912;
                } else if ((i13 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i48 = 8388608;
                    } else {
                        i48 = 4194304;
                    }
                    i44 |= i48;
                }
                if ((i13 & i18) != 0) {
                    if ((i14 & 262144) == 0) {
                        i58 = 33554432;
                    } else {
                        i58 = 33554432;
                    }
                    i44 |= i58;
                }
                if ((i17 & 306783379) != 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    } else {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                    }
                    Locale locale10 = Locale.ROOT;
                    lowerCase = str2.toLowerCase(locale10);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    i54 = 0;
                    if (StringsKt.isBlank(lowerCase)) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    String lowerCase11 = text.toLowerCase(locale10);
                    Intrinsics.checkNotNullExpressionValue(lowerCase11, "toLowerCase(...)");
                    int iIndexOf$default10 = StringsKt.indexOf$default((CharSequence) lowerCase11, lowerCase, 0, false, 6, (Object) null);
                    int length10 = lowerCase.length() + iIndexOf$default10;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    i55 = 0;
                    while (i54 < text.length()) {
                        cCharAt = text.charAt(i54);
                        int i611110 = i55 + 1;
                        if (z14) {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        } else {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        }
                        i54++;
                        i55 = i611110;
                    }
                    int i611111 = i52 << 24;
                    int i611112 = (i52 >> 6) & 8190;
                    int i611113 = i52 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i611111) | (i611111 & 1879048192), i611112 | (458752 & i611113) | (3670016 & i611113) | (i611113 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str3 = str2;
                    eY5bX4 = eY5bX2;
                    jqavh7 = jqavh6;
                    j18 = j15;
                    j19 = j14;
                    iMpOqqn3 = iMpOqqn2;
                    zKBAd4 = zKBAd3;
                    vI3TfJlk4 = vI3TfJlk3;
                    j20 = j16;
                    lx1jI4 = lx1jI3;
                    jqavh8 = jqavh5;
                    j21 = j17;
                    i56 = i51;
                    z15 = z13;
                    i57 = i50;
                    map3 = map2;
                    function3 = function2;
                    zTkvew5 = zTkvew4;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    } else {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                    }
                    Locale locale11 = Locale.ROOT;
                    lowerCase = str2.toLowerCase(locale11);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    i54 = 0;
                    if (StringsKt.isBlank(lowerCase)) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    String lowerCase12 = text.toLowerCase(locale11);
                    Intrinsics.checkNotNullExpressionValue(lowerCase12, "toLowerCase(...)");
                    int iIndexOf$default11 = StringsKt.indexOf$default((CharSequence) lowerCase12, lowerCase, 0, false, 6, (Object) null);
                    int length11 = lowerCase.length() + iIndexOf$default11;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    i55 = 0;
                    while (i54 < text.length()) {
                        cCharAt = text.charAt(i54);
                        int i611114 = i55 + 1;
                        if (z14) {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        } else {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        }
                        i54++;
                        i55 = i611114;
                    }
                    int i611115 = i52 << 24;
                    int i611116 = (i52 >> 6) & 8190;
                    int i611117 = i52 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i611115) | (i611115 & 1879048192), i611116 | (458752 & i611117) | (3670016 & i611117) | (i611117 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str3 = str2;
                    eY5bX4 = eY5bX2;
                    jqavh7 = jqavh6;
                    j18 = j15;
                    j19 = j14;
                    iMpOqqn3 = iMpOqqn2;
                    zKBAd4 = zKBAd3;
                    vI3TfJlk4 = vI3TfJlk3;
                    j20 = j16;
                    lx1jI4 = lx1jI3;
                    jqavh8 = jqavh5;
                    j21 = j17;
                    i56 = i51;
                    z15 = z13;
                    i57 = i50;
                    map3 = map2;
                    function3 = function2;
                    zTkvew5 = zTkvew4;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.VVpVRy
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SFMiYa.ivfTYNl(text, str3, eY5bX4, jqavh7, j18, j19, iMpOqqn3, zKBAd4, vI3TfJlk4, j20, lx1jI4, jqavh8, j21, i56, z15, i57, map3, function3, zTkvew5, i12, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i36 |= 24576;
            z12 = z10;
            i42 = i14 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
            if (i42 != 0) {
                if ((i13 & 196608) == 0) {
                    int i6121 = i36;
                    if (sFMiYaMK94T.n84TFkA9(i11)) {
                        i43 = 131072;
                    } else {
                        i43 = 65536;
                    }
                    i44 = i6121 | i43;
                }
                i45 = i14 & 65536;
                if (i45 != 0) {
                    i44 |= 1572864;
                } else if ((i13 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(map)) {
                        i46 = 1048576;
                    } else {
                        i46 = 524288;
                    }
                    i44 |= i46;
                }
                i47 = i14 & 131072;
                if (i47 != 0) {
                    i44 |= 12582912;
                } else if ((i13 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i48 = 8388608;
                    } else {
                        i48 = 4194304;
                    }
                    i44 |= i48;
                }
                if ((i13 & i18) != 0) {
                    if ((i14 & 262144) == 0) {
                        i58 = 33554432;
                    } else {
                        i58 = 33554432;
                    }
                    i44 |= i58;
                }
                if ((i17 & 306783379) != 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    } else {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                    }
                    Locale locale12 = Locale.ROOT;
                    lowerCase = str2.toLowerCase(locale12);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    i54 = 0;
                    if (StringsKt.isBlank(lowerCase)) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    String lowerCase13 = text.toLowerCase(locale12);
                    Intrinsics.checkNotNullExpressionValue(lowerCase13, "toLowerCase(...)");
                    int iIndexOf$default12 = StringsKt.indexOf$default((CharSequence) lowerCase13, lowerCase, 0, false, 6, (Object) null);
                    int length12 = lowerCase.length() + iIndexOf$default12;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    i55 = 0;
                    while (i54 < text.length()) {
                        cCharAt = text.charAt(i54);
                        int i611118 = i55 + 1;
                        if (z14) {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        } else {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        }
                        i54++;
                        i55 = i611118;
                    }
                    int i611119 = i52 << 24;
                    int i6111110 = (i52 >> 6) & 8190;
                    int i6111111 = i52 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i611119) | (i611119 & 1879048192), i6111110 | (458752 & i6111111) | (3670016 & i6111111) | (i6111111 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str3 = str2;
                    eY5bX4 = eY5bX2;
                    jqavh7 = jqavh6;
                    j18 = j15;
                    j19 = j14;
                    iMpOqqn3 = iMpOqqn2;
                    zKBAd4 = zKBAd3;
                    vI3TfJlk4 = vI3TfJlk3;
                    j20 = j16;
                    lx1jI4 = lx1jI3;
                    jqavh8 = jqavh5;
                    j21 = j17;
                    i56 = i51;
                    z15 = z13;
                    i57 = i50;
                    map3 = map2;
                    function3 = function2;
                    zTkvew5 = zTkvew4;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    } else {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                    }
                    Locale locale13 = Locale.ROOT;
                    lowerCase = str2.toLowerCase(locale13);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    i54 = 0;
                    if (StringsKt.isBlank(lowerCase)) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    String lowerCase14 = text.toLowerCase(locale13);
                    Intrinsics.checkNotNullExpressionValue(lowerCase14, "toLowerCase(...)");
                    int iIndexOf$default13 = StringsKt.indexOf$default((CharSequence) lowerCase14, lowerCase, 0, false, 6, (Object) null);
                    int length13 = lowerCase.length() + iIndexOf$default13;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    i55 = 0;
                    while (i54 < text.length()) {
                        cCharAt = text.charAt(i54);
                        int i6111112 = i55 + 1;
                        if (z14) {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        } else {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        }
                        i54++;
                        i55 = i6111112;
                    }
                    int i6111113 = i52 << 24;
                    int i6111114 = (i52 >> 6) & 8190;
                    int i6111115 = i52 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i6111113) | (i6111113 & 1879048192), i6111114 | (458752 & i6111115) | (3670016 & i6111115) | (i6111115 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str3 = str2;
                    eY5bX4 = eY5bX2;
                    jqavh7 = jqavh6;
                    j18 = j15;
                    j19 = j14;
                    iMpOqqn3 = iMpOqqn2;
                    zKBAd4 = zKBAd3;
                    vI3TfJlk4 = vI3TfJlk3;
                    j20 = j16;
                    lx1jI4 = lx1jI3;
                    jqavh8 = jqavh5;
                    j21 = j17;
                    i56 = i51;
                    z15 = z13;
                    i57 = i50;
                    map3 = map2;
                    function3 = function2;
                    zTkvew5 = zTkvew4;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.VVpVRy
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SFMiYa.ivfTYNl(text, str3, eY5bX4, jqavh7, j18, j19, iMpOqqn3, zKBAd4, vI3TfJlk4, j20, lx1jI4, jqavh8, j21, i56, z15, i57, map3, function3, zTkvew5, i12, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i36 |= 196608;
            i44 = i36;
            i45 = i14 & 65536;
            if (i45 != 0) {
                i44 |= 1572864;
            } else if ((i13 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(map)) {
                    i46 = 1048576;
                } else {
                    i46 = 524288;
                }
                i44 |= i46;
            }
            i47 = i14 & 131072;
            if (i47 != 0) {
                i44 |= 12582912;
            } else if ((i13 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i48 = 8388608;
                } else {
                    i48 = 4194304;
                }
                i44 |= i48;
            }
            if ((i13 & i18) != 0) {
                if ((i14 & 262144) == 0) {
                    i58 = 33554432;
                } else {
                    i58 = 33554432;
                }
                i44 |= i58;
            }
            if ((i17 & 306783379) != 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i12 & 1) != 0) {
                    if (i59 != 0) {
                        str2 = "";
                    }
                    if (i60 != 0) {
                        eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                    } else {
                        eY5bX3 = eY5bX2;
                    }
                    if (i61 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i19 != 0) {
                        jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                    } else {
                        jOsx7Pl0E = j10;
                    }
                    if (i21 != 0) {
                        jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    }
                    if (i23 != 0) {
                        iMpOqqn2 = null;
                    } else {
                        iMpOqqn2 = iMpOqqn;
                    }
                    if (i25 != 0) {
                        zKBAd2 = null;
                    }
                    if (i27 != 0) {
                        vI3TfJlk2 = null;
                    } else {
                        vI3TfJlk2 = vI3TfJlk;
                    }
                    if (i29 != 0) {
                        jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a2 = j12;
                    }
                    if (i31 != 0) {
                        lx1jI2 = null;
                    } else {
                        lx1jI2 = lx1jI;
                    }
                    if (i33 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i35 != 0) {
                        jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a3 = j13;
                    }
                    if (i38 != 0) {
                        iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i40 != 0) {
                        z12 = z11;
                    }
                    if (i42 != 0) {
                        i49 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i49 = i11;
                    }
                    if (i45 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i47 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    if ((i14 & 262144) != 0) {
                        i44 &= -234881025;
                        zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    z13 = z12;
                    i50 = i49;
                    i51 = iEszJ2B0a;
                    j14 = jEszJ2B0a;
                    lx1jI3 = lx1jI2;
                    map2 = mapEmptyMap;
                    j15 = jOsx7Pl0E;
                    j16 = jEszJ2B0a2;
                    i52 = i44;
                    eY5bX2 = eY5bX3;
                    i53 = -1738717028;
                    vI3TfJlk3 = vI3TfJlk2;
                    zKBAd3 = zKBAd2;
                    jqavh5 = jqavh4;
                    j17 = jEszJ2B0a3;
                    jqavh6 = jqavh3;
                } else {
                    if (i59 != 0) {
                        str2 = "";
                    }
                    if (i60 != 0) {
                        eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                    } else {
                        eY5bX3 = eY5bX2;
                    }
                    if (i61 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i19 != 0) {
                        jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                    } else {
                        jOsx7Pl0E = j10;
                    }
                    if (i21 != 0) {
                        jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    }
                    if (i23 != 0) {
                        iMpOqqn2 = null;
                    } else {
                        iMpOqqn2 = iMpOqqn;
                    }
                    if (i25 != 0) {
                        zKBAd2 = null;
                    }
                    if (i27 != 0) {
                        vI3TfJlk2 = null;
                    } else {
                        vI3TfJlk2 = vI3TfJlk;
                    }
                    if (i29 != 0) {
                        jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a2 = j12;
                    }
                    if (i31 != 0) {
                        lx1jI2 = null;
                    } else {
                        lx1jI2 = lx1jI;
                    }
                    if (i33 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i35 != 0) {
                        jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a3 = j13;
                    }
                    if (i38 != 0) {
                        iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i40 != 0) {
                        z12 = z11;
                    }
                    if (i42 != 0) {
                        i49 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i49 = i11;
                    }
                    if (i45 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i47 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    if ((i14 & 262144) != 0) {
                        i44 &= -234881025;
                        zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    z13 = z12;
                    i50 = i49;
                    i51 = iEszJ2B0a;
                    j14 = jEszJ2B0a;
                    lx1jI3 = lx1jI2;
                    map2 = mapEmptyMap;
                    j15 = jOsx7Pl0E;
                    j16 = jEszJ2B0a2;
                    i52 = i44;
                    eY5bX2 = eY5bX3;
                    i53 = -1738717028;
                    vI3TfJlk3 = vI3TfJlk2;
                    zKBAd3 = zKBAd2;
                    jqavh5 = jqavh4;
                    j17 = jEszJ2B0a3;
                    jqavh6 = jqavh3;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                }
                Locale locale14 = Locale.ROOT;
                lowerCase = str2.toLowerCase(locale14);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                i54 = 0;
                if (StringsKt.isBlank(lowerCase)) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                String lowerCase15 = text.toLowerCase(locale14);
                Intrinsics.checkNotNullExpressionValue(lowerCase15, "toLowerCase(...)");
                int iIndexOf$default14 = StringsKt.indexOf$default((CharSequence) lowerCase15, lowerCase, 0, false, 6, (Object) null);
                int length14 = lowerCase.length() + iIndexOf$default14;
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                i55 = 0;
                while (i54 < text.length()) {
                    cCharAt = text.charAt(i54);
                    int i6111116 = i55 + 1;
                    if (z14) {
                        mY3jR.zPJpxWz(String.valueOf(cCharAt));
                    } else {
                        mY3jR.zPJpxWz(String.valueOf(cCharAt));
                    }
                    i54++;
                    i55 = i6111116;
                }
                int i6111117 = i52 << 24;
                int i6111118 = (i52 >> 6) & 8190;
                int i6111119 = i52 >> 3;
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i6111117) | (i6111117 & 1879048192), i6111118 | (458752 & i6111119) | (3670016 & i6111119) | (i6111119 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str3 = str2;
                eY5bX4 = eY5bX2;
                jqavh7 = jqavh6;
                j18 = j15;
                j19 = j14;
                iMpOqqn3 = iMpOqqn2;
                zKBAd4 = zKBAd3;
                vI3TfJlk4 = vI3TfJlk3;
                j20 = j16;
                lx1jI4 = lx1jI3;
                jqavh8 = jqavh5;
                j21 = j17;
                i56 = i51;
                z15 = z13;
                i57 = i50;
                map3 = map2;
                function3 = function2;
                zTkvew5 = zTkvew4;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i12 & 1) != 0) {
                    if (i59 != 0) {
                        str2 = "";
                    }
                    if (i60 != 0) {
                        eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                    } else {
                        eY5bX3 = eY5bX2;
                    }
                    if (i61 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i19 != 0) {
                        jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                    } else {
                        jOsx7Pl0E = j10;
                    }
                    if (i21 != 0) {
                        jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    }
                    if (i23 != 0) {
                        iMpOqqn2 = null;
                    } else {
                        iMpOqqn2 = iMpOqqn;
                    }
                    if (i25 != 0) {
                        zKBAd2 = null;
                    }
                    if (i27 != 0) {
                        vI3TfJlk2 = null;
                    } else {
                        vI3TfJlk2 = vI3TfJlk;
                    }
                    if (i29 != 0) {
                        jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a2 = j12;
                    }
                    if (i31 != 0) {
                        lx1jI2 = null;
                    } else {
                        lx1jI2 = lx1jI;
                    }
                    if (i33 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i35 != 0) {
                        jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a3 = j13;
                    }
                    if (i38 != 0) {
                        iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i40 != 0) {
                        z12 = z11;
                    }
                    if (i42 != 0) {
                        i49 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i49 = i11;
                    }
                    if (i45 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i47 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    if ((i14 & 262144) != 0) {
                        i44 &= -234881025;
                        zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    z13 = z12;
                    i50 = i49;
                    i51 = iEszJ2B0a;
                    j14 = jEszJ2B0a;
                    lx1jI3 = lx1jI2;
                    map2 = mapEmptyMap;
                    j15 = jOsx7Pl0E;
                    j16 = jEszJ2B0a2;
                    i52 = i44;
                    eY5bX2 = eY5bX3;
                    i53 = -1738717028;
                    vI3TfJlk3 = vI3TfJlk2;
                    zKBAd3 = zKBAd2;
                    jqavh5 = jqavh4;
                    j17 = jEszJ2B0a3;
                    jqavh6 = jqavh3;
                } else {
                    if (i59 != 0) {
                        str2 = "";
                    }
                    if (i60 != 0) {
                        eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                    } else {
                        eY5bX3 = eY5bX2;
                    }
                    if (i61 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i19 != 0) {
                        jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                    } else {
                        jOsx7Pl0E = j10;
                    }
                    if (i21 != 0) {
                        jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    }
                    if (i23 != 0) {
                        iMpOqqn2 = null;
                    } else {
                        iMpOqqn2 = iMpOqqn;
                    }
                    if (i25 != 0) {
                        zKBAd2 = null;
                    }
                    if (i27 != 0) {
                        vI3TfJlk2 = null;
                    } else {
                        vI3TfJlk2 = vI3TfJlk;
                    }
                    if (i29 != 0) {
                        jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a2 = j12;
                    }
                    if (i31 != 0) {
                        lx1jI2 = null;
                    } else {
                        lx1jI2 = lx1jI;
                    }
                    if (i33 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i35 != 0) {
                        jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a3 = j13;
                    }
                    if (i38 != 0) {
                        iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i40 != 0) {
                        z12 = z11;
                    }
                    if (i42 != 0) {
                        i49 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i49 = i11;
                    }
                    if (i45 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i47 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    if ((i14 & 262144) != 0) {
                        i44 &= -234881025;
                        zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    z13 = z12;
                    i50 = i49;
                    i51 = iEszJ2B0a;
                    j14 = jEszJ2B0a;
                    lx1jI3 = lx1jI2;
                    map2 = mapEmptyMap;
                    j15 = jOsx7Pl0E;
                    j16 = jEszJ2B0a2;
                    i52 = i44;
                    eY5bX2 = eY5bX3;
                    i53 = -1738717028;
                    vI3TfJlk3 = vI3TfJlk2;
                    zKBAd3 = zKBAd2;
                    jqavh5 = jqavh4;
                    j17 = jEszJ2B0a3;
                    jqavh6 = jqavh3;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                }
                Locale locale15 = Locale.ROOT;
                lowerCase = str2.toLowerCase(locale15);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                i54 = 0;
                if (StringsKt.isBlank(lowerCase)) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                String lowerCase16 = text.toLowerCase(locale15);
                Intrinsics.checkNotNullExpressionValue(lowerCase16, "toLowerCase(...)");
                int iIndexOf$default15 = StringsKt.indexOf$default((CharSequence) lowerCase16, lowerCase, 0, false, 6, (Object) null);
                int length15 = lowerCase.length() + iIndexOf$default15;
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                i55 = 0;
                while (i54 < text.length()) {
                    cCharAt = text.charAt(i54);
                    int i61111110 = i55 + 1;
                    if (z14) {
                        mY3jR.zPJpxWz(String.valueOf(cCharAt));
                    } else {
                        mY3jR.zPJpxWz(String.valueOf(cCharAt));
                    }
                    i54++;
                    i55 = i61111110;
                }
                int i61111111 = i52 << 24;
                int i61111112 = (i52 >> 6) & 8190;
                int i61111113 = i52 >> 3;
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i61111111) | (i61111111 & 1879048192), i61111112 | (458752 & i61111113) | (3670016 & i61111113) | (i61111113 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str3 = str2;
                eY5bX4 = eY5bX2;
                jqavh7 = jqavh6;
                j18 = j15;
                j19 = j14;
                iMpOqqn3 = iMpOqqn2;
                zKBAd4 = zKBAd3;
                vI3TfJlk4 = vI3TfJlk3;
                j20 = j16;
                lx1jI4 = lx1jI3;
                jqavh8 = jqavh5;
                j21 = j17;
                i56 = i51;
                z15 = z13;
                i57 = i50;
                map3 = map2;
                function3 = function2;
                zTkvew5 = zTkvew4;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.VVpVRy
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SFMiYa.ivfTYNl(text, str3, eY5bX4, jqavh7, j18, j19, iMpOqqn3, zKBAd4, vI3TfJlk4, j20, lx1jI4, jqavh8, j21, i56, z15, i57, map3, function3, zTkvew5, i12, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i17 |= 3072;
        z11 = true;
        jqavh3 = jqavh;
        i19 = i14 & 16;
        if (i19 != 0) {
            i17 |= 24576;
        } else if ((i12 & 24576) == 0) {
            if (sFMiYaMK94T.bsO5Vo(j10)) {
                i20 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i20 = 8192;
            }
            i17 |= i20;
        }
        i21 = i14 & 32;
        if (i21 != 0) {
            i17 |= 196608;
            jEszJ2B0a = j11;
        } else {
            jEszJ2B0a = j11;
            if ((i12 & 196608) == 0) {
                if (sFMiYaMK94T.bsO5Vo(jEszJ2B0a)) {
                    i22 = 131072;
                } else {
                    i22 = 65536;
                }
                i17 |= i22;
            }
        }
        i23 = i14 & 64;
        if (i23 != 0) {
            i17 |= 1572864;
        } else if ((i12 & 1572864) == 0) {
            if (sFMiYaMK94T.mTWLV(iMpOqqn)) {
                i24 = 1048576;
            } else {
                i24 = 524288;
            }
            i17 |= i24;
        }
        i25 = i14 & 128;
        if (i25 != 0) {
            i17 |= 12582912;
            zKBAd2 = zKBAd;
        } else {
            zKBAd2 = zKBAd;
            if ((i12 & 12582912) == 0) {
                if (sFMiYaMK94T.mTWLV(zKBAd2)) {
                    i26 = 8388608;
                } else {
                    i26 = 4194304;
                }
                i17 |= i26;
            }
        }
        i27 = i14 & 256;
        if (i27 != 0) {
            i17 |= i18;
        } else if ((i12 & i18) == 0) {
            if (sFMiYaMK94T.mTWLV(vI3TfJlk)) {
                i28 = 67108864;
            } else {
                i28 = 33554432;
            }
            i17 |= i28;
        }
        i29 = i14 & ConstantsKt.MINIMUM_BLOCK_SIZE;
        if (i29 != 0) {
            i17 |= 805306368;
        } else if ((i12 & 805306368) == 0) {
            if (sFMiYaMK94T.bsO5Vo(j12)) {
                i30 = 536870912;
            } else {
                i30 = 268435456;
            }
            i17 |= i30;
        }
        i31 = i14 & RedirectTrail.MAX_SERIALIZED_LEN;
        if (i31 != 0) {
            i32 = i13 | 6;
        } else if ((i13 & 6) == 0) {
            i32 = i13 | (sFMiYaMK94T.mTWLV(lx1jI) ? 4 : 2);
        } else {
            i32 = i13;
        }
        i33 = i14 & EmiUtil.EMI_PLAN_REQUEST_CODE;
        if (i33 != 0) {
            i32 |= 48;
        } else if ((i13 & 48) == 0) {
            if (sFMiYaMK94T.mTWLV(jqavh2)) {
                i16 = 32;
            }
            i32 |= i16;
        }
        i34 = i32;
        i35 = i14 & 4096;
        if (i35 != 0) {
            i36 = i34 | 384;
        } else if ((i13 & 384) == 0) {
            if (sFMiYaMK94T.bsO5Vo(j13)) {
                i37 = 256;
            } else {
                i37 = 128;
            }
            i36 = i34 | i37;
        } else {
            i36 = i34;
        }
        i38 = i14 & 8192;
        if (i38 != 0) {
            if ((i13 & 3072) == 0) {
                iEszJ2B0a = i10;
                if (sFMiYaMK94T.n84TFkA9(iEszJ2B0a)) {
                    i39 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i39 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i36 |= i39;
            }
            i40 = i14 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            if (i40 != 0) {
                if ((i13 & 24576) == 0) {
                    z12 = z10;
                    if (sFMiYaMK94T.rtsRj(z12)) {
                        i41 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i41 = 8192;
                    }
                    i36 |= i41;
                }
                i42 = i14 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
                if (i42 != 0) {
                    if ((i13 & 196608) == 0) {
                        int i6122 = i36;
                        if (sFMiYaMK94T.n84TFkA9(i11)) {
                            i43 = 131072;
                        } else {
                            i43 = 65536;
                        }
                        i44 = i6122 | i43;
                    }
                    i45 = i14 & 65536;
                    if (i45 != 0) {
                        i44 |= 1572864;
                    } else if ((i13 & 1572864) == 0) {
                        if (sFMiYaMK94T.aNB31q(map)) {
                            i46 = 1048576;
                        } else {
                            i46 = 524288;
                        }
                        i44 |= i46;
                    }
                    i47 = i14 & 131072;
                    if (i47 != 0) {
                        i44 |= 12582912;
                    } else if ((i13 & 12582912) == 0) {
                        if (sFMiYaMK94T.aNB31q(function1)) {
                            i48 = 8388608;
                        } else {
                            i48 = 4194304;
                        }
                        i44 |= i48;
                    }
                    if ((i13 & i18) != 0) {
                        if ((i14 & 262144) == 0) {
                            i58 = 33554432;
                        } else {
                            i58 = 33554432;
                        }
                        i44 |= i58;
                    }
                    if ((i17 & 306783379) != 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i12 & 1) != 0) {
                            if (i59 != 0) {
                                str2 = "";
                            }
                            if (i60 != 0) {
                                eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                            } else {
                                eY5bX3 = eY5bX2;
                            }
                            if (i61 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i19 != 0) {
                                jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                            } else {
                                jOsx7Pl0E = j10;
                            }
                            if (i21 != 0) {
                                jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            }
                            if (i23 != 0) {
                                iMpOqqn2 = null;
                            } else {
                                iMpOqqn2 = iMpOqqn;
                            }
                            if (i25 != 0) {
                                zKBAd2 = null;
                            }
                            if (i27 != 0) {
                                vI3TfJlk2 = null;
                            } else {
                                vI3TfJlk2 = vI3TfJlk;
                            }
                            if (i29 != 0) {
                                jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a2 = j12;
                            }
                            if (i31 != 0) {
                                lx1jI2 = null;
                            } else {
                                lx1jI2 = lx1jI;
                            }
                            if (i33 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i35 != 0) {
                                jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a3 = j13;
                            }
                            if (i38 != 0) {
                                iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i40 != 0) {
                                z12 = z11;
                            }
                            if (i42 != 0) {
                                i49 = IntCompanionObject.MAX_VALUE;
                            } else {
                                i49 = i11;
                            }
                            if (i45 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i47 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            if ((i14 & 262144) != 0) {
                                i44 &= -234881025;
                                zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            } else {
                                zTkvew4 = zTkvew3;
                            }
                            z13 = z12;
                            i50 = i49;
                            i51 = iEszJ2B0a;
                            j14 = jEszJ2B0a;
                            lx1jI3 = lx1jI2;
                            map2 = mapEmptyMap;
                            j15 = jOsx7Pl0E;
                            j16 = jEszJ2B0a2;
                            i52 = i44;
                            eY5bX2 = eY5bX3;
                            i53 = -1738717028;
                            vI3TfJlk3 = vI3TfJlk2;
                            zKBAd3 = zKBAd2;
                            jqavh5 = jqavh4;
                            j17 = jEszJ2B0a3;
                            jqavh6 = jqavh3;
                        } else {
                            if (i59 != 0) {
                                str2 = "";
                            }
                            if (i60 != 0) {
                                eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                            } else {
                                eY5bX3 = eY5bX2;
                            }
                            if (i61 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i19 != 0) {
                                jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                            } else {
                                jOsx7Pl0E = j10;
                            }
                            if (i21 != 0) {
                                jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            }
                            if (i23 != 0) {
                                iMpOqqn2 = null;
                            } else {
                                iMpOqqn2 = iMpOqqn;
                            }
                            if (i25 != 0) {
                                zKBAd2 = null;
                            }
                            if (i27 != 0) {
                                vI3TfJlk2 = null;
                            } else {
                                vI3TfJlk2 = vI3TfJlk;
                            }
                            if (i29 != 0) {
                                jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a2 = j12;
                            }
                            if (i31 != 0) {
                                lx1jI2 = null;
                            } else {
                                lx1jI2 = lx1jI;
                            }
                            if (i33 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i35 != 0) {
                                jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a3 = j13;
                            }
                            if (i38 != 0) {
                                iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i40 != 0) {
                                z12 = z11;
                            }
                            if (i42 != 0) {
                                i49 = IntCompanionObject.MAX_VALUE;
                            } else {
                                i49 = i11;
                            }
                            if (i45 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i47 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            if ((i14 & 262144) != 0) {
                                i44 &= -234881025;
                                zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            } else {
                                zTkvew4 = zTkvew3;
                            }
                            z13 = z12;
                            i50 = i49;
                            i51 = iEszJ2B0a;
                            j14 = jEszJ2B0a;
                            lx1jI3 = lx1jI2;
                            map2 = mapEmptyMap;
                            j15 = jOsx7Pl0E;
                            j16 = jEszJ2B0a2;
                            i52 = i44;
                            eY5bX2 = eY5bX3;
                            i53 = -1738717028;
                            vI3TfJlk3 = vI3TfJlk2;
                            zKBAd3 = zKBAd2;
                            jqavh5 = jqavh4;
                            j17 = jEszJ2B0a3;
                            jqavh6 = jqavh3;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                        }
                        Locale locale16 = Locale.ROOT;
                        lowerCase = str2.toLowerCase(locale16);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        i54 = 0;
                        if (StringsKt.isBlank(lowerCase)) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        String lowerCase17 = text.toLowerCase(locale16);
                        Intrinsics.checkNotNullExpressionValue(lowerCase17, "toLowerCase(...)");
                        int iIndexOf$default16 = StringsKt.indexOf$default((CharSequence) lowerCase17, lowerCase, 0, false, 6, (Object) null);
                        int length16 = lowerCase.length() + iIndexOf$default16;
                        mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                        i55 = 0;
                        while (i54 < text.length()) {
                            cCharAt = text.charAt(i54);
                            int i61111114 = i55 + 1;
                            if (z14) {
                                mY3jR.zPJpxWz(String.valueOf(cCharAt));
                            } else {
                                mY3jR.zPJpxWz(String.valueOf(cCharAt));
                            }
                            i54++;
                            i55 = i61111114;
                        }
                        int i61111115 = i52 << 24;
                        int i61111116 = (i52 >> 6) & 8190;
                        int i61111117 = i52 >> 3;
                        sFMiYa2 = sFMiYaMK94T;
                        HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i61111115) | (i61111115 & 1879048192), i61111116 | (458752 & i61111117) | (3670016 & i61111117) | (i61111117 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        str3 = str2;
                        eY5bX4 = eY5bX2;
                        jqavh7 = jqavh6;
                        j18 = j15;
                        j19 = j14;
                        iMpOqqn3 = iMpOqqn2;
                        zKBAd4 = zKBAd3;
                        vI3TfJlk4 = vI3TfJlk3;
                        j20 = j16;
                        lx1jI4 = lx1jI3;
                        jqavh8 = jqavh5;
                        j21 = j17;
                        i56 = i51;
                        z15 = z13;
                        i57 = i50;
                        map3 = map2;
                        function3 = function2;
                        zTkvew5 = zTkvew4;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i12 & 1) != 0) {
                            if (i59 != 0) {
                                str2 = "";
                            }
                            if (i60 != 0) {
                                eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                            } else {
                                eY5bX3 = eY5bX2;
                            }
                            if (i61 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i19 != 0) {
                                jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                            } else {
                                jOsx7Pl0E = j10;
                            }
                            if (i21 != 0) {
                                jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            }
                            if (i23 != 0) {
                                iMpOqqn2 = null;
                            } else {
                                iMpOqqn2 = iMpOqqn;
                            }
                            if (i25 != 0) {
                                zKBAd2 = null;
                            }
                            if (i27 != 0) {
                                vI3TfJlk2 = null;
                            } else {
                                vI3TfJlk2 = vI3TfJlk;
                            }
                            if (i29 != 0) {
                                jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a2 = j12;
                            }
                            if (i31 != 0) {
                                lx1jI2 = null;
                            } else {
                                lx1jI2 = lx1jI;
                            }
                            if (i33 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i35 != 0) {
                                jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a3 = j13;
                            }
                            if (i38 != 0) {
                                iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i40 != 0) {
                                z12 = z11;
                            }
                            if (i42 != 0) {
                                i49 = IntCompanionObject.MAX_VALUE;
                            } else {
                                i49 = i11;
                            }
                            if (i45 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i47 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            if ((i14 & 262144) != 0) {
                                i44 &= -234881025;
                                zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            } else {
                                zTkvew4 = zTkvew3;
                            }
                            z13 = z12;
                            i50 = i49;
                            i51 = iEszJ2B0a;
                            j14 = jEszJ2B0a;
                            lx1jI3 = lx1jI2;
                            map2 = mapEmptyMap;
                            j15 = jOsx7Pl0E;
                            j16 = jEszJ2B0a2;
                            i52 = i44;
                            eY5bX2 = eY5bX3;
                            i53 = -1738717028;
                            vI3TfJlk3 = vI3TfJlk2;
                            zKBAd3 = zKBAd2;
                            jqavh5 = jqavh4;
                            j17 = jEszJ2B0a3;
                            jqavh6 = jqavh3;
                        } else {
                            if (i59 != 0) {
                                str2 = "";
                            }
                            if (i60 != 0) {
                                eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                            } else {
                                eY5bX3 = eY5bX2;
                            }
                            if (i61 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i19 != 0) {
                                jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                            } else {
                                jOsx7Pl0E = j10;
                            }
                            if (i21 != 0) {
                                jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            }
                            if (i23 != 0) {
                                iMpOqqn2 = null;
                            } else {
                                iMpOqqn2 = iMpOqqn;
                            }
                            if (i25 != 0) {
                                zKBAd2 = null;
                            }
                            if (i27 != 0) {
                                vI3TfJlk2 = null;
                            } else {
                                vI3TfJlk2 = vI3TfJlk;
                            }
                            if (i29 != 0) {
                                jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a2 = j12;
                            }
                            if (i31 != 0) {
                                lx1jI2 = null;
                            } else {
                                lx1jI2 = lx1jI;
                            }
                            if (i33 != 0) {
                                jqavh4 = null;
                            } else {
                                jqavh4 = jqavh2;
                            }
                            if (i35 != 0) {
                                jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                            } else {
                                jEszJ2B0a3 = j13;
                            }
                            if (i38 != 0) {
                                iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                            }
                            if (i40 != 0) {
                                z12 = z11;
                            }
                            if (i42 != 0) {
                                i49 = IntCompanionObject.MAX_VALUE;
                            } else {
                                i49 = i11;
                            }
                            if (i45 != 0) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = map;
                            }
                            if (i47 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function2 = (Function1) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            if ((i14 & 262144) != 0) {
                                i44 &= -234881025;
                                zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                            } else {
                                zTkvew4 = zTkvew3;
                            }
                            z13 = z12;
                            i50 = i49;
                            i51 = iEszJ2B0a;
                            j14 = jEszJ2B0a;
                            lx1jI3 = lx1jI2;
                            map2 = mapEmptyMap;
                            j15 = jOsx7Pl0E;
                            j16 = jEszJ2B0a2;
                            i52 = i44;
                            eY5bX2 = eY5bX3;
                            i53 = -1738717028;
                            vI3TfJlk3 = vI3TfJlk2;
                            zKBAd3 = zKBAd2;
                            jqavh5 = jqavh4;
                            j17 = jEszJ2B0a3;
                            jqavh6 = jqavh3;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                        }
                        Locale locale17 = Locale.ROOT;
                        lowerCase = str2.toLowerCase(locale17);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        i54 = 0;
                        if (StringsKt.isBlank(lowerCase)) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        String lowerCase18 = text.toLowerCase(locale17);
                        Intrinsics.checkNotNullExpressionValue(lowerCase18, "toLowerCase(...)");
                        int iIndexOf$default17 = StringsKt.indexOf$default((CharSequence) lowerCase18, lowerCase, 0, false, 6, (Object) null);
                        int length17 = lowerCase.length() + iIndexOf$default17;
                        mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                        i55 = 0;
                        while (i54 < text.length()) {
                            cCharAt = text.charAt(i54);
                            int i61111118 = i55 + 1;
                            if (z14) {
                                mY3jR.zPJpxWz(String.valueOf(cCharAt));
                            } else {
                                mY3jR.zPJpxWz(String.valueOf(cCharAt));
                            }
                            i54++;
                            i55 = i61111118;
                        }
                        int i61111119 = i52 << 24;
                        int i611111110 = (i52 >> 6) & 8190;
                        int i611111111 = i52 >> 3;
                        sFMiYa2 = sFMiYaMK94T;
                        HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i61111119) | (i61111119 & 1879048192), i611111110 | (458752 & i611111111) | (3670016 & i611111111) | (i611111111 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        str3 = str2;
                        eY5bX4 = eY5bX2;
                        jqavh7 = jqavh6;
                        j18 = j15;
                        j19 = j14;
                        iMpOqqn3 = iMpOqqn2;
                        zKBAd4 = zKBAd3;
                        vI3TfJlk4 = vI3TfJlk3;
                        j20 = j16;
                        lx1jI4 = lx1jI3;
                        jqavh8 = jqavh5;
                        j21 = j17;
                        i56 = i51;
                        z15 = z13;
                        i57 = i50;
                        map3 = map2;
                        function3 = function2;
                        zTkvew5 = zTkvew4;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.VVpVRy
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SFMiYa.ivfTYNl(text, str3, eY5bX4, jqavh7, j18, j19, iMpOqqn3, zKBAd4, vI3TfJlk4, j20, lx1jI4, jqavh8, j21, i56, z15, i57, map3, function3, zTkvew5, i12, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i36 |= 196608;
                i44 = i36;
                i45 = i14 & 65536;
                if (i45 != 0) {
                    i44 |= 1572864;
                } else if ((i13 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(map)) {
                        i46 = 1048576;
                    } else {
                        i46 = 524288;
                    }
                    i44 |= i46;
                }
                i47 = i14 & 131072;
                if (i47 != 0) {
                    i44 |= 12582912;
                } else if ((i13 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i48 = 8388608;
                    } else {
                        i48 = 4194304;
                    }
                    i44 |= i48;
                }
                if ((i13 & i18) != 0) {
                    if ((i14 & 262144) == 0) {
                        i58 = 33554432;
                    } else {
                        i58 = 33554432;
                    }
                    i44 |= i58;
                }
                if ((i17 & 306783379) != 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    } else {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                    }
                    Locale locale18 = Locale.ROOT;
                    lowerCase = str2.toLowerCase(locale18);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    i54 = 0;
                    if (StringsKt.isBlank(lowerCase)) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    String lowerCase19 = text.toLowerCase(locale18);
                    Intrinsics.checkNotNullExpressionValue(lowerCase19, "toLowerCase(...)");
                    int iIndexOf$default18 = StringsKt.indexOf$default((CharSequence) lowerCase19, lowerCase, 0, false, 6, (Object) null);
                    int length18 = lowerCase.length() + iIndexOf$default18;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    i55 = 0;
                    while (i54 < text.length()) {
                        cCharAt = text.charAt(i54);
                        int i611111112 = i55 + 1;
                        if (z14) {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        } else {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        }
                        i54++;
                        i55 = i611111112;
                    }
                    int i611111113 = i52 << 24;
                    int i611111114 = (i52 >> 6) & 8190;
                    int i611111115 = i52 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i611111113) | (i611111113 & 1879048192), i611111114 | (458752 & i611111115) | (3670016 & i611111115) | (i611111115 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str3 = str2;
                    eY5bX4 = eY5bX2;
                    jqavh7 = jqavh6;
                    j18 = j15;
                    j19 = j14;
                    iMpOqqn3 = iMpOqqn2;
                    zKBAd4 = zKBAd3;
                    vI3TfJlk4 = vI3TfJlk3;
                    j20 = j16;
                    lx1jI4 = lx1jI3;
                    jqavh8 = jqavh5;
                    j21 = j17;
                    i56 = i51;
                    z15 = z13;
                    i57 = i50;
                    map3 = map2;
                    function3 = function2;
                    zTkvew5 = zTkvew4;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    } else {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                    }
                    Locale locale19 = Locale.ROOT;
                    lowerCase = str2.toLowerCase(locale19);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    i54 = 0;
                    if (StringsKt.isBlank(lowerCase)) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    String lowerCase110 = text.toLowerCase(locale19);
                    Intrinsics.checkNotNullExpressionValue(lowerCase110, "toLowerCase(...)");
                    int iIndexOf$default19 = StringsKt.indexOf$default((CharSequence) lowerCase110, lowerCase, 0, false, 6, (Object) null);
                    int length19 = lowerCase.length() + iIndexOf$default19;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    i55 = 0;
                    while (i54 < text.length()) {
                        cCharAt = text.charAt(i54);
                        int i611111116 = i55 + 1;
                        if (z14) {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        } else {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        }
                        i54++;
                        i55 = i611111116;
                    }
                    int i611111117 = i52 << 24;
                    int i611111118 = (i52 >> 6) & 8190;
                    int i611111119 = i52 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i611111117) | (i611111117 & 1879048192), i611111118 | (458752 & i611111119) | (3670016 & i611111119) | (i611111119 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str3 = str2;
                    eY5bX4 = eY5bX2;
                    jqavh7 = jqavh6;
                    j18 = j15;
                    j19 = j14;
                    iMpOqqn3 = iMpOqqn2;
                    zKBAd4 = zKBAd3;
                    vI3TfJlk4 = vI3TfJlk3;
                    j20 = j16;
                    lx1jI4 = lx1jI3;
                    jqavh8 = jqavh5;
                    j21 = j17;
                    i56 = i51;
                    z15 = z13;
                    i57 = i50;
                    map3 = map2;
                    function3 = function2;
                    zTkvew5 = zTkvew4;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.VVpVRy
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SFMiYa.ivfTYNl(text, str3, eY5bX4, jqavh7, j18, j19, iMpOqqn3, zKBAd4, vI3TfJlk4, j20, lx1jI4, jqavh8, j21, i56, z15, i57, map3, function3, zTkvew5, i12, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i36 |= 24576;
            z12 = z10;
            i42 = i14 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
            if (i42 != 0) {
                if ((i13 & 196608) == 0) {
                    int i6123 = i36;
                    if (sFMiYaMK94T.n84TFkA9(i11)) {
                        i43 = 131072;
                    } else {
                        i43 = 65536;
                    }
                    i44 = i6123 | i43;
                }
                i45 = i14 & 65536;
                if (i45 != 0) {
                    i44 |= 1572864;
                } else if ((i13 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(map)) {
                        i46 = 1048576;
                    } else {
                        i46 = 524288;
                    }
                    i44 |= i46;
                }
                i47 = i14 & 131072;
                if (i47 != 0) {
                    i44 |= 12582912;
                } else if ((i13 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i48 = 8388608;
                    } else {
                        i48 = 4194304;
                    }
                    i44 |= i48;
                }
                if ((i13 & i18) != 0) {
                    if ((i14 & 262144) == 0) {
                        i58 = 33554432;
                    } else {
                        i58 = 33554432;
                    }
                    i44 |= i58;
                }
                if ((i17 & 306783379) != 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    } else {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                    }
                    Locale locale110 = Locale.ROOT;
                    lowerCase = str2.toLowerCase(locale110);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    i54 = 0;
                    if (StringsKt.isBlank(lowerCase)) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    String lowerCase111 = text.toLowerCase(locale110);
                    Intrinsics.checkNotNullExpressionValue(lowerCase111, "toLowerCase(...)");
                    int iIndexOf$default110 = StringsKt.indexOf$default((CharSequence) lowerCase111, lowerCase, 0, false, 6, (Object) null);
                    int length110 = lowerCase.length() + iIndexOf$default110;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    i55 = 0;
                    while (i54 < text.length()) {
                        cCharAt = text.charAt(i54);
                        int i6111111110 = i55 + 1;
                        if (z14) {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        } else {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        }
                        i54++;
                        i55 = i6111111110;
                    }
                    int i6111111111 = i52 << 24;
                    int i6111111112 = (i52 >> 6) & 8190;
                    int i6111111113 = i52 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i6111111111) | (i6111111111 & 1879048192), i6111111112 | (458752 & i6111111113) | (3670016 & i6111111113) | (i6111111113 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str3 = str2;
                    eY5bX4 = eY5bX2;
                    jqavh7 = jqavh6;
                    j18 = j15;
                    j19 = j14;
                    iMpOqqn3 = iMpOqqn2;
                    zKBAd4 = zKBAd3;
                    vI3TfJlk4 = vI3TfJlk3;
                    j20 = j16;
                    lx1jI4 = lx1jI3;
                    jqavh8 = jqavh5;
                    j21 = j17;
                    i56 = i51;
                    z15 = z13;
                    i57 = i50;
                    map3 = map2;
                    function3 = function2;
                    zTkvew5 = zTkvew4;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    } else {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                    }
                    Locale locale111 = Locale.ROOT;
                    lowerCase = str2.toLowerCase(locale111);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    i54 = 0;
                    if (StringsKt.isBlank(lowerCase)) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    String lowerCase112 = text.toLowerCase(locale111);
                    Intrinsics.checkNotNullExpressionValue(lowerCase112, "toLowerCase(...)");
                    int iIndexOf$default111 = StringsKt.indexOf$default((CharSequence) lowerCase112, lowerCase, 0, false, 6, (Object) null);
                    int length111 = lowerCase.length() + iIndexOf$default111;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    i55 = 0;
                    while (i54 < text.length()) {
                        cCharAt = text.charAt(i54);
                        int i6111111114 = i55 + 1;
                        if (z14) {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        } else {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        }
                        i54++;
                        i55 = i6111111114;
                    }
                    int i6111111115 = i52 << 24;
                    int i6111111116 = (i52 >> 6) & 8190;
                    int i6111111117 = i52 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i6111111115) | (i6111111115 & 1879048192), i6111111116 | (458752 & i6111111117) | (3670016 & i6111111117) | (i6111111117 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str3 = str2;
                    eY5bX4 = eY5bX2;
                    jqavh7 = jqavh6;
                    j18 = j15;
                    j19 = j14;
                    iMpOqqn3 = iMpOqqn2;
                    zKBAd4 = zKBAd3;
                    vI3TfJlk4 = vI3TfJlk3;
                    j20 = j16;
                    lx1jI4 = lx1jI3;
                    jqavh8 = jqavh5;
                    j21 = j17;
                    i56 = i51;
                    z15 = z13;
                    i57 = i50;
                    map3 = map2;
                    function3 = function2;
                    zTkvew5 = zTkvew4;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.VVpVRy
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SFMiYa.ivfTYNl(text, str3, eY5bX4, jqavh7, j18, j19, iMpOqqn3, zKBAd4, vI3TfJlk4, j20, lx1jI4, jqavh8, j21, i56, z15, i57, map3, function3, zTkvew5, i12, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i36 |= 196608;
            i44 = i36;
            i45 = i14 & 65536;
            if (i45 != 0) {
                i44 |= 1572864;
            } else if ((i13 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(map)) {
                    i46 = 1048576;
                } else {
                    i46 = 524288;
                }
                i44 |= i46;
            }
            i47 = i14 & 131072;
            if (i47 != 0) {
                i44 |= 12582912;
            } else if ((i13 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i48 = 8388608;
                } else {
                    i48 = 4194304;
                }
                i44 |= i48;
            }
            if ((i13 & i18) != 0) {
                if ((i14 & 262144) == 0) {
                    i58 = 33554432;
                } else {
                    i58 = 33554432;
                }
                i44 |= i58;
            }
            if ((i17 & 306783379) != 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i12 & 1) != 0) {
                    if (i59 != 0) {
                        str2 = "";
                    }
                    if (i60 != 0) {
                        eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                    } else {
                        eY5bX3 = eY5bX2;
                    }
                    if (i61 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i19 != 0) {
                        jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                    } else {
                        jOsx7Pl0E = j10;
                    }
                    if (i21 != 0) {
                        jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    }
                    if (i23 != 0) {
                        iMpOqqn2 = null;
                    } else {
                        iMpOqqn2 = iMpOqqn;
                    }
                    if (i25 != 0) {
                        zKBAd2 = null;
                    }
                    if (i27 != 0) {
                        vI3TfJlk2 = null;
                    } else {
                        vI3TfJlk2 = vI3TfJlk;
                    }
                    if (i29 != 0) {
                        jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a2 = j12;
                    }
                    if (i31 != 0) {
                        lx1jI2 = null;
                    } else {
                        lx1jI2 = lx1jI;
                    }
                    if (i33 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i35 != 0) {
                        jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a3 = j13;
                    }
                    if (i38 != 0) {
                        iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i40 != 0) {
                        z12 = z11;
                    }
                    if (i42 != 0) {
                        i49 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i49 = i11;
                    }
                    if (i45 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i47 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    if ((i14 & 262144) != 0) {
                        i44 &= -234881025;
                        zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    z13 = z12;
                    i50 = i49;
                    i51 = iEszJ2B0a;
                    j14 = jEszJ2B0a;
                    lx1jI3 = lx1jI2;
                    map2 = mapEmptyMap;
                    j15 = jOsx7Pl0E;
                    j16 = jEszJ2B0a2;
                    i52 = i44;
                    eY5bX2 = eY5bX3;
                    i53 = -1738717028;
                    vI3TfJlk3 = vI3TfJlk2;
                    zKBAd3 = zKBAd2;
                    jqavh5 = jqavh4;
                    j17 = jEszJ2B0a3;
                    jqavh6 = jqavh3;
                } else {
                    if (i59 != 0) {
                        str2 = "";
                    }
                    if (i60 != 0) {
                        eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                    } else {
                        eY5bX3 = eY5bX2;
                    }
                    if (i61 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i19 != 0) {
                        jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                    } else {
                        jOsx7Pl0E = j10;
                    }
                    if (i21 != 0) {
                        jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    }
                    if (i23 != 0) {
                        iMpOqqn2 = null;
                    } else {
                        iMpOqqn2 = iMpOqqn;
                    }
                    if (i25 != 0) {
                        zKBAd2 = null;
                    }
                    if (i27 != 0) {
                        vI3TfJlk2 = null;
                    } else {
                        vI3TfJlk2 = vI3TfJlk;
                    }
                    if (i29 != 0) {
                        jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a2 = j12;
                    }
                    if (i31 != 0) {
                        lx1jI2 = null;
                    } else {
                        lx1jI2 = lx1jI;
                    }
                    if (i33 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i35 != 0) {
                        jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a3 = j13;
                    }
                    if (i38 != 0) {
                        iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i40 != 0) {
                        z12 = z11;
                    }
                    if (i42 != 0) {
                        i49 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i49 = i11;
                    }
                    if (i45 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i47 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    if ((i14 & 262144) != 0) {
                        i44 &= -234881025;
                        zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    z13 = z12;
                    i50 = i49;
                    i51 = iEszJ2B0a;
                    j14 = jEszJ2B0a;
                    lx1jI3 = lx1jI2;
                    map2 = mapEmptyMap;
                    j15 = jOsx7Pl0E;
                    j16 = jEszJ2B0a2;
                    i52 = i44;
                    eY5bX2 = eY5bX3;
                    i53 = -1738717028;
                    vI3TfJlk3 = vI3TfJlk2;
                    zKBAd3 = zKBAd2;
                    jqavh5 = jqavh4;
                    j17 = jEszJ2B0a3;
                    jqavh6 = jqavh3;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                }
                Locale locale112 = Locale.ROOT;
                lowerCase = str2.toLowerCase(locale112);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                i54 = 0;
                if (StringsKt.isBlank(lowerCase)) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                String lowerCase113 = text.toLowerCase(locale112);
                Intrinsics.checkNotNullExpressionValue(lowerCase113, "toLowerCase(...)");
                int iIndexOf$default112 = StringsKt.indexOf$default((CharSequence) lowerCase113, lowerCase, 0, false, 6, (Object) null);
                int length112 = lowerCase.length() + iIndexOf$default112;
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                i55 = 0;
                while (i54 < text.length()) {
                    cCharAt = text.charAt(i54);
                    int i6111111118 = i55 + 1;
                    if (z14) {
                        mY3jR.zPJpxWz(String.valueOf(cCharAt));
                    } else {
                        mY3jR.zPJpxWz(String.valueOf(cCharAt));
                    }
                    i54++;
                    i55 = i6111111118;
                }
                int i6111111119 = i52 << 24;
                int i61111111110 = (i52 >> 6) & 8190;
                int i61111111111 = i52 >> 3;
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i6111111119) | (i6111111119 & 1879048192), i61111111110 | (458752 & i61111111111) | (3670016 & i61111111111) | (i61111111111 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str3 = str2;
                eY5bX4 = eY5bX2;
                jqavh7 = jqavh6;
                j18 = j15;
                j19 = j14;
                iMpOqqn3 = iMpOqqn2;
                zKBAd4 = zKBAd3;
                vI3TfJlk4 = vI3TfJlk3;
                j20 = j16;
                lx1jI4 = lx1jI3;
                jqavh8 = jqavh5;
                j21 = j17;
                i56 = i51;
                z15 = z13;
                i57 = i50;
                map3 = map2;
                function3 = function2;
                zTkvew5 = zTkvew4;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i12 & 1) != 0) {
                    if (i59 != 0) {
                        str2 = "";
                    }
                    if (i60 != 0) {
                        eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                    } else {
                        eY5bX3 = eY5bX2;
                    }
                    if (i61 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i19 != 0) {
                        jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                    } else {
                        jOsx7Pl0E = j10;
                    }
                    if (i21 != 0) {
                        jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    }
                    if (i23 != 0) {
                        iMpOqqn2 = null;
                    } else {
                        iMpOqqn2 = iMpOqqn;
                    }
                    if (i25 != 0) {
                        zKBAd2 = null;
                    }
                    if (i27 != 0) {
                        vI3TfJlk2 = null;
                    } else {
                        vI3TfJlk2 = vI3TfJlk;
                    }
                    if (i29 != 0) {
                        jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a2 = j12;
                    }
                    if (i31 != 0) {
                        lx1jI2 = null;
                    } else {
                        lx1jI2 = lx1jI;
                    }
                    if (i33 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i35 != 0) {
                        jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a3 = j13;
                    }
                    if (i38 != 0) {
                        iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i40 != 0) {
                        z12 = z11;
                    }
                    if (i42 != 0) {
                        i49 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i49 = i11;
                    }
                    if (i45 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i47 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    if ((i14 & 262144) != 0) {
                        i44 &= -234881025;
                        zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    z13 = z12;
                    i50 = i49;
                    i51 = iEszJ2B0a;
                    j14 = jEszJ2B0a;
                    lx1jI3 = lx1jI2;
                    map2 = mapEmptyMap;
                    j15 = jOsx7Pl0E;
                    j16 = jEszJ2B0a2;
                    i52 = i44;
                    eY5bX2 = eY5bX3;
                    i53 = -1738717028;
                    vI3TfJlk3 = vI3TfJlk2;
                    zKBAd3 = zKBAd2;
                    jqavh5 = jqavh4;
                    j17 = jEszJ2B0a3;
                    jqavh6 = jqavh3;
                } else {
                    if (i59 != 0) {
                        str2 = "";
                    }
                    if (i60 != 0) {
                        eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                    } else {
                        eY5bX3 = eY5bX2;
                    }
                    if (i61 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i19 != 0) {
                        jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                    } else {
                        jOsx7Pl0E = j10;
                    }
                    if (i21 != 0) {
                        jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    }
                    if (i23 != 0) {
                        iMpOqqn2 = null;
                    } else {
                        iMpOqqn2 = iMpOqqn;
                    }
                    if (i25 != 0) {
                        zKBAd2 = null;
                    }
                    if (i27 != 0) {
                        vI3TfJlk2 = null;
                    } else {
                        vI3TfJlk2 = vI3TfJlk;
                    }
                    if (i29 != 0) {
                        jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a2 = j12;
                    }
                    if (i31 != 0) {
                        lx1jI2 = null;
                    } else {
                        lx1jI2 = lx1jI;
                    }
                    if (i33 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i35 != 0) {
                        jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a3 = j13;
                    }
                    if (i38 != 0) {
                        iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i40 != 0) {
                        z12 = z11;
                    }
                    if (i42 != 0) {
                        i49 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i49 = i11;
                    }
                    if (i45 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i47 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    if ((i14 & 262144) != 0) {
                        i44 &= -234881025;
                        zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    z13 = z12;
                    i50 = i49;
                    i51 = iEszJ2B0a;
                    j14 = jEszJ2B0a;
                    lx1jI3 = lx1jI2;
                    map2 = mapEmptyMap;
                    j15 = jOsx7Pl0E;
                    j16 = jEszJ2B0a2;
                    i52 = i44;
                    eY5bX2 = eY5bX3;
                    i53 = -1738717028;
                    vI3TfJlk3 = vI3TfJlk2;
                    zKBAd3 = zKBAd2;
                    jqavh5 = jqavh4;
                    j17 = jEszJ2B0a3;
                    jqavh6 = jqavh3;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                }
                Locale locale113 = Locale.ROOT;
                lowerCase = str2.toLowerCase(locale113);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                i54 = 0;
                if (StringsKt.isBlank(lowerCase)) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                String lowerCase114 = text.toLowerCase(locale113);
                Intrinsics.checkNotNullExpressionValue(lowerCase114, "toLowerCase(...)");
                int iIndexOf$default113 = StringsKt.indexOf$default((CharSequence) lowerCase114, lowerCase, 0, false, 6, (Object) null);
                int length113 = lowerCase.length() + iIndexOf$default113;
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                i55 = 0;
                while (i54 < text.length()) {
                    cCharAt = text.charAt(i54);
                    int i61111111112 = i55 + 1;
                    if (z14) {
                        mY3jR.zPJpxWz(String.valueOf(cCharAt));
                    } else {
                        mY3jR.zPJpxWz(String.valueOf(cCharAt));
                    }
                    i54++;
                    i55 = i61111111112;
                }
                int i61111111113 = i52 << 24;
                int i61111111114 = (i52 >> 6) & 8190;
                int i61111111115 = i52 >> 3;
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i61111111113) | (i61111111113 & 1879048192), i61111111114 | (458752 & i61111111115) | (3670016 & i61111111115) | (i61111111115 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str3 = str2;
                eY5bX4 = eY5bX2;
                jqavh7 = jqavh6;
                j18 = j15;
                j19 = j14;
                iMpOqqn3 = iMpOqqn2;
                zKBAd4 = zKBAd3;
                vI3TfJlk4 = vI3TfJlk3;
                j20 = j16;
                lx1jI4 = lx1jI3;
                jqavh8 = jqavh5;
                j21 = j17;
                i56 = i51;
                z15 = z13;
                i57 = i50;
                map3 = map2;
                function3 = function2;
                zTkvew5 = zTkvew4;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.VVpVRy
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SFMiYa.ivfTYNl(text, str3, eY5bX4, jqavh7, j18, j19, iMpOqqn3, zKBAd4, vI3TfJlk4, j20, lx1jI4, jqavh8, j21, i56, z15, i57, map3, function3, zTkvew5, i12, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i36 |= 3072;
        iEszJ2B0a = i10;
        i40 = i14 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
        if (i40 != 0) {
            if ((i13 & 24576) == 0) {
                z12 = z10;
                if (sFMiYaMK94T.rtsRj(z12)) {
                    i41 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i41 = 8192;
                }
                i36 |= i41;
            }
            i42 = i14 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
            if (i42 != 0) {
                if ((i13 & 196608) == 0) {
                    int i6124 = i36;
                    if (sFMiYaMK94T.n84TFkA9(i11)) {
                        i43 = 131072;
                    } else {
                        i43 = 65536;
                    }
                    i44 = i6124 | i43;
                }
                i45 = i14 & 65536;
                if (i45 != 0) {
                    i44 |= 1572864;
                } else if ((i13 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(map)) {
                        i46 = 1048576;
                    } else {
                        i46 = 524288;
                    }
                    i44 |= i46;
                }
                i47 = i14 & 131072;
                if (i47 != 0) {
                    i44 |= 12582912;
                } else if ((i13 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i48 = 8388608;
                    } else {
                        i48 = 4194304;
                    }
                    i44 |= i48;
                }
                if ((i13 & i18) != 0) {
                    if ((i14 & 262144) == 0) {
                        i58 = 33554432;
                    } else {
                        i58 = 33554432;
                    }
                    i44 |= i58;
                }
                if ((i17 & 306783379) != 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    } else {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                    }
                    Locale locale114 = Locale.ROOT;
                    lowerCase = str2.toLowerCase(locale114);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    i54 = 0;
                    if (StringsKt.isBlank(lowerCase)) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    String lowerCase115 = text.toLowerCase(locale114);
                    Intrinsics.checkNotNullExpressionValue(lowerCase115, "toLowerCase(...)");
                    int iIndexOf$default114 = StringsKt.indexOf$default((CharSequence) lowerCase115, lowerCase, 0, false, 6, (Object) null);
                    int length114 = lowerCase.length() + iIndexOf$default114;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    i55 = 0;
                    while (i54 < text.length()) {
                        cCharAt = text.charAt(i54);
                        int i61111111116 = i55 + 1;
                        if (z14) {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        } else {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        }
                        i54++;
                        i55 = i61111111116;
                    }
                    int i61111111117 = i52 << 24;
                    int i61111111118 = (i52 >> 6) & 8190;
                    int i61111111119 = i52 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i61111111117) | (i61111111117 & 1879048192), i61111111118 | (458752 & i61111111119) | (3670016 & i61111111119) | (i61111111119 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str3 = str2;
                    eY5bX4 = eY5bX2;
                    jqavh7 = jqavh6;
                    j18 = j15;
                    j19 = j14;
                    iMpOqqn3 = iMpOqqn2;
                    zKBAd4 = zKBAd3;
                    vI3TfJlk4 = vI3TfJlk3;
                    j20 = j16;
                    lx1jI4 = lx1jI3;
                    jqavh8 = jqavh5;
                    j21 = j17;
                    i56 = i51;
                    z15 = z13;
                    i57 = i50;
                    map3 = map2;
                    function3 = function2;
                    zTkvew5 = zTkvew4;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i12 & 1) != 0) {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    } else {
                        if (i59 != 0) {
                            str2 = "";
                        }
                        if (i60 != 0) {
                            eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                        } else {
                            eY5bX3 = eY5bX2;
                        }
                        if (i61 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i19 != 0) {
                            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                        } else {
                            jOsx7Pl0E = j10;
                        }
                        if (i21 != 0) {
                            jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        }
                        if (i23 != 0) {
                            iMpOqqn2 = null;
                        } else {
                            iMpOqqn2 = iMpOqqn;
                        }
                        if (i25 != 0) {
                            zKBAd2 = null;
                        }
                        if (i27 != 0) {
                            vI3TfJlk2 = null;
                        } else {
                            vI3TfJlk2 = vI3TfJlk;
                        }
                        if (i29 != 0) {
                            jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a2 = j12;
                        }
                        if (i31 != 0) {
                            lx1jI2 = null;
                        } else {
                            lx1jI2 = lx1jI;
                        }
                        if (i33 != 0) {
                            jqavh4 = null;
                        } else {
                            jqavh4 = jqavh2;
                        }
                        if (i35 != 0) {
                            jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                        } else {
                            jEszJ2B0a3 = j13;
                        }
                        if (i38 != 0) {
                            iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                        }
                        if (i40 != 0) {
                            z12 = z11;
                        }
                        if (i42 != 0) {
                            i49 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i49 = i11;
                        }
                        if (i45 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        if (i47 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function2 = (Function1) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function2 = function1;
                        }
                        if ((i14 & 262144) != 0) {
                            i44 &= -234881025;
                            zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                        } else {
                            zTkvew4 = zTkvew3;
                        }
                        z13 = z12;
                        i50 = i49;
                        i51 = iEszJ2B0a;
                        j14 = jEszJ2B0a;
                        lx1jI3 = lx1jI2;
                        map2 = mapEmptyMap;
                        j15 = jOsx7Pl0E;
                        j16 = jEszJ2B0a2;
                        i52 = i44;
                        eY5bX2 = eY5bX3;
                        i53 = -1738717028;
                        vI3TfJlk3 = vI3TfJlk2;
                        zKBAd3 = zKBAd2;
                        jqavh5 = jqavh4;
                        j17 = jEszJ2B0a3;
                        jqavh6 = jqavh3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                    }
                    Locale locale115 = Locale.ROOT;
                    lowerCase = str2.toLowerCase(locale115);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    i54 = 0;
                    if (StringsKt.isBlank(lowerCase)) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    String lowerCase116 = text.toLowerCase(locale115);
                    Intrinsics.checkNotNullExpressionValue(lowerCase116, "toLowerCase(...)");
                    int iIndexOf$default115 = StringsKt.indexOf$default((CharSequence) lowerCase116, lowerCase, 0, false, 6, (Object) null);
                    int length115 = lowerCase.length() + iIndexOf$default115;
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    i55 = 0;
                    while (i54 < text.length()) {
                        cCharAt = text.charAt(i54);
                        int i611111111110 = i55 + 1;
                        if (z14) {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        } else {
                            mY3jR.zPJpxWz(String.valueOf(cCharAt));
                        }
                        i54++;
                        i55 = i611111111110;
                    }
                    int i611111111111 = i52 << 24;
                    int i611111111112 = (i52 >> 6) & 8190;
                    int i611111111113 = i52 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i611111111111) | (i611111111111 & 1879048192), i611111111112 | (458752 & i611111111113) | (3670016 & i611111111113) | (i611111111113 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str3 = str2;
                    eY5bX4 = eY5bX2;
                    jqavh7 = jqavh6;
                    j18 = j15;
                    j19 = j14;
                    iMpOqqn3 = iMpOqqn2;
                    zKBAd4 = zKBAd3;
                    vI3TfJlk4 = vI3TfJlk3;
                    j20 = j16;
                    lx1jI4 = lx1jI3;
                    jqavh8 = jqavh5;
                    j21 = j17;
                    i56 = i51;
                    z15 = z13;
                    i57 = i50;
                    map3 = map2;
                    function3 = function2;
                    zTkvew5 = zTkvew4;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.VVpVRy
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SFMiYa.ivfTYNl(text, str3, eY5bX4, jqavh7, j18, j19, iMpOqqn3, zKBAd4, vI3TfJlk4, j20, lx1jI4, jqavh8, j21, i56, z15, i57, map3, function3, zTkvew5, i12, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i36 |= 196608;
            i44 = i36;
            i45 = i14 & 65536;
            if (i45 != 0) {
                i44 |= 1572864;
            } else if ((i13 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(map)) {
                    i46 = 1048576;
                } else {
                    i46 = 524288;
                }
                i44 |= i46;
            }
            i47 = i14 & 131072;
            if (i47 != 0) {
                i44 |= 12582912;
            } else if ((i13 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i48 = 8388608;
                } else {
                    i48 = 4194304;
                }
                i44 |= i48;
            }
            if ((i13 & i18) != 0) {
                if ((i14 & 262144) == 0) {
                    i58 = 33554432;
                } else {
                    i58 = 33554432;
                }
                i44 |= i58;
            }
            if ((i17 & 306783379) != 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i12 & 1) != 0) {
                    if (i59 != 0) {
                        str2 = "";
                    }
                    if (i60 != 0) {
                        eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                    } else {
                        eY5bX3 = eY5bX2;
                    }
                    if (i61 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i19 != 0) {
                        jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                    } else {
                        jOsx7Pl0E = j10;
                    }
                    if (i21 != 0) {
                        jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    }
                    if (i23 != 0) {
                        iMpOqqn2 = null;
                    } else {
                        iMpOqqn2 = iMpOqqn;
                    }
                    if (i25 != 0) {
                        zKBAd2 = null;
                    }
                    if (i27 != 0) {
                        vI3TfJlk2 = null;
                    } else {
                        vI3TfJlk2 = vI3TfJlk;
                    }
                    if (i29 != 0) {
                        jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a2 = j12;
                    }
                    if (i31 != 0) {
                        lx1jI2 = null;
                    } else {
                        lx1jI2 = lx1jI;
                    }
                    if (i33 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i35 != 0) {
                        jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a3 = j13;
                    }
                    if (i38 != 0) {
                        iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i40 != 0) {
                        z12 = z11;
                    }
                    if (i42 != 0) {
                        i49 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i49 = i11;
                    }
                    if (i45 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i47 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    if ((i14 & 262144) != 0) {
                        i44 &= -234881025;
                        zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    z13 = z12;
                    i50 = i49;
                    i51 = iEszJ2B0a;
                    j14 = jEszJ2B0a;
                    lx1jI3 = lx1jI2;
                    map2 = mapEmptyMap;
                    j15 = jOsx7Pl0E;
                    j16 = jEszJ2B0a2;
                    i52 = i44;
                    eY5bX2 = eY5bX3;
                    i53 = -1738717028;
                    vI3TfJlk3 = vI3TfJlk2;
                    zKBAd3 = zKBAd2;
                    jqavh5 = jqavh4;
                    j17 = jEszJ2B0a3;
                    jqavh6 = jqavh3;
                } else {
                    if (i59 != 0) {
                        str2 = "";
                    }
                    if (i60 != 0) {
                        eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                    } else {
                        eY5bX3 = eY5bX2;
                    }
                    if (i61 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i19 != 0) {
                        jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                    } else {
                        jOsx7Pl0E = j10;
                    }
                    if (i21 != 0) {
                        jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    }
                    if (i23 != 0) {
                        iMpOqqn2 = null;
                    } else {
                        iMpOqqn2 = iMpOqqn;
                    }
                    if (i25 != 0) {
                        zKBAd2 = null;
                    }
                    if (i27 != 0) {
                        vI3TfJlk2 = null;
                    } else {
                        vI3TfJlk2 = vI3TfJlk;
                    }
                    if (i29 != 0) {
                        jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a2 = j12;
                    }
                    if (i31 != 0) {
                        lx1jI2 = null;
                    } else {
                        lx1jI2 = lx1jI;
                    }
                    if (i33 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i35 != 0) {
                        jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a3 = j13;
                    }
                    if (i38 != 0) {
                        iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i40 != 0) {
                        z12 = z11;
                    }
                    if (i42 != 0) {
                        i49 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i49 = i11;
                    }
                    if (i45 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i47 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    if ((i14 & 262144) != 0) {
                        i44 &= -234881025;
                        zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    z13 = z12;
                    i50 = i49;
                    i51 = iEszJ2B0a;
                    j14 = jEszJ2B0a;
                    lx1jI3 = lx1jI2;
                    map2 = mapEmptyMap;
                    j15 = jOsx7Pl0E;
                    j16 = jEszJ2B0a2;
                    i52 = i44;
                    eY5bX2 = eY5bX3;
                    i53 = -1738717028;
                    vI3TfJlk3 = vI3TfJlk2;
                    zKBAd3 = zKBAd2;
                    jqavh5 = jqavh4;
                    j17 = jEszJ2B0a3;
                    jqavh6 = jqavh3;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                }
                Locale locale116 = Locale.ROOT;
                lowerCase = str2.toLowerCase(locale116);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                i54 = 0;
                if (StringsKt.isBlank(lowerCase)) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                String lowerCase117 = text.toLowerCase(locale116);
                Intrinsics.checkNotNullExpressionValue(lowerCase117, "toLowerCase(...)");
                int iIndexOf$default116 = StringsKt.indexOf$default((CharSequence) lowerCase117, lowerCase, 0, false, 6, (Object) null);
                int length116 = lowerCase.length() + iIndexOf$default116;
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                i55 = 0;
                while (i54 < text.length()) {
                    cCharAt = text.charAt(i54);
                    int i611111111114 = i55 + 1;
                    if (z14) {
                        mY3jR.zPJpxWz(String.valueOf(cCharAt));
                    } else {
                        mY3jR.zPJpxWz(String.valueOf(cCharAt));
                    }
                    i54++;
                    i55 = i611111111114;
                }
                int i611111111115 = i52 << 24;
                int i611111111116 = (i52 >> 6) & 8190;
                int i611111111117 = i52 >> 3;
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i611111111115) | (i611111111115 & 1879048192), i611111111116 | (458752 & i611111111117) | (3670016 & i611111111117) | (i611111111117 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str3 = str2;
                eY5bX4 = eY5bX2;
                jqavh7 = jqavh6;
                j18 = j15;
                j19 = j14;
                iMpOqqn3 = iMpOqqn2;
                zKBAd4 = zKBAd3;
                vI3TfJlk4 = vI3TfJlk3;
                j20 = j16;
                lx1jI4 = lx1jI3;
                jqavh8 = jqavh5;
                j21 = j17;
                i56 = i51;
                z15 = z13;
                i57 = i50;
                map3 = map2;
                function3 = function2;
                zTkvew5 = zTkvew4;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i12 & 1) != 0) {
                    if (i59 != 0) {
                        str2 = "";
                    }
                    if (i60 != 0) {
                        eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                    } else {
                        eY5bX3 = eY5bX2;
                    }
                    if (i61 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i19 != 0) {
                        jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                    } else {
                        jOsx7Pl0E = j10;
                    }
                    if (i21 != 0) {
                        jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    }
                    if (i23 != 0) {
                        iMpOqqn2 = null;
                    } else {
                        iMpOqqn2 = iMpOqqn;
                    }
                    if (i25 != 0) {
                        zKBAd2 = null;
                    }
                    if (i27 != 0) {
                        vI3TfJlk2 = null;
                    } else {
                        vI3TfJlk2 = vI3TfJlk;
                    }
                    if (i29 != 0) {
                        jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a2 = j12;
                    }
                    if (i31 != 0) {
                        lx1jI2 = null;
                    } else {
                        lx1jI2 = lx1jI;
                    }
                    if (i33 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i35 != 0) {
                        jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a3 = j13;
                    }
                    if (i38 != 0) {
                        iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i40 != 0) {
                        z12 = z11;
                    }
                    if (i42 != 0) {
                        i49 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i49 = i11;
                    }
                    if (i45 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i47 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    if ((i14 & 262144) != 0) {
                        i44 &= -234881025;
                        zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    z13 = z12;
                    i50 = i49;
                    i51 = iEszJ2B0a;
                    j14 = jEszJ2B0a;
                    lx1jI3 = lx1jI2;
                    map2 = mapEmptyMap;
                    j15 = jOsx7Pl0E;
                    j16 = jEszJ2B0a2;
                    i52 = i44;
                    eY5bX2 = eY5bX3;
                    i53 = -1738717028;
                    vI3TfJlk3 = vI3TfJlk2;
                    zKBAd3 = zKBAd2;
                    jqavh5 = jqavh4;
                    j17 = jEszJ2B0a3;
                    jqavh6 = jqavh3;
                } else {
                    if (i59 != 0) {
                        str2 = "";
                    }
                    if (i60 != 0) {
                        eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                    } else {
                        eY5bX3 = eY5bX2;
                    }
                    if (i61 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i19 != 0) {
                        jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                    } else {
                        jOsx7Pl0E = j10;
                    }
                    if (i21 != 0) {
                        jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    }
                    if (i23 != 0) {
                        iMpOqqn2 = null;
                    } else {
                        iMpOqqn2 = iMpOqqn;
                    }
                    if (i25 != 0) {
                        zKBAd2 = null;
                    }
                    if (i27 != 0) {
                        vI3TfJlk2 = null;
                    } else {
                        vI3TfJlk2 = vI3TfJlk;
                    }
                    if (i29 != 0) {
                        jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a2 = j12;
                    }
                    if (i31 != 0) {
                        lx1jI2 = null;
                    } else {
                        lx1jI2 = lx1jI;
                    }
                    if (i33 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i35 != 0) {
                        jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a3 = j13;
                    }
                    if (i38 != 0) {
                        iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i40 != 0) {
                        z12 = z11;
                    }
                    if (i42 != 0) {
                        i49 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i49 = i11;
                    }
                    if (i45 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i47 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    if ((i14 & 262144) != 0) {
                        i44 &= -234881025;
                        zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    z13 = z12;
                    i50 = i49;
                    i51 = iEszJ2B0a;
                    j14 = jEszJ2B0a;
                    lx1jI3 = lx1jI2;
                    map2 = mapEmptyMap;
                    j15 = jOsx7Pl0E;
                    j16 = jEszJ2B0a2;
                    i52 = i44;
                    eY5bX2 = eY5bX3;
                    i53 = -1738717028;
                    vI3TfJlk3 = vI3TfJlk2;
                    zKBAd3 = zKBAd2;
                    jqavh5 = jqavh4;
                    j17 = jEszJ2B0a3;
                    jqavh6 = jqavh3;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                }
                Locale locale117 = Locale.ROOT;
                lowerCase = str2.toLowerCase(locale117);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                i54 = 0;
                if (StringsKt.isBlank(lowerCase)) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                String lowerCase118 = text.toLowerCase(locale117);
                Intrinsics.checkNotNullExpressionValue(lowerCase118, "toLowerCase(...)");
                int iIndexOf$default117 = StringsKt.indexOf$default((CharSequence) lowerCase118, lowerCase, 0, false, 6, (Object) null);
                int length117 = lowerCase.length() + iIndexOf$default117;
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                i55 = 0;
                while (i54 < text.length()) {
                    cCharAt = text.charAt(i54);
                    int i611111111118 = i55 + 1;
                    if (z14) {
                        mY3jR.zPJpxWz(String.valueOf(cCharAt));
                    } else {
                        mY3jR.zPJpxWz(String.valueOf(cCharAt));
                    }
                    i54++;
                    i55 = i611111111118;
                }
                int i611111111119 = i52 << 24;
                int i6111111111110 = (i52 >> 6) & 8190;
                int i6111111111111 = i52 >> 3;
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i611111111119) | (i611111111119 & 1879048192), i6111111111110 | (458752 & i6111111111111) | (3670016 & i6111111111111) | (i6111111111111 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str3 = str2;
                eY5bX4 = eY5bX2;
                jqavh7 = jqavh6;
                j18 = j15;
                j19 = j14;
                iMpOqqn3 = iMpOqqn2;
                zKBAd4 = zKBAd3;
                vI3TfJlk4 = vI3TfJlk3;
                j20 = j16;
                lx1jI4 = lx1jI3;
                jqavh8 = jqavh5;
                j21 = j17;
                i56 = i51;
                z15 = z13;
                i57 = i50;
                map3 = map2;
                function3 = function2;
                zTkvew5 = zTkvew4;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.VVpVRy
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SFMiYa.ivfTYNl(text, str3, eY5bX4, jqavh7, j18, j19, iMpOqqn3, zKBAd4, vI3TfJlk4, j20, lx1jI4, jqavh8, j21, i56, z15, i57, map3, function3, zTkvew5, i12, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i36 |= 24576;
        z12 = z10;
        i42 = i14 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
        if (i42 != 0) {
            if ((i13 & 196608) == 0) {
                int i6125 = i36;
                if (sFMiYaMK94T.n84TFkA9(i11)) {
                    i43 = 131072;
                } else {
                    i43 = 65536;
                }
                i44 = i6125 | i43;
            }
            i45 = i14 & 65536;
            if (i45 != 0) {
                i44 |= 1572864;
            } else if ((i13 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(map)) {
                    i46 = 1048576;
                } else {
                    i46 = 524288;
                }
                i44 |= i46;
            }
            i47 = i14 & 131072;
            if (i47 != 0) {
                i44 |= 12582912;
            } else if ((i13 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i48 = 8388608;
                } else {
                    i48 = 4194304;
                }
                i44 |= i48;
            }
            if ((i13 & i18) != 0) {
                if ((i14 & 262144) == 0) {
                    i58 = 33554432;
                } else {
                    i58 = 33554432;
                }
                i44 |= i58;
            }
            if ((i17 & 306783379) != 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i12 & 1) != 0) {
                    if (i59 != 0) {
                        str2 = "";
                    }
                    if (i60 != 0) {
                        eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                    } else {
                        eY5bX3 = eY5bX2;
                    }
                    if (i61 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i19 != 0) {
                        jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                    } else {
                        jOsx7Pl0E = j10;
                    }
                    if (i21 != 0) {
                        jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    }
                    if (i23 != 0) {
                        iMpOqqn2 = null;
                    } else {
                        iMpOqqn2 = iMpOqqn;
                    }
                    if (i25 != 0) {
                        zKBAd2 = null;
                    }
                    if (i27 != 0) {
                        vI3TfJlk2 = null;
                    } else {
                        vI3TfJlk2 = vI3TfJlk;
                    }
                    if (i29 != 0) {
                        jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a2 = j12;
                    }
                    if (i31 != 0) {
                        lx1jI2 = null;
                    } else {
                        lx1jI2 = lx1jI;
                    }
                    if (i33 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i35 != 0) {
                        jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a3 = j13;
                    }
                    if (i38 != 0) {
                        iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i40 != 0) {
                        z12 = z11;
                    }
                    if (i42 != 0) {
                        i49 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i49 = i11;
                    }
                    if (i45 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i47 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    if ((i14 & 262144) != 0) {
                        i44 &= -234881025;
                        zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    z13 = z12;
                    i50 = i49;
                    i51 = iEszJ2B0a;
                    j14 = jEszJ2B0a;
                    lx1jI3 = lx1jI2;
                    map2 = mapEmptyMap;
                    j15 = jOsx7Pl0E;
                    j16 = jEszJ2B0a2;
                    i52 = i44;
                    eY5bX2 = eY5bX3;
                    i53 = -1738717028;
                    vI3TfJlk3 = vI3TfJlk2;
                    zKBAd3 = zKBAd2;
                    jqavh5 = jqavh4;
                    j17 = jEszJ2B0a3;
                    jqavh6 = jqavh3;
                } else {
                    if (i59 != 0) {
                        str2 = "";
                    }
                    if (i60 != 0) {
                        eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                    } else {
                        eY5bX3 = eY5bX2;
                    }
                    if (i61 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i19 != 0) {
                        jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                    } else {
                        jOsx7Pl0E = j10;
                    }
                    if (i21 != 0) {
                        jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    }
                    if (i23 != 0) {
                        iMpOqqn2 = null;
                    } else {
                        iMpOqqn2 = iMpOqqn;
                    }
                    if (i25 != 0) {
                        zKBAd2 = null;
                    }
                    if (i27 != 0) {
                        vI3TfJlk2 = null;
                    } else {
                        vI3TfJlk2 = vI3TfJlk;
                    }
                    if (i29 != 0) {
                        jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a2 = j12;
                    }
                    if (i31 != 0) {
                        lx1jI2 = null;
                    } else {
                        lx1jI2 = lx1jI;
                    }
                    if (i33 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i35 != 0) {
                        jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a3 = j13;
                    }
                    if (i38 != 0) {
                        iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i40 != 0) {
                        z12 = z11;
                    }
                    if (i42 != 0) {
                        i49 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i49 = i11;
                    }
                    if (i45 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i47 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    if ((i14 & 262144) != 0) {
                        i44 &= -234881025;
                        zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    z13 = z12;
                    i50 = i49;
                    i51 = iEszJ2B0a;
                    j14 = jEszJ2B0a;
                    lx1jI3 = lx1jI2;
                    map2 = mapEmptyMap;
                    j15 = jOsx7Pl0E;
                    j16 = jEszJ2B0a2;
                    i52 = i44;
                    eY5bX2 = eY5bX3;
                    i53 = -1738717028;
                    vI3TfJlk3 = vI3TfJlk2;
                    zKBAd3 = zKBAd2;
                    jqavh5 = jqavh4;
                    j17 = jEszJ2B0a3;
                    jqavh6 = jqavh3;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                }
                Locale locale118 = Locale.ROOT;
                lowerCase = str2.toLowerCase(locale118);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                i54 = 0;
                if (StringsKt.isBlank(lowerCase)) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                String lowerCase119 = text.toLowerCase(locale118);
                Intrinsics.checkNotNullExpressionValue(lowerCase119, "toLowerCase(...)");
                int iIndexOf$default118 = StringsKt.indexOf$default((CharSequence) lowerCase119, lowerCase, 0, false, 6, (Object) null);
                int length118 = lowerCase.length() + iIndexOf$default118;
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                i55 = 0;
                while (i54 < text.length()) {
                    cCharAt = text.charAt(i54);
                    int i6111111111112 = i55 + 1;
                    if (z14) {
                        mY3jR.zPJpxWz(String.valueOf(cCharAt));
                    } else {
                        mY3jR.zPJpxWz(String.valueOf(cCharAt));
                    }
                    i54++;
                    i55 = i6111111111112;
                }
                int i6111111111113 = i52 << 24;
                int i6111111111114 = (i52 >> 6) & 8190;
                int i6111111111115 = i52 >> 3;
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i6111111111113) | (i6111111111113 & 1879048192), i6111111111114 | (458752 & i6111111111115) | (3670016 & i6111111111115) | (i6111111111115 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str3 = str2;
                eY5bX4 = eY5bX2;
                jqavh7 = jqavh6;
                j18 = j15;
                j19 = j14;
                iMpOqqn3 = iMpOqqn2;
                zKBAd4 = zKBAd3;
                vI3TfJlk4 = vI3TfJlk3;
                j20 = j16;
                lx1jI4 = lx1jI3;
                jqavh8 = jqavh5;
                j21 = j17;
                i56 = i51;
                z15 = z13;
                i57 = i50;
                map3 = map2;
                function3 = function2;
                zTkvew5 = zTkvew4;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i12 & 1) != 0) {
                    if (i59 != 0) {
                        str2 = "";
                    }
                    if (i60 != 0) {
                        eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                    } else {
                        eY5bX3 = eY5bX2;
                    }
                    if (i61 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i19 != 0) {
                        jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                    } else {
                        jOsx7Pl0E = j10;
                    }
                    if (i21 != 0) {
                        jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    }
                    if (i23 != 0) {
                        iMpOqqn2 = null;
                    } else {
                        iMpOqqn2 = iMpOqqn;
                    }
                    if (i25 != 0) {
                        zKBAd2 = null;
                    }
                    if (i27 != 0) {
                        vI3TfJlk2 = null;
                    } else {
                        vI3TfJlk2 = vI3TfJlk;
                    }
                    if (i29 != 0) {
                        jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a2 = j12;
                    }
                    if (i31 != 0) {
                        lx1jI2 = null;
                    } else {
                        lx1jI2 = lx1jI;
                    }
                    if (i33 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i35 != 0) {
                        jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a3 = j13;
                    }
                    if (i38 != 0) {
                        iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i40 != 0) {
                        z12 = z11;
                    }
                    if (i42 != 0) {
                        i49 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i49 = i11;
                    }
                    if (i45 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i47 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    if ((i14 & 262144) != 0) {
                        i44 &= -234881025;
                        zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    z13 = z12;
                    i50 = i49;
                    i51 = iEszJ2B0a;
                    j14 = jEszJ2B0a;
                    lx1jI3 = lx1jI2;
                    map2 = mapEmptyMap;
                    j15 = jOsx7Pl0E;
                    j16 = jEszJ2B0a2;
                    i52 = i44;
                    eY5bX2 = eY5bX3;
                    i53 = -1738717028;
                    vI3TfJlk3 = vI3TfJlk2;
                    zKBAd3 = zKBAd2;
                    jqavh5 = jqavh4;
                    j17 = jEszJ2B0a3;
                    jqavh6 = jqavh3;
                } else {
                    if (i59 != 0) {
                        str2 = "";
                    }
                    if (i60 != 0) {
                        eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                    } else {
                        eY5bX3 = eY5bX2;
                    }
                    if (i61 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i19 != 0) {
                        jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                    } else {
                        jOsx7Pl0E = j10;
                    }
                    if (i21 != 0) {
                        jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    }
                    if (i23 != 0) {
                        iMpOqqn2 = null;
                    } else {
                        iMpOqqn2 = iMpOqqn;
                    }
                    if (i25 != 0) {
                        zKBAd2 = null;
                    }
                    if (i27 != 0) {
                        vI3TfJlk2 = null;
                    } else {
                        vI3TfJlk2 = vI3TfJlk;
                    }
                    if (i29 != 0) {
                        jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a2 = j12;
                    }
                    if (i31 != 0) {
                        lx1jI2 = null;
                    } else {
                        lx1jI2 = lx1jI;
                    }
                    if (i33 != 0) {
                        jqavh4 = null;
                    } else {
                        jqavh4 = jqavh2;
                    }
                    if (i35 != 0) {
                        jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                    } else {
                        jEszJ2B0a3 = j13;
                    }
                    if (i38 != 0) {
                        iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i40 != 0) {
                        z12 = z11;
                    }
                    if (i42 != 0) {
                        i49 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i49 = i11;
                    }
                    if (i45 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    if (i47 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function2 = (Function1) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    if ((i14 & 262144) != 0) {
                        i44 &= -234881025;
                        zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                    } else {
                        zTkvew4 = zTkvew3;
                    }
                    z13 = z12;
                    i50 = i49;
                    i51 = iEszJ2B0a;
                    j14 = jEszJ2B0a;
                    lx1jI3 = lx1jI2;
                    map2 = mapEmptyMap;
                    j15 = jOsx7Pl0E;
                    j16 = jEszJ2B0a2;
                    i52 = i44;
                    eY5bX2 = eY5bX3;
                    i53 = -1738717028;
                    vI3TfJlk3 = vI3TfJlk2;
                    zKBAd3 = zKBAd2;
                    jqavh5 = jqavh4;
                    j17 = jEszJ2B0a3;
                    jqavh6 = jqavh3;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
                }
                Locale locale119 = Locale.ROOT;
                lowerCase = str2.toLowerCase(locale119);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                i54 = 0;
                if (StringsKt.isBlank(lowerCase)) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                String lowerCase1110 = text.toLowerCase(locale119);
                Intrinsics.checkNotNullExpressionValue(lowerCase1110, "toLowerCase(...)");
                int iIndexOf$default119 = StringsKt.indexOf$default((CharSequence) lowerCase1110, lowerCase, 0, false, 6, (Object) null);
                int length119 = lowerCase.length() + iIndexOf$default119;
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                i55 = 0;
                while (i54 < text.length()) {
                    cCharAt = text.charAt(i54);
                    int i6111111111116 = i55 + 1;
                    if (z14) {
                        mY3jR.zPJpxWz(String.valueOf(cCharAt));
                    } else {
                        mY3jR.zPJpxWz(String.valueOf(cCharAt));
                    }
                    i54++;
                    i55 = i6111111111116;
                }
                int i6111111111117 = i52 << 24;
                int i6111111111118 = (i52 >> 6) & 8190;
                int i6111111111119 = i52 >> 3;
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i6111111111117) | (i6111111111117 & 1879048192), i6111111111118 | (458752 & i6111111111119) | (3670016 & i6111111111119) | (i6111111111119 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str3 = str2;
                eY5bX4 = eY5bX2;
                jqavh7 = jqavh6;
                j18 = j15;
                j19 = j14;
                iMpOqqn3 = iMpOqqn2;
                zKBAd4 = zKBAd3;
                vI3TfJlk4 = vI3TfJlk3;
                j20 = j16;
                lx1jI4 = lx1jI3;
                jqavh8 = jqavh5;
                j21 = j17;
                i56 = i51;
                z15 = z13;
                i57 = i50;
                map3 = map2;
                function3 = function2;
                zTkvew5 = zTkvew4;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.VVpVRy
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SFMiYa.ivfTYNl(text, str3, eY5bX4, jqavh7, j18, j19, iMpOqqn3, zKBAd4, vI3TfJlk4, j20, lx1jI4, jqavh8, j21, i56, z15, i57, map3, function3, zTkvew5, i12, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i36 |= 196608;
        i44 = i36;
        i45 = i14 & 65536;
        if (i45 != 0) {
            i44 |= 1572864;
        } else if ((i13 & 1572864) == 0) {
            if (sFMiYaMK94T.aNB31q(map)) {
                i46 = 1048576;
            } else {
                i46 = 524288;
            }
            i44 |= i46;
        }
        i47 = i14 & 131072;
        if (i47 != 0) {
            i44 |= 12582912;
        } else if ((i13 & 12582912) == 0) {
            if (sFMiYaMK94T.aNB31q(function1)) {
                i48 = 8388608;
            } else {
                i48 = 4194304;
            }
            i44 |= i48;
        }
        if ((i13 & i18) != 0) {
            if ((i14 & 262144) == 0) {
                i58 = 33554432;
            } else {
                i58 = 33554432;
            }
            i44 |= i58;
        }
        if ((i17 & 306783379) != 306783378) {
            sFMiYaMK94T.fIz14cTt();
            if ((i12 & 1) != 0) {
                if (i59 != 0) {
                    str2 = "";
                }
                if (i60 != 0) {
                    eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                } else {
                    eY5bX3 = eY5bX2;
                }
                if (i61 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i19 != 0) {
                    jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                } else {
                    jOsx7Pl0E = j10;
                }
                if (i21 != 0) {
                    jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                }
                if (i23 != 0) {
                    iMpOqqn2 = null;
                } else {
                    iMpOqqn2 = iMpOqqn;
                }
                if (i25 != 0) {
                    zKBAd2 = null;
                }
                if (i27 != 0) {
                    vI3TfJlk2 = null;
                } else {
                    vI3TfJlk2 = vI3TfJlk;
                }
                if (i29 != 0) {
                    jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                } else {
                    jEszJ2B0a2 = j12;
                }
                if (i31 != 0) {
                    lx1jI2 = null;
                } else {
                    lx1jI2 = lx1jI;
                }
                if (i33 != 0) {
                    jqavh4 = null;
                } else {
                    jqavh4 = jqavh2;
                }
                if (i35 != 0) {
                    jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                } else {
                    jEszJ2B0a3 = j13;
                }
                if (i38 != 0) {
                    iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                }
                if (i40 != 0) {
                    z12 = z11;
                }
                if (i42 != 0) {
                    i49 = IntCompanionObject.MAX_VALUE;
                } else {
                    i49 = i11;
                }
                if (i45 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    mapEmptyMap = map;
                }
                if (i47 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function2 = (Function1) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function2 = function1;
                }
                if ((i14 & 262144) != 0) {
                    i44 &= -234881025;
                    zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                } else {
                    zTkvew4 = zTkvew3;
                }
                z13 = z12;
                i50 = i49;
                i51 = iEszJ2B0a;
                j14 = jEszJ2B0a;
                lx1jI3 = lx1jI2;
                map2 = mapEmptyMap;
                j15 = jOsx7Pl0E;
                j16 = jEszJ2B0a2;
                i52 = i44;
                eY5bX2 = eY5bX3;
                i53 = -1738717028;
                vI3TfJlk3 = vI3TfJlk2;
                zKBAd3 = zKBAd2;
                jqavh5 = jqavh4;
                j17 = jEszJ2B0a3;
                jqavh6 = jqavh3;
            } else {
                if (i59 != 0) {
                    str2 = "";
                }
                if (i60 != 0) {
                    eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                } else {
                    eY5bX3 = eY5bX2;
                }
                if (i61 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i19 != 0) {
                    jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                } else {
                    jOsx7Pl0E = j10;
                }
                if (i21 != 0) {
                    jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                }
                if (i23 != 0) {
                    iMpOqqn2 = null;
                } else {
                    iMpOqqn2 = iMpOqqn;
                }
                if (i25 != 0) {
                    zKBAd2 = null;
                }
                if (i27 != 0) {
                    vI3TfJlk2 = null;
                } else {
                    vI3TfJlk2 = vI3TfJlk;
                }
                if (i29 != 0) {
                    jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                } else {
                    jEszJ2B0a2 = j12;
                }
                if (i31 != 0) {
                    lx1jI2 = null;
                } else {
                    lx1jI2 = lx1jI;
                }
                if (i33 != 0) {
                    jqavh4 = null;
                } else {
                    jqavh4 = jqavh2;
                }
                if (i35 != 0) {
                    jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                } else {
                    jEszJ2B0a3 = j13;
                }
                if (i38 != 0) {
                    iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                }
                if (i40 != 0) {
                    z12 = z11;
                }
                if (i42 != 0) {
                    i49 = IntCompanionObject.MAX_VALUE;
                } else {
                    i49 = i11;
                }
                if (i45 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    mapEmptyMap = map;
                }
                if (i47 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function2 = (Function1) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function2 = function1;
                }
                if ((i14 & 262144) != 0) {
                    i44 &= -234881025;
                    zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                } else {
                    zTkvew4 = zTkvew3;
                }
                z13 = z12;
                i50 = i49;
                i51 = iEszJ2B0a;
                j14 = jEszJ2B0a;
                lx1jI3 = lx1jI2;
                map2 = mapEmptyMap;
                j15 = jOsx7Pl0E;
                j16 = jEszJ2B0a2;
                i52 = i44;
                eY5bX2 = eY5bX3;
                i53 = -1738717028;
                vI3TfJlk3 = vI3TfJlk2;
                zKBAd3 = zKBAd2;
                jqavh5 = jqavh4;
                j17 = jEszJ2B0a3;
                jqavh6 = jqavh3;
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
            }
            Locale locale1110 = Locale.ROOT;
            lowerCase = str2.toLowerCase(locale1110);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            i54 = 0;
            if (StringsKt.isBlank(lowerCase)) {
                z14 = false;
            } else {
                z14 = false;
            }
            String lowerCase1111 = text.toLowerCase(locale1110);
            Intrinsics.checkNotNullExpressionValue(lowerCase1111, "toLowerCase(...)");
            int iIndexOf$default1110 = StringsKt.indexOf$default((CharSequence) lowerCase1111, lowerCase, 0, false, 6, (Object) null);
            int length1110 = lowerCase.length() + iIndexOf$default1110;
            mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
            i55 = 0;
            while (i54 < text.length()) {
                cCharAt = text.charAt(i54);
                int i61111111111110 = i55 + 1;
                if (z14) {
                    mY3jR.zPJpxWz(String.valueOf(cCharAt));
                } else {
                    mY3jR.zPJpxWz(String.valueOf(cCharAt));
                }
                i54++;
                i55 = i61111111111110;
            }
            int i61111111111111 = i52 << 24;
            int i61111111111112 = (i52 >> 6) & 8190;
            int i61111111111113 = i52 >> 3;
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i61111111111111) | (i61111111111111 & 1879048192), i61111111111112 | (458752 & i61111111111113) | (3670016 & i61111111111113) | (i61111111111113 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str3 = str2;
            eY5bX4 = eY5bX2;
            jqavh7 = jqavh6;
            j18 = j15;
            j19 = j14;
            iMpOqqn3 = iMpOqqn2;
            zKBAd4 = zKBAd3;
            vI3TfJlk4 = vI3TfJlk3;
            j20 = j16;
            lx1jI4 = lx1jI3;
            jqavh8 = jqavh5;
            j21 = j17;
            i56 = i51;
            z15 = z13;
            i57 = i50;
            map3 = map2;
            function3 = function2;
            zTkvew5 = zTkvew4;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i12 & 1) != 0) {
                if (i59 != 0) {
                    str2 = "";
                }
                if (i60 != 0) {
                    eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                } else {
                    eY5bX3 = eY5bX2;
                }
                if (i61 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i19 != 0) {
                    jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                } else {
                    jOsx7Pl0E = j10;
                }
                if (i21 != 0) {
                    jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                }
                if (i23 != 0) {
                    iMpOqqn2 = null;
                } else {
                    iMpOqqn2 = iMpOqqn;
                }
                if (i25 != 0) {
                    zKBAd2 = null;
                }
                if (i27 != 0) {
                    vI3TfJlk2 = null;
                } else {
                    vI3TfJlk2 = vI3TfJlk;
                }
                if (i29 != 0) {
                    jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                } else {
                    jEszJ2B0a2 = j12;
                }
                if (i31 != 0) {
                    lx1jI2 = null;
                } else {
                    lx1jI2 = lx1jI;
                }
                if (i33 != 0) {
                    jqavh4 = null;
                } else {
                    jqavh4 = jqavh2;
                }
                if (i35 != 0) {
                    jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                } else {
                    jEszJ2B0a3 = j13;
                }
                if (i38 != 0) {
                    iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                }
                if (i40 != 0) {
                    z12 = z11;
                }
                if (i42 != 0) {
                    i49 = IntCompanionObject.MAX_VALUE;
                } else {
                    i49 = i11;
                }
                if (i45 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    mapEmptyMap = map;
                }
                if (i47 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function2 = (Function1) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function2 = function1;
                }
                if ((i14 & 262144) != 0) {
                    i44 &= -234881025;
                    zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                } else {
                    zTkvew4 = zTkvew3;
                }
                z13 = z12;
                i50 = i49;
                i51 = iEszJ2B0a;
                j14 = jEszJ2B0a;
                lx1jI3 = lx1jI2;
                map2 = mapEmptyMap;
                j15 = jOsx7Pl0E;
                j16 = jEszJ2B0a2;
                i52 = i44;
                eY5bX2 = eY5bX3;
                i53 = -1738717028;
                vI3TfJlk3 = vI3TfJlk2;
                zKBAd3 = zKBAd2;
                jqavh5 = jqavh4;
                j17 = jEszJ2B0a3;
                jqavh6 = jqavh3;
            } else {
                if (i59 != 0) {
                    str2 = "";
                }
                if (i60 != 0) {
                    eY5bX3 = new androidx.compose.ui.text.EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
                } else {
                    eY5bX3 = eY5bX2;
                }
                if (i61 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i19 != 0) {
                    jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                } else {
                    jOsx7Pl0E = j10;
                }
                if (i21 != 0) {
                    jEszJ2B0a = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                }
                if (i23 != 0) {
                    iMpOqqn2 = null;
                } else {
                    iMpOqqn2 = iMpOqqn;
                }
                if (i25 != 0) {
                    zKBAd2 = null;
                }
                if (i27 != 0) {
                    vI3TfJlk2 = null;
                } else {
                    vI3TfJlk2 = vI3TfJlk;
                }
                if (i29 != 0) {
                    jEszJ2B0a2 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                } else {
                    jEszJ2B0a2 = j12;
                }
                if (i31 != 0) {
                    lx1jI2 = null;
                } else {
                    lx1jI2 = lx1jI;
                }
                if (i33 != 0) {
                    jqavh4 = null;
                } else {
                    jqavh4 = jqavh2;
                }
                if (i35 != 0) {
                    jEszJ2B0a3 = fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
                } else {
                    jEszJ2B0a3 = j13;
                }
                if (i38 != 0) {
                    iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                }
                if (i40 != 0) {
                    z12 = z11;
                }
                if (i42 != 0) {
                    i49 = IntCompanionObject.MAX_VALUE;
                } else {
                    i49 = i11;
                }
                if (i45 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    mapEmptyMap = map;
                }
                if (i47 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.Bv3FS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SFMiYa.zDWsfFRp((androidx.compose.ui.text.QLaNltKD) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function2 = (Function1) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function2 = function1;
                }
                if ((i14 & 262144) != 0) {
                    i44 &= -234881025;
                    zTkvew4 = (androidx.compose.ui.text.ZTkvew3) sFMiYaMK94T.gA0EO(HTDmd.ivfTYNl());
                } else {
                    zTkvew4 = zTkvew3;
                }
                z13 = z12;
                i50 = i49;
                i51 = iEszJ2B0a;
                j14 = jEszJ2B0a;
                lx1jI3 = lx1jI2;
                map2 = mapEmptyMap;
                j15 = jOsx7Pl0E;
                j16 = jEszJ2B0a2;
                i52 = i44;
                eY5bX2 = eY5bX3;
                i53 = -1738717028;
                vI3TfJlk3 = vI3TfJlk2;
                zKBAd3 = zKBAd2;
                jqavh5 = jqavh4;
                j17 = jEszJ2B0a3;
                jqavh6 = jqavh3;
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(i53, i17, i52, "com.paytm.android.chat.ui.components.common.HighlightedText (HighlightedText.kt:47)");
            }
            Locale locale1111 = Locale.ROOT;
            lowerCase = str2.toLowerCase(locale1111);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            i54 = 0;
            if (StringsKt.isBlank(lowerCase)) {
                z14 = false;
            } else {
                z14 = false;
            }
            String lowerCase1112 = text.toLowerCase(locale1111);
            Intrinsics.checkNotNullExpressionValue(lowerCase1112, "toLowerCase(...)");
            int iIndexOf$default1111 = StringsKt.indexOf$default((CharSequence) lowerCase1112, lowerCase, 0, false, 6, (Object) null);
            int length1111 = lowerCase.length() + iIndexOf$default1111;
            mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
            i55 = 0;
            while (i54 < text.length()) {
                cCharAt = text.charAt(i54);
                int i61111111111114 = i55 + 1;
                if (z14) {
                    mY3jR.zPJpxWz(String.valueOf(cCharAt));
                } else {
                    mY3jR.zPJpxWz(String.valueOf(cCharAt));
                }
                i54++;
                i55 = i61111111111114;
            }
            int i61111111111115 = i52 << 24;
            int i61111111111116 = (i52 >> 6) & 8190;
            int i61111111111117 = i52 >> 3;
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.eLbhX59K(mY3jR.rJCQt16(), jqavh6, j15, j14, iMpOqqn2, zKBAd3, vI3TfJlk3, j16, lx1jI3, jqavh5, j17, i51, z13, i50, 0, map2, function2, zTkvew4, sFMiYa2, ((i17 >> 6) & 33554416) | (234881024 & i61111111111115) | (i61111111111115 & 1879048192), i61111111111116 | (458752 & i61111111111117) | (3670016 & i61111111111117) | (i61111111111117 & 29360128), p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str3 = str2;
            eY5bX4 = eY5bX2;
            jqavh7 = jqavh6;
            j18 = j15;
            j19 = j14;
            iMpOqqn3 = iMpOqqn2;
            zKBAd4 = zKBAd3;
            vI3TfJlk4 = vI3TfJlk3;
            j20 = j16;
            lx1jI4 = lx1jI3;
            jqavh8 = jqavh5;
            j21 = j17;
            i56 = i51;
            z15 = z13;
            i57 = i50;
            map3 = map2;
            function3 = function2;
            zTkvew5 = zTkvew4;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.VVpVRy
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SFMiYa.ivfTYNl(text, str3, eY5bX4, jqavh7, j18, j19, iMpOqqn3, zKBAd4, vI3TfJlk4, j20, lx1jI4, jqavh8, j21, i56, z15, i57, map3, function3, zTkvew5, i12, i13, i14, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(String str, String str2, androidx.compose.ui.text.EY5bX eY5bX, androidx.compose.ui.JQAVH jqavh, long j10, long j11, androidx.compose.ui.text.font.IMpOqqn iMpOqqn, androidx.compose.ui.text.font.ZKBAd zKBAd, androidx.compose.ui.text.font.VI3TfJlk vI3TfJlk, long j12, androidx.compose.ui.text.style.Lx1jI lx1jI, androidx.compose.ui.text.style.JQAVH jqavh2, long j13, int i10, boolean z10, int i11, Map map, Function1 function1, androidx.compose.ui.text.ZTkvew3 zTkvew3, int i12, int i13, int i14, androidx.compose.runtime.SFMiYa sFMiYa, int i15) {
        eLbhX59K(str, str2, eY5bX, jqavh, j10, j11, iMpOqqn, zKBAd, vI3TfJlk, j12, lx1jI, jqavh2, j13, i10, z10, i11, map, function1, zTkvew3, sFMiYa, FOuNY.eszJ2B0a(i12 | 1), FOuNY.eszJ2B0a(i13), i14);
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(androidx.compose.ui.text.QLaNltKD it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }
}
