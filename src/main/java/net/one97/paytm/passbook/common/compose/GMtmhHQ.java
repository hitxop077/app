package net.one97.paytm.passbook.common.compose;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class GMtmhHQ {
    public static final Unit dUI84(androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        zDWsfFRp(jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final LottieAnimationView ivfTYNl(Context context, Context it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return new LottieAnimationView(context);
    }

    public static final Unit osx7Pl0E(LottieAnimationView animationView) {
        Intrinsics.checkNotNullParameter(animationView, "animationView");
        animationView.setAnimation("Payments-Loader.json");
        animationView.setRepeatMode(animationView.getRepeatMode());
        animationView.setRepeatCount(-1);
        animationView.playAnimation();
        return Unit.INSTANCE;
    }

    public static final void zDWsfFRp(final androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1903646884);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i12 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1903646884, i12, -1, "net.one97.paytm.passbook.common.compose.PBLottieLoaderStrip (PBLottieLoaderStrip.kt:10)");
            }
            final Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            sFMiYaMK94T.rJCQt16(1557016673);
            boolean zANB31q = sFMiYaMK94T.aNB31q(context);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.common.compose.PGzD6265
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GMtmhHQ.ivfTYNl(context, (Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            Function1 function1 = (Function1) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1557018531);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.AliKj1I
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GMtmhHQ.osx7Pl0E((LottieAnimationView) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            int i14 = ((i12 << 3) & 112) | 384;
            androidx.compose.ui.JQAVH jqavh2 = jqavh;
            androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function1, jqavh2, (Function1) objSgXstV2, sFMiYaMK94T, i14, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh = jqavh2;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.ItX6BnZf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GMtmhHQ.dUI84(jqavh, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
