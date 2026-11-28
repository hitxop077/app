package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class DynamicLayoutKt$RenderImage$errorPlaceholderComposable$1 implements Function3<androidx.compose.foundation.layout.Lx1jI, androidx.compose.runtime.SFMiYa, Integer, Unit> {
    final /* synthetic */ String $errorAssetName;
    final /* synthetic */ Integer $errorAssetResId;
    final /* synthetic */ String $errorImageColor;
    final /* synthetic */ String $errorImageUrl;
    final /* synthetic */ String $resolvedUrl;

    public DynamicLayoutKt$RenderImage$errorPlaceholderComposable$1(Integer num, String str, String str2, String str3, String str4) {
        this.$errorAssetResId = num;
        this.$errorAssetName = str;
        this.$errorImageUrl = str2;
        this.$errorImageColor = str3;
        this.$resolvedUrl = str4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function3 function3, String str, String str2) {
        function3.invoke(str, str2, "image load failed");
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.Lx1jI lx1jI, androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
        invoke(lx1jI, sFMiYa, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.layout.Lx1jI lx1jI, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        final String str;
        Intrinsics.checkNotNullParameter(lx1jI, "<this>");
        if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
            sFMiYa.qLLw0g();
            return;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-725275047, i10, -1, "com.paytm.sprint.sdk.sdui.engine.RenderImage.<anonymous> (DynamicLayout.kt:2636)");
        }
        final Function3<String, String, String, Unit> imageFailureSink = DynamicLayoutKt.getImageFailureSink();
        sFMiYa.rJCQt16(-429983181);
        if (imageFailureSink != null) {
            if (this.$errorAssetResId != null) {
                String str2 = this.$errorAssetName;
                if (str2 == null) {
                    str2 = SDKConstants.UNKNOWN;
                }
                str = "asset:" + str2;
            } else {
                String str3 = this.$errorImageUrl;
                if (str3 != null) {
                    str = "url:" + str3;
                } else {
                    str = this.$errorImageColor != null ? "color" : "none";
                }
            }
            sFMiYa.rJCQt16(-429972310);
            boolean zMTWLV = sFMiYa.mTWLV(imageFailureSink) | sFMiYa.mTWLV(this.$resolvedUrl) | sFMiYa.mTWLV(str);
            final String str4 = this.$resolvedUrl;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.sprint.sdk.sdui.engine.Mck3C6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DynamicLayoutKt$RenderImage$errorPlaceholderComposable$1.invoke$lambda$1$lambda$0(imageFailureSink, str4, str);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.rjljd6i((Function0) objSgXstV, sFMiYa, 0);
        }
        sFMiYa.uYRSwDm();
        if (this.$errorAssetResId != null) {
            sFMiYa.rJCQt16(-444082984);
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(this.$errorAssetResId.intValue(), sFMiYa, 0), null, androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, null, sFMiYa, 25008, 104);
            sFMiYa.uYRSwDm();
        } else if (this.$errorImageColor != null) {
            sFMiYa.rJCQt16(-443769047);
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), DynamicLayoutKt.parseColor(this.$errorImageColor), null, 2, null), sFMiYa, 0);
            sFMiYa.uYRSwDm();
        } else {
            sFMiYa.rJCQt16(-443568849);
            sFMiYa.uYRSwDm();
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }
}
