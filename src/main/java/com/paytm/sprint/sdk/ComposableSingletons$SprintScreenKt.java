package com.paytm.sprint.sdk;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$SprintScreenKt {
    public static final ComposableSingletons$SprintScreenKt INSTANCE = new ComposableSingletons$SprintScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<androidx.compose.foundation.layout.CPitRVD, androidx.compose.runtime.SFMiYa, Integer, Unit> f15lambda1 = androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(75018919, false, new Function3<androidx.compose.foundation.layout.CPitRVD, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.ComposableSingletons$SprintScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.CPitRVD cPitRVD, androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
            invoke(cPitRVD, sFMiYa, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.layout.CPitRVD Button, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(75018919, i10, -1, "com.paytm.sprint.sdk.ComposableSingletons$SprintScreenKt.lambda-1.<anonymous> (SprintScreen.kt:1436)");
            }
            androidx.compose.material3.IvVqPzQ.aXYSYCVY("Go Back", null, 0L, fxz8mb.XR9Xco.rjljd6i(16), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa, 199686, 0, 131030);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$sprint_sdk_release, reason: not valid java name */
    public final Function3<androidx.compose.foundation.layout.CPitRVD, androidx.compose.runtime.SFMiYa, Integer, Unit> m348getLambda1$sprint_sdk_release() {
        return f15lambda1;
    }
}
