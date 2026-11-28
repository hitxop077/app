package net.one97.paytm.nativesdk.paymethods.widgets;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.theme.SafeColors;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$CustomInstrumentToolbarComposeKt {
    public static final ComposableSingletons$CustomInstrumentToolbarComposeKt INSTANCE = new ComposableSingletons$CustomInstrumentToolbarComposeKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> f29lambda1 = androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(2084036525, false, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.ComposableSingletons$CustomInstrumentToolbarComposeKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
            invoke(sFMiYa, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2084036525, i10, -1, "net.one97.paytm.nativesdk.paymethods.widgets.ComposableSingletons$CustomInstrumentToolbarComposeKt.lambda-1.<anonymous> (CustomInstrumentToolbarCompose.kt:110)");
            }
            androidx.compose.material3.Qq2TyU2J.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(R.drawable.pg_close_button_new, sFMiYa, 0), "Close", null, SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.iconNeutralMedium, R.color.pg_icon_neutral_medium, sFMiYa, 384), sFMiYa, 48, 4);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$nativesdk_release, reason: not valid java name */
    public final Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> m1975getLambda1$nativesdk_release() {
        return f29lambda1;
    }
}
