package com.paytm.android.pd.tomobilenew.compose.ui;

import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.platform.S9Hj6Bxi;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AliKj1I {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p524r4.Lx1jI.values().length];
            try {
                iArr[p524r4.Lx1jI.ALPHABET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p524r4.Lx1jI.NUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final Unit dUI84(androidx.compose.ui.JQAVH jqavh, p524r4.Lx1jI lx1jI, Function1 function1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        zDWsfFRp(jqavh, lx1jI, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit ivfTYNl(String str, String str2, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        androidx.compose.ui.semantics.AXWzg4r.iQPti(semantics, str2);
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(Function1 function1, p524r4.Lx1jI lx1jI) {
        function1.invoke(lx1jI);
        return Unit.INSTANCE;
    }

    public static final void zDWsfFRp(final androidx.compose.ui.JQAVH modifier, final p524r4.Lx1jI type, final Function1 onSwitch, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        String str;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(onSwitch, "onSwitch");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-240672379);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(modifier) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(type) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onSwitch) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-240672379, i11, -1, "com.paytm.android.pd.tomobilenew.compose.ui.KeyboardSwitch (KeyboardSwitch.kt:34)");
            }
            p524r4.Lx1jI lx1jI = p524r4.Lx1jI.ALPHABET;
            String str2 = type == lx1jI ? "123" : "ABC";
            final String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(type == lx1jI ? p760z3.VI3TfJlk.pd_a11y_keyboard_numeric : p760z3.VI3TfJlk.pd_a11y_keyboard_alphabetic, sFMiYaMK94T, 0);
            final String str3 = type != lx1jI ? "123" : "ABC";
            sFMiYaMK94T.rJCQt16(-1464625984);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY) | sFMiYaMK94T.mTWLV(str3);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.RkdvoZ
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AliKj1I.ivfTYNl(strAXYSYCVY, str3, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(modifier, true, (Function1) objSgXstV);
            sFMiYaMK94T.rJCQt16(-1464620385);
            boolean z10 = ((i11 & 112) == 32) | ((i11 & 896) == 256);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.IMpOqqn
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AliKj1I.osx7Pl0E(onSwitch, type);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(jqavhELbhX59K, false, (Function0) objSgXstV2, 1, null);
            int i12 = MY3jR.eszJ2B0a[type.ordinal()];
            if (i12 == 1) {
                str = "keyboardAlphabet";
            } else {
                if (i12 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "keyboardNumeric";
            }
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str2, S9Hj6Bxi.eszJ2B0a(jqavhZDWsfFRp, str), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textPrimaryStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K(), sFMiYa2, 0, 0, 65528);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.PGzD6265
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AliKj1I.dUI84(modifier, type, onSwitch, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
