package com.paytm.android.chat.ui.components.chat.bottombar;

import android.content.Context;
import android.view.animation.AccelerateInterpolator;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.platform.S9Hj6Bxi;
import androidx.compose.ui.semantics.XR9Xco;
import com.paytm.android.chat.LksRT6;
import com.paytm.android.chat.view.PayButtonView;
import com.paytm.network.utils.RedirectTrail;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class JmXmcSi {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[PayButtonView.Type.values().length];
            try {
                iArr[PayButtonView.Type.SCAN_BUTTON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PayButtonView.Type.INLINE_PAY_BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[PayButtonView.MY3jR.values().length];
            try {
                iArr2[PayButtonView.MY3jR.PRIMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PayButtonView.MY3jR.SECONDARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            aXYSYCVY = iArr2;
        }
    }

    public static final PayButtonView.Type dUI84(FjjWA4N fjjWA4N) {
        return (PayButtonView.Type) fjjWA4N.getValue();
    }

    public static final Unit oZ7qYn(PayButtonView.Type type, fxz8mb.Lx1jI lx1jI, boolean z10, boolean z11, PayButtonView.MY3jR mY3jR, boolean z12, FjjWA4N fjjWA4N, PayButtonView view) {
        Pair pair;
        Intrinsics.checkNotNullParameter(view, "view");
        zPJpxWz(fjjWA4N, type);
        if (type == PayButtonView.Type.INLINE_PAY_BUTTON) {
            pair = new Pair(Integer.valueOf(com.paytm.android.chat.utils.O5Z56VT6.aXYSYCVY(76.0f)), Integer.valueOf(com.paytm.android.chat.utils.O5Z56VT6.aXYSYCVY(32.0f)));
        } else {
            pair = lx1jI != null ? new Pair(Integer.valueOf(com.paytm.android.chat.utils.O5Z56VT6.aXYSYCVY(fxz8mb.Lx1jI.oZ7qYn(lx1jI.qLLw0g()))), Integer.valueOf(com.paytm.android.chat.utils.O5Z56VT6.aXYSYCVY(fxz8mb.Lx1jI.dUI84(lx1jI.qLLw0g())))) : new Pair(Integer.valueOf(com.paytm.android.chat.utils.O5Z56VT6.aXYSYCVY(99.0f)), Integer.valueOf(com.paytm.android.chat.utils.O5Z56VT6.aXYSYCVY(36.0f)));
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        view.setPayBtnWidth(iIntValue);
        view.setPayBtnHeight(iIntValue2);
        view.setCTAType(type);
        if (z10) {
            view.setFullWidthPayBtn();
            view.setMinHeight(52.0f);
            view.setTextSize(16.0f);
            float fAXYSYCVY = com.paytm.android.chat.utils.O5Z56VT6.aXYSYCVY(40.0f);
            if (type == PayButtonView.Type.SCAN_BUTTON) {
                view.setSecondaryBackgroundCornerRadius(fAXYSYCVY);
            } else {
                view.setCornerRadius(fAXYSYCVY);
            }
        }
        if (z11) {
            view.oyaOvpOs();
        } else {
            view.yxejkub();
        }
        int i10 = MY3jR.aXYSYCVY[mY3jR.ordinal()];
        if (i10 == 1) {
            view.bsO5Vo();
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            view.sMxPLer();
        }
        if (z12) {
            view.animate().scaleX(1.0f).scaleY(1.0f);
        } else {
            view.animate().scaleX(0.1f).scaleY(0.275f).setDuration(250L).setInterpolator(new AccelerateInterpolator());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x013d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0140  */
    /* JADX WARN: Code duplicated, block: B:105:0x0144  */
    /* JADX WARN: Code duplicated, block: B:107:0x0147  */
    /* JADX WARN: Code duplicated, block: B:108:0x0149  */
    /* JADX WARN: Code duplicated, block: B:110:0x014c  */
    /* JADX WARN: Code duplicated, block: B:111:0x014e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0156  */
    /* JADX WARN: Code duplicated, block: B:117:0x0165  */
    /* JADX WARN: Code duplicated, block: B:120:0x018a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0197  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:126:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:127:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:130:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:134:0x0206  */
    /* JADX WARN: Code duplicated, block: B:135:0x0208  */
    /* JADX WARN: Code duplicated, block: B:138:0x0210  */
    /* JADX WARN: Code duplicated, block: B:139:0x0212  */
    /* JADX WARN: Code duplicated, block: B:142:0x021a  */
    /* JADX WARN: Code duplicated, block: B:144:0x0220  */
    /* JADX WARN: Code duplicated, block: B:147:0x024b  */
    /* JADX WARN: Code duplicated, block: B:149:0x0251  */
    /* JADX WARN: Code duplicated, block: B:152:0x027b  */
    /* JADX WARN: Code duplicated, block: B:155:0x0296  */
    /* JADX WARN: Code duplicated, block: B:156:0x0298  */
    /* JADX WARN: Code duplicated, block: B:159:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:160:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:163:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:164:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:167:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:168:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:171:0x02be  */
    /* JADX WARN: Code duplicated, block: B:172:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:175:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:178:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:182:0x02de  */
    /* JADX WARN: Code duplicated, block: B:185:0x030c  */
    /* JADX WARN: Code duplicated, block: B:189:0x031a  */
    /* JADX WARN: Code duplicated, block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00da  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:82:0x0101  */
    /* JADX WARN: Code duplicated, block: B:86:0x0109  */
    /* JADX WARN: Code duplicated, block: B:88:0x010d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0112  */
    /* JADX WARN: Code duplicated, block: B:92:0x0118  */
    /* JADX WARN: Code duplicated, block: B:93:0x011b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0129  */
    /* JADX WARN: Instruction removed from duplicated block: B:117:0x0165, please report this as an issue */
    public static final void osx7Pl0E(boolean z10, final PayButtonView.Type ctaType, final PayButtonView.MY3jR payBackground, final boolean z11, androidx.compose.ui.JQAVH jqavh, final boolean z12, boolean z13, fxz8mb.Lx1jI lx1jI, final Function1 onClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        boolean z14;
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        boolean z15;
        int i13;
        int i14;
        boolean z16;
        int i15;
        int i16;
        int i17;
        int i18;
        androidx.compose.ui.JQAVH jqavh3;
        boolean z17;
        fxz8mb.Lx1jI lx1jI2;
        String str;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        final boolean z18;
        final FjjWA4N fjjWA4N;
        int i19;
        final String strAXYSYCVY;
        androidx.compose.ui.JQAVH jqavhRjljd6i;
        boolean z19;
        boolean z20;
        boolean z21;
        Object objSgXstV2;
        boolean zMTWLV;
        Object objSgXstV3;
        Object objSgXstV4;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        Object objSgXstV5;
        fxz8mb.Lx1jI lx1jI3;
        boolean z28;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final boolean z29;
        final androidx.compose.ui.JQAVH jqavh4;
        final fxz8mb.Lx1jI lx1jI4;
        final boolean z30;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(ctaType, "ctaType");
        Intrinsics.checkNotNullParameter(payBackground, "payBackground");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2073714779);
        int i20 = i11 & 1;
        if (i20 != 0) {
            i12 = i10 | 6;
            z14 = z10;
        } else if ((i10 & 6) == 0) {
            z14 = z10;
            i12 = (sFMiYaMK94T.rtsRj(z14) ? 4 : 2) | i10;
        } else {
            z14 = z10;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.n84TFkA9(ctaType.ordinal()) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.n84TFkA9(payBackground.ordinal()) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z11) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        int i21 = i11 & 16;
        if (i21 == 0) {
            if ((i10 & 24576) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            if ((i11 & 32) != 0) {
                i12 |= 196608;
                z15 = z12;
            } else {
                z15 = z12;
                if ((i10 & 196608) == 0) {
                    if (sFMiYaMK94T.rtsRj(z15)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i12 |= i13;
                }
            }
            i14 = i11 & 64;
            if (i14 != 0) {
                i12 |= 1572864;
                z16 = z13;
            } else {
                z16 = z13;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.rtsRj(z16)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i12 |= i15;
                }
            }
            i16 = i11 & 128;
            if (i16 != 0) {
                i12 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.mTWLV(lx1jI)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i12 |= i17;
            }
            if ((i11 & 256) != 0) {
                if ((100663296 & i10) == 0) {
                    if (sFMiYaMK94T.aNB31q(onClick)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                }
                if ((38347923 & i12) == 38347922 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i20 != 0) {
                        z14 = false;
                    }
                    if (i21 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i14 != 0) {
                        z17 = false;
                    } else {
                        z17 = z16;
                    }
                    if (i16 != 0) {
                        lx1jI2 = null;
                    } else {
                        lx1jI2 = lx1jI;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(2073714779, i12, -1, "com.paytm.android.chat.ui.components.chat.bottombar.PayButtonComposeView (ChatPayButton.kt:49)");
                    }
                    str = "TAG_PayButtonComposeView";
                    if (ctaType == PayButtonView.Type.INLINE_PAY_BUTTON) {
                        str = "TAG_PayButtonComposeView_Inline";
                    }
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    z18 = z17;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        FjjWA4N fjjWA4NIvfTYNl = AWBQ0Hz.ivfTYNl(ctaType, null, 2, null);
                        sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl);
                        objSgXstV = fjjWA4NIvfTYNl;
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    i19 = MY3jR.eszJ2B0a[ctaType.ordinal()];
                    if (i19 == 1) {
                        sFMiYaMK94T.rJCQt16(-24900542);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_scan, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else if (i19 != 2) {
                        sFMiYaMK94T.rJCQt16(-24895967);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_pay, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(-24897727);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_pay, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    if (z18) {
                        jqavhRjljd6i = Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(52));
                    } else {
                        jqavhRjljd6i = jqavh3;
                    }
                    androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavh3.ivfTYNl(jqavhRjljd6i);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    if ((i12 & 7168) == 2048) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    if ((234881024 & i12) == 67108864) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    z21 = z20 | z19;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z21 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return JmXmcSi.qLLw0g(z11, onClick, fjjWA4N);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhQ1ORKN = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhIvfTYNl, false, null, (Function0) objSgXstV2, 3, null);
                    sFMiYaMK94T.rJCQt16(5004770);
                    zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.Gyx10a
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return JmXmcSi.q1ORKN(strAXYSYCVY, (XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, false, (Function1) objSgXstV3, 1, null), str);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.NUIvmoc
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return JmXmcSi.uTIfLNK0((Context) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    Function1 function1 = (Function1) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1224400529);
                    if ((i12 & 112) == 32) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    if ((29360128 & i12) == 8388608) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                    boolean z31 = z22 | z23;
                    if ((3670016 & i12) == 1048576) {
                        z24 = true;
                    } else {
                        z24 = false;
                    }
                    boolean z32 = z31 | z24;
                    if ((i12 & 14) == 4) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    boolean z33 = z32 | z25;
                    if ((i12 & 896) == 256) {
                        z26 = true;
                    } else {
                        z26 = false;
                    }
                    z27 = z33 | z26 | ((458752 & i12) == 131072);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (!z27 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                        final fxz8mb.Lx1jI lx1jI5 = lx1jI2;
                        final boolean z34 = z14;
                        final boolean z35 = z15;
                        Function1 function2 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.O5Z56VT6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return JmXmcSi.oZ7qYn(ctaType, lx1jI5, z18, z34, payBackground, z35, fjjWA4N, (PayButtonView) obj);
                            }
                        };
                        lx1jI3 = lx1jI5;
                        z16 = z18;
                        z28 = z34;
                        sFMiYaMK94T.z3luKc(function2);
                        objSgXstV5 = function2;
                    } else {
                        z16 = z18;
                        lx1jI3 = lx1jI2;
                        z28 = z14;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function1, jqavhEszJ2B0a, (Function1) objSgXstV5, sFMiYa2, 6, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    z29 = z28;
                    jqavh4 = jqavh3;
                    lx1jI4 = lx1jI3;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    lx1jI4 = lx1jI;
                    jqavh4 = jqavh2;
                    z29 = z14;
                    sFMiYa2 = sFMiYaMK94T;
                }
                z30 = z16;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.AXWzg4r
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JmXmcSi.rjljd6i(z29, ctaType, payBackground, z11, jqavh4, z12, z30, lx1jI4, onClick, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i18 = 100663296;
            i12 |= i18;
            if ((38347923 & i12) == 38347922) {
                if (i20 != 0) {
                    z14 = false;
                }
                if (i21 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    z17 = false;
                } else {
                    z17 = z16;
                }
                if (i16 != 0) {
                    lx1jI2 = null;
                } else {
                    lx1jI2 = lx1jI;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2073714779, i12, -1, "com.paytm.android.chat.ui.components.chat.bottombar.PayButtonComposeView (ChatPayButton.kt:49)");
                }
                str = "TAG_PayButtonComposeView";
                if (ctaType == PayButtonView.Type.INLINE_PAY_BUTTON) {
                    str = "TAG_PayButtonComposeView_Inline";
                }
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                z18 = z17;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    FjjWA4N fjjWA4NIvfTYNl2 = AWBQ0Hz.ivfTYNl(ctaType, null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl2);
                    objSgXstV = fjjWA4NIvfTYNl2;
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                i19 = MY3jR.eszJ2B0a[ctaType.ordinal()];
                if (i19 == 1) {
                    sFMiYaMK94T.rJCQt16(-24900542);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_scan, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else if (i19 != 2) {
                    sFMiYaMK94T.rJCQt16(-24895967);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_pay, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-24897727);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_pay, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                if (z18) {
                    jqavhRjljd6i = jqavh3;
                } else {
                    jqavhRjljd6i = Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(52));
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl2 = jqavh3.ivfTYNl(jqavhRjljd6i);
                sFMiYaMK94T.rJCQt16(-1746271574);
                if ((i12 & 7168) == 2048) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                if ((234881024 & i12) == 67108864) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                z21 = z20 | z19;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z21) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JmXmcSi.qLLw0g(z11, onClick, fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JmXmcSi.qLLw0g(z11, onClick, fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQ1ORKN2 = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhIvfTYNl2, false, null, (Function0) objSgXstV2, 3, null);
                sFMiYaMK94T.rJCQt16(5004770);
                zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.Gyx10a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.q1ORKN(strAXYSYCVY, (XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.Gyx10a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.q1ORKN(strAXYSYCVY, (XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN2, false, (Function1) objSgXstV3, 1, null), str);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.NUIvmoc
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.uTIfLNK0((Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                Function1 function3 = (Function1) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1224400529);
                if ((i12 & 112) == 32) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                if ((29360128 & i12) == 8388608) {
                    z23 = true;
                } else {
                    z23 = false;
                }
                boolean z36 = z22 | z23;
                if ((3670016 & i12) == 1048576) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                boolean z37 = z36 | z24;
                if ((i12 & 14) == 4) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                boolean z38 = z37 | z25;
                if ((i12 & 896) == 256) {
                    z26 = true;
                } else {
                    z26 = false;
                }
                z27 = z38 | z26 | ((458752 & i12) == 131072);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z27) {
                    final fxz8mb.Lx1jI lx1jI6 = lx1jI2;
                    final boolean z39 = z14;
                    final boolean z310 = z15;
                    Function1 function4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.O5Z56VT6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.oZ7qYn(ctaType, lx1jI6, z18, z39, payBackground, z310, fjjWA4N, (PayButtonView) obj);
                        }
                    };
                    lx1jI3 = lx1jI6;
                    z16 = z18;
                    z28 = z39;
                    sFMiYaMK94T.z3luKc(function4);
                    objSgXstV5 = function4;
                } else {
                    final fxz8mb.Lx1jI lx1jI7 = lx1jI2;
                    final boolean z311 = z14;
                    final boolean z312 = z15;
                    Function1 function5 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.O5Z56VT6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.oZ7qYn(ctaType, lx1jI7, z18, z311, payBackground, z312, fjjWA4N, (PayButtonView) obj);
                        }
                    };
                    lx1jI3 = lx1jI7;
                    z16 = z18;
                    z28 = z311;
                    sFMiYaMK94T.z3luKc(function5);
                    objSgXstV5 = function5;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function3, jqavhEszJ2B0a2, (Function1) objSgXstV5, sFMiYa2, 6, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z29 = z28;
                jqavh4 = jqavh3;
                lx1jI4 = lx1jI3;
            } else {
                if (i20 != 0) {
                    z14 = false;
                }
                if (i21 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    z17 = false;
                } else {
                    z17 = z16;
                }
                if (i16 != 0) {
                    lx1jI2 = null;
                } else {
                    lx1jI2 = lx1jI;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2073714779, i12, -1, "com.paytm.android.chat.ui.components.chat.bottombar.PayButtonComposeView (ChatPayButton.kt:49)");
                }
                str = "TAG_PayButtonComposeView";
                if (ctaType == PayButtonView.Type.INLINE_PAY_BUTTON) {
                    str = "TAG_PayButtonComposeView_Inline";
                }
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                z18 = z17;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    FjjWA4N fjjWA4NIvfTYNl3 = AWBQ0Hz.ivfTYNl(ctaType, null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl3);
                    objSgXstV = fjjWA4NIvfTYNl3;
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                i19 = MY3jR.eszJ2B0a[ctaType.ordinal()];
                if (i19 == 1) {
                    sFMiYaMK94T.rJCQt16(-24900542);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_scan, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else if (i19 != 2) {
                    sFMiYaMK94T.rJCQt16(-24895967);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_pay, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-24897727);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_pay, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                if (z18) {
                    jqavhRjljd6i = jqavh3;
                } else {
                    jqavhRjljd6i = Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(52));
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl3 = jqavh3.ivfTYNl(jqavhRjljd6i);
                sFMiYaMK94T.rJCQt16(-1746271574);
                if ((i12 & 7168) == 2048) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                if ((234881024 & i12) == 67108864) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                z21 = z20 | z19;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z21) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JmXmcSi.qLLw0g(z11, onClick, fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JmXmcSi.qLLw0g(z11, onClick, fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQ1ORKN3 = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhIvfTYNl3, false, null, (Function0) objSgXstV2, 3, null);
                sFMiYaMK94T.rJCQt16(5004770);
                zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.Gyx10a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.q1ORKN(strAXYSYCVY, (XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.Gyx10a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.q1ORKN(strAXYSYCVY, (XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN3, false, (Function1) objSgXstV3, 1, null), str);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.NUIvmoc
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.uTIfLNK0((Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                Function1 function6 = (Function1) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1224400529);
                if ((i12 & 112) == 32) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                if ((29360128 & i12) == 8388608) {
                    z23 = true;
                } else {
                    z23 = false;
                }
                boolean z313 = z22 | z23;
                if ((3670016 & i12) == 1048576) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                boolean z314 = z313 | z24;
                if ((i12 & 14) == 4) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                boolean z315 = z314 | z25;
                if ((i12 & 896) == 256) {
                    z26 = true;
                } else {
                    z26 = false;
                }
                z27 = z315 | z26 | ((458752 & i12) == 131072);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z27) {
                    final fxz8mb.Lx1jI lx1jI8 = lx1jI2;
                    final boolean z316 = z14;
                    final boolean z317 = z15;
                    Function1 function7 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.O5Z56VT6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.oZ7qYn(ctaType, lx1jI8, z18, z316, payBackground, z317, fjjWA4N, (PayButtonView) obj);
                        }
                    };
                    lx1jI3 = lx1jI8;
                    z16 = z18;
                    z28 = z316;
                    sFMiYaMK94T.z3luKc(function7);
                    objSgXstV5 = function7;
                } else {
                    final fxz8mb.Lx1jI lx1jI9 = lx1jI2;
                    final boolean z318 = z14;
                    final boolean z319 = z15;
                    Function1 function8 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.O5Z56VT6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.oZ7qYn(ctaType, lx1jI9, z18, z318, payBackground, z319, fjjWA4N, (PayButtonView) obj);
                        }
                    };
                    lx1jI3 = lx1jI9;
                    z16 = z18;
                    z28 = z318;
                    sFMiYaMK94T.z3luKc(function8);
                    objSgXstV5 = function8;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function6, jqavhEszJ2B0a3, (Function1) objSgXstV5, sFMiYa2, 6, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z29 = z28;
                jqavh4 = jqavh3;
                lx1jI4 = lx1jI3;
            }
            z30 = z16;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.AXWzg4r
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JmXmcSi.rjljd6i(z29, ctaType, payBackground, z11, jqavh4, z12, z30, lx1jI4, onClick, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 24576;
        jqavh2 = jqavh;
        if ((i11 & 32) != 0) {
            i12 |= 196608;
            z15 = z12;
        } else {
            z15 = z12;
            if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.rtsRj(z15)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i12 |= i13;
            }
        }
        i14 = i11 & 64;
        if (i14 != 0) {
            i12 |= 1572864;
            z16 = z13;
        } else {
            z16 = z13;
            if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.rtsRj(z16)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i12 |= i15;
            }
        }
        i16 = i11 & 128;
        if (i16 != 0) {
            i12 |= 12582912;
        } else if ((i10 & 12582912) == 0) {
            if (sFMiYaMK94T.mTWLV(lx1jI)) {
                i17 = 8388608;
            } else {
                i17 = 4194304;
            }
            i12 |= i17;
        }
        if ((i11 & 256) != 0) {
            if ((100663296 & i10) == 0) {
                if (sFMiYaMK94T.aNB31q(onClick)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
            }
            if ((38347923 & i12) == 38347922) {
                if (i20 != 0) {
                    z14 = false;
                }
                if (i21 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    z17 = false;
                } else {
                    z17 = z16;
                }
                if (i16 != 0) {
                    lx1jI2 = null;
                } else {
                    lx1jI2 = lx1jI;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2073714779, i12, -1, "com.paytm.android.chat.ui.components.chat.bottombar.PayButtonComposeView (ChatPayButton.kt:49)");
                }
                str = "TAG_PayButtonComposeView";
                if (ctaType == PayButtonView.Type.INLINE_PAY_BUTTON) {
                    str = "TAG_PayButtonComposeView_Inline";
                }
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                z18 = z17;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    FjjWA4N fjjWA4NIvfTYNl4 = AWBQ0Hz.ivfTYNl(ctaType, null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl4);
                    objSgXstV = fjjWA4NIvfTYNl4;
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                i19 = MY3jR.eszJ2B0a[ctaType.ordinal()];
                if (i19 == 1) {
                    sFMiYaMK94T.rJCQt16(-24900542);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_scan, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else if (i19 != 2) {
                    sFMiYaMK94T.rJCQt16(-24895967);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_pay, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-24897727);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_pay, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                if (z18) {
                    jqavhRjljd6i = jqavh3;
                } else {
                    jqavhRjljd6i = Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(52));
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl4 = jqavh3.ivfTYNl(jqavhRjljd6i);
                sFMiYaMK94T.rJCQt16(-1746271574);
                if ((i12 & 7168) == 2048) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                if ((234881024 & i12) == 67108864) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                z21 = z20 | z19;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z21) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JmXmcSi.qLLw0g(z11, onClick, fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JmXmcSi.qLLw0g(z11, onClick, fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQ1ORKN4 = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhIvfTYNl4, false, null, (Function0) objSgXstV2, 3, null);
                sFMiYaMK94T.rJCQt16(5004770);
                zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.Gyx10a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.q1ORKN(strAXYSYCVY, (XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.Gyx10a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.q1ORKN(strAXYSYCVY, (XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN4, false, (Function1) objSgXstV3, 1, null), str);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.NUIvmoc
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.uTIfLNK0((Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                Function1 function9 = (Function1) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1224400529);
                if ((i12 & 112) == 32) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                if ((29360128 & i12) == 8388608) {
                    z23 = true;
                } else {
                    z23 = false;
                }
                boolean z3110 = z22 | z23;
                if ((3670016 & i12) == 1048576) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                boolean z3111 = z3110 | z24;
                if ((i12 & 14) == 4) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                boolean z3112 = z3111 | z25;
                if ((i12 & 896) == 256) {
                    z26 = true;
                } else {
                    z26 = false;
                }
                z27 = z3112 | z26 | ((458752 & i12) == 131072);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z27) {
                    final fxz8mb.Lx1jI lx1jI10 = lx1jI2;
                    final boolean z3113 = z14;
                    final boolean z3114 = z15;
                    Function1 function10 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.O5Z56VT6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.oZ7qYn(ctaType, lx1jI10, z18, z3113, payBackground, z3114, fjjWA4N, (PayButtonView) obj);
                        }
                    };
                    lx1jI3 = lx1jI10;
                    z16 = z18;
                    z28 = z3113;
                    sFMiYaMK94T.z3luKc(function10);
                    objSgXstV5 = function10;
                } else {
                    final fxz8mb.Lx1jI lx1jI11 = lx1jI2;
                    final boolean z3115 = z14;
                    final boolean z3116 = z15;
                    Function1 function11 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.O5Z56VT6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.oZ7qYn(ctaType, lx1jI11, z18, z3115, payBackground, z3116, fjjWA4N, (PayButtonView) obj);
                        }
                    };
                    lx1jI3 = lx1jI11;
                    z16 = z18;
                    z28 = z3115;
                    sFMiYaMK94T.z3luKc(function11);
                    objSgXstV5 = function11;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function9, jqavhEszJ2B0a4, (Function1) objSgXstV5, sFMiYa2, 6, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z29 = z28;
                jqavh4 = jqavh3;
                lx1jI4 = lx1jI3;
            } else {
                if (i20 != 0) {
                    z14 = false;
                }
                if (i21 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    z17 = false;
                } else {
                    z17 = z16;
                }
                if (i16 != 0) {
                    lx1jI2 = null;
                } else {
                    lx1jI2 = lx1jI;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2073714779, i12, -1, "com.paytm.android.chat.ui.components.chat.bottombar.PayButtonComposeView (ChatPayButton.kt:49)");
                }
                str = "TAG_PayButtonComposeView";
                if (ctaType == PayButtonView.Type.INLINE_PAY_BUTTON) {
                    str = "TAG_PayButtonComposeView_Inline";
                }
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                z18 = z17;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    FjjWA4N fjjWA4NIvfTYNl5 = AWBQ0Hz.ivfTYNl(ctaType, null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl5);
                    objSgXstV = fjjWA4NIvfTYNl5;
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                i19 = MY3jR.eszJ2B0a[ctaType.ordinal()];
                if (i19 == 1) {
                    sFMiYaMK94T.rJCQt16(-24900542);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_scan, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else if (i19 != 2) {
                    sFMiYaMK94T.rJCQt16(-24895967);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_pay, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-24897727);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_pay, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                if (z18) {
                    jqavhRjljd6i = jqavh3;
                } else {
                    jqavhRjljd6i = Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(52));
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl5 = jqavh3.ivfTYNl(jqavhRjljd6i);
                sFMiYaMK94T.rJCQt16(-1746271574);
                if ((i12 & 7168) == 2048) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                if ((234881024 & i12) == 67108864) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                z21 = z20 | z19;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z21) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JmXmcSi.qLLw0g(z11, onClick, fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JmXmcSi.qLLw0g(z11, onClick, fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQ1ORKN5 = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhIvfTYNl5, false, null, (Function0) objSgXstV2, 3, null);
                sFMiYaMK94T.rJCQt16(5004770);
                zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.Gyx10a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.q1ORKN(strAXYSYCVY, (XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.Gyx10a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.q1ORKN(strAXYSYCVY, (XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN5, false, (Function1) objSgXstV3, 1, null), str);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.NUIvmoc
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.uTIfLNK0((Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                Function1 function12 = (Function1) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1224400529);
                if ((i12 & 112) == 32) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                if ((29360128 & i12) == 8388608) {
                    z23 = true;
                } else {
                    z23 = false;
                }
                boolean z3117 = z22 | z23;
                if ((3670016 & i12) == 1048576) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                boolean z3118 = z3117 | z24;
                if ((i12 & 14) == 4) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                boolean z3119 = z3118 | z25;
                if ((i12 & 896) == 256) {
                    z26 = true;
                } else {
                    z26 = false;
                }
                z27 = z3119 | z26 | ((458752 & i12) == 131072);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z27) {
                    final fxz8mb.Lx1jI lx1jI12 = lx1jI2;
                    final boolean z31110 = z14;
                    final boolean z31111 = z15;
                    Function1 function13 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.O5Z56VT6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.oZ7qYn(ctaType, lx1jI12, z18, z31110, payBackground, z31111, fjjWA4N, (PayButtonView) obj);
                        }
                    };
                    lx1jI3 = lx1jI12;
                    z16 = z18;
                    z28 = z31110;
                    sFMiYaMK94T.z3luKc(function13);
                    objSgXstV5 = function13;
                } else {
                    final fxz8mb.Lx1jI lx1jI13 = lx1jI2;
                    final boolean z31112 = z14;
                    final boolean z31113 = z15;
                    Function1 function14 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.O5Z56VT6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.oZ7qYn(ctaType, lx1jI13, z18, z31112, payBackground, z31113, fjjWA4N, (PayButtonView) obj);
                        }
                    };
                    lx1jI3 = lx1jI13;
                    z16 = z18;
                    z28 = z31112;
                    sFMiYaMK94T.z3luKc(function14);
                    objSgXstV5 = function14;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function12, jqavhEszJ2B0a5, (Function1) objSgXstV5, sFMiYa2, 6, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z29 = z28;
                jqavh4 = jqavh3;
                lx1jI4 = lx1jI3;
            }
            z30 = z16;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.AXWzg4r
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JmXmcSi.rjljd6i(z29, ctaType, payBackground, z11, jqavh4, z12, z30, lx1jI4, onClick, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i18 = 100663296;
        i12 |= i18;
        if ((38347923 & i12) == 38347922) {
            if (i20 != 0) {
                z14 = false;
            }
            if (i21 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i14 != 0) {
                z17 = false;
            } else {
                z17 = z16;
            }
            if (i16 != 0) {
                lx1jI2 = null;
            } else {
                lx1jI2 = lx1jI;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2073714779, i12, -1, "com.paytm.android.chat.ui.components.chat.bottombar.PayButtonComposeView (ChatPayButton.kt:49)");
            }
            str = "TAG_PayButtonComposeView";
            if (ctaType == PayButtonView.Type.INLINE_PAY_BUTTON) {
                str = "TAG_PayButtonComposeView_Inline";
            }
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            z18 = z17;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                FjjWA4N fjjWA4NIvfTYNl6 = AWBQ0Hz.ivfTYNl(ctaType, null, 2, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl6);
                objSgXstV = fjjWA4NIvfTYNl6;
            }
            fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            i19 = MY3jR.eszJ2B0a[ctaType.ordinal()];
            if (i19 == 1) {
                sFMiYaMK94T.rJCQt16(-24900542);
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_scan, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else if (i19 != 2) {
                sFMiYaMK94T.rJCQt16(-24895967);
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_pay, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-24897727);
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_pay, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            }
            if (z18) {
                jqavhRjljd6i = jqavh3;
            } else {
                jqavhRjljd6i = Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(52));
            }
            androidx.compose.ui.JQAVH jqavhIvfTYNl6 = jqavh3.ivfTYNl(jqavhRjljd6i);
            sFMiYaMK94T.rJCQt16(-1746271574);
            if ((i12 & 7168) == 2048) {
                z19 = true;
            } else {
                z19 = false;
            }
            if ((234881024 & i12) == 67108864) {
                z20 = true;
            } else {
                z20 = false;
            }
            z21 = z20 | z19;
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z21) {
                objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JmXmcSi.qLLw0g(z11, onClick, fjjWA4N);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JmXmcSi.qLLw0g(z11, onClick, fjjWA4N);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQ1ORKN6 = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhIvfTYNl6, false, null, (Function0) objSgXstV2, 3, null);
            sFMiYaMK94T.rJCQt16(5004770);
            zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.Gyx10a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.q1ORKN(strAXYSYCVY, (XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.Gyx10a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.q1ORKN(strAXYSYCVY, (XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN6, false, (Function1) objSgXstV3, 1, null), str);
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.NUIvmoc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.uTIfLNK0((Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            Function1 function15 = (Function1) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1224400529);
            if ((i12 & 112) == 32) {
                z22 = true;
            } else {
                z22 = false;
            }
            if ((29360128 & i12) == 8388608) {
                z23 = true;
            } else {
                z23 = false;
            }
            boolean z31114 = z22 | z23;
            if ((3670016 & i12) == 1048576) {
                z24 = true;
            } else {
                z24 = false;
            }
            boolean z31115 = z31114 | z24;
            if ((i12 & 14) == 4) {
                z25 = true;
            } else {
                z25 = false;
            }
            boolean z31116 = z31115 | z25;
            if ((i12 & 896) == 256) {
                z26 = true;
            } else {
                z26 = false;
            }
            z27 = z31116 | z26 | ((458752 & i12) == 131072);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (z27) {
                final fxz8mb.Lx1jI lx1jI14 = lx1jI2;
                final boolean z31117 = z14;
                final boolean z31118 = z15;
                Function1 function16 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.O5Z56VT6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.oZ7qYn(ctaType, lx1jI14, z18, z31117, payBackground, z31118, fjjWA4N, (PayButtonView) obj);
                    }
                };
                lx1jI3 = lx1jI14;
                z16 = z18;
                z28 = z31117;
                sFMiYaMK94T.z3luKc(function16);
                objSgXstV5 = function16;
            } else {
                final fxz8mb.Lx1jI lx1jI15 = lx1jI2;
                final boolean z31119 = z14;
                final boolean z311110 = z15;
                Function1 function17 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.O5Z56VT6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.oZ7qYn(ctaType, lx1jI15, z18, z31119, payBackground, z311110, fjjWA4N, (PayButtonView) obj);
                    }
                };
                lx1jI3 = lx1jI15;
                z16 = z18;
                z28 = z31119;
                sFMiYaMK94T.z3luKc(function17);
                objSgXstV5 = function17;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function15, jqavhEszJ2B0a6, (Function1) objSgXstV5, sFMiYa2, 6, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z29 = z28;
            jqavh4 = jqavh3;
            lx1jI4 = lx1jI3;
        } else {
            if (i20 != 0) {
                z14 = false;
            }
            if (i21 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i14 != 0) {
                z17 = false;
            } else {
                z17 = z16;
            }
            if (i16 != 0) {
                lx1jI2 = null;
            } else {
                lx1jI2 = lx1jI;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2073714779, i12, -1, "com.paytm.android.chat.ui.components.chat.bottombar.PayButtonComposeView (ChatPayButton.kt:49)");
            }
            str = "TAG_PayButtonComposeView";
            if (ctaType == PayButtonView.Type.INLINE_PAY_BUTTON) {
                str = "TAG_PayButtonComposeView_Inline";
            }
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            z18 = z17;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                FjjWA4N fjjWA4NIvfTYNl7 = AWBQ0Hz.ivfTYNl(ctaType, null, 2, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl7);
                objSgXstV = fjjWA4NIvfTYNl7;
            }
            fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            i19 = MY3jR.eszJ2B0a[ctaType.ordinal()];
            if (i19 == 1) {
                sFMiYaMK94T.rJCQt16(-24900542);
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_scan, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else if (i19 != 2) {
                sFMiYaMK94T.rJCQt16(-24895967);
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_pay, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-24897727);
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(LksRT6.chat_a11y_pay, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            }
            if (z18) {
                jqavhRjljd6i = jqavh3;
            } else {
                jqavhRjljd6i = Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(52));
            }
            androidx.compose.ui.JQAVH jqavhIvfTYNl7 = jqavh3.ivfTYNl(jqavhRjljd6i);
            sFMiYaMK94T.rJCQt16(-1746271574);
            if ((i12 & 7168) == 2048) {
                z19 = true;
            } else {
                z19 = false;
            }
            if ((234881024 & i12) == 67108864) {
                z20 = true;
            } else {
                z20 = false;
            }
            z21 = z20 | z19;
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z21) {
                objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JmXmcSi.qLLw0g(z11, onClick, fjjWA4N);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JmXmcSi.qLLw0g(z11, onClick, fjjWA4N);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQ1ORKN7 = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhIvfTYNl7, false, null, (Function0) objSgXstV2, 3, null);
            sFMiYaMK94T.rJCQt16(5004770);
            zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.Gyx10a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.q1ORKN(strAXYSYCVY, (XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.Gyx10a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.q1ORKN(strAXYSYCVY, (XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a7 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN7, false, (Function1) objSgXstV3, 1, null), str);
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.NUIvmoc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.uTIfLNK0((Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            Function1 function18 = (Function1) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1224400529);
            if ((i12 & 112) == 32) {
                z22 = true;
            } else {
                z22 = false;
            }
            if ((29360128 & i12) == 8388608) {
                z23 = true;
            } else {
                z23 = false;
            }
            boolean z311111 = z22 | z23;
            if ((3670016 & i12) == 1048576) {
                z24 = true;
            } else {
                z24 = false;
            }
            boolean z311112 = z311111 | z24;
            if ((i12 & 14) == 4) {
                z25 = true;
            } else {
                z25 = false;
            }
            boolean z311113 = z311112 | z25;
            if ((i12 & 896) == 256) {
                z26 = true;
            } else {
                z26 = false;
            }
            z27 = z311113 | z26 | ((458752 & i12) == 131072);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (z27) {
                final fxz8mb.Lx1jI lx1jI16 = lx1jI2;
                final boolean z311114 = z14;
                final boolean z311115 = z15;
                Function1 function19 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.O5Z56VT6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.oZ7qYn(ctaType, lx1jI16, z18, z311114, payBackground, z311115, fjjWA4N, (PayButtonView) obj);
                    }
                };
                lx1jI3 = lx1jI16;
                z16 = z18;
                z28 = z311114;
                sFMiYaMK94T.z3luKc(function19);
                objSgXstV5 = function19;
            } else {
                final fxz8mb.Lx1jI lx1jI17 = lx1jI2;
                final boolean z311116 = z14;
                final boolean z311117 = z15;
                Function1 function110 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.O5Z56VT6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.oZ7qYn(ctaType, lx1jI17, z18, z311116, payBackground, z311117, fjjWA4N, (PayButtonView) obj);
                    }
                };
                lx1jI3 = lx1jI17;
                z16 = z18;
                z28 = z311116;
                sFMiYaMK94T.z3luKc(function110);
                objSgXstV5 = function110;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function18, jqavhEszJ2B0a7, (Function1) objSgXstV5, sFMiYa2, 6, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z29 = z28;
            jqavh4 = jqavh3;
            lx1jI4 = lx1jI3;
        }
        z30 = z16;
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.AXWzg4r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JmXmcSi.rjljd6i(z29, ctaType, payBackground, z11, jqavh4, z12, z30, lx1jI4, onClick, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit q1ORKN(String str, XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(boolean z10, Function1 function1, FjjWA4N fjjWA4N) {
        if (z10) {
            function1.invoke(dUI84(fjjWA4N));
        }
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(boolean z10, PayButtonView.Type type, PayButtonView.MY3jR mY3jR, boolean z11, androidx.compose.ui.JQAVH jqavh, boolean z12, boolean z13, fxz8mb.Lx1jI lx1jI, Function1 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        osx7Pl0E(z10, type, mY3jR, z11, jqavh, z12, z13, lx1jI, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final PayButtonView uTIfLNK0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PayButtonView(context);
    }

    public static final void zPJpxWz(FjjWA4N fjjWA4N, PayButtonView.Type type) {
        fjjWA4N.setValue(type);
    }
}
