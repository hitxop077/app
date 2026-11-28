package net.one97.paytm.nativesdk.instruments.upicircle.view;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: net.one97.paytm.nativesdk.instruments.upicircle.view.ComposableSingletons$UpiCircleInstrumentComposeKt$lambda-3$1, reason: invalid class name */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$UpiCircleInstrumentComposeKt$lambda3$1 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
    public static final ComposableSingletons$UpiCircleInstrumentComposeKt$lambda3$1 INSTANCE = new ComposableSingletons$UpiCircleInstrumentComposeKt$lambda3$1();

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
            androidx.compose.runtime.Gyx10a.rrOpSI(-1826438122, i10, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.ComposableSingletons$UpiCircleInstrumentComposeKt.lambda-3.<anonymous> (UpiCircleInstrumentCompose.kt:550)");
        }
        sFMiYa.rJCQt16(173705211);
        Object objSgXstV = sFMiYa.sgXstV();
        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.MY3jR
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.uYRSwDm();
        UpiCircleInstrumentComposeKt.UpiCircleInstrumentRow("Pocket Money from Ramesh", "Available Limit: ₹5,000", null, true, (Function0) objSgXstV, null, true, false, false, false, sFMiYa, 1600950, 928);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }
}
