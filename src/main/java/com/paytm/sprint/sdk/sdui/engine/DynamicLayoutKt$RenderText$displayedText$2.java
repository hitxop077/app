package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class DynamicLayoutKt$RenderText$displayedText$2 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
    final /* synthetic */ TransitionController $animController;
    final /* synthetic */ long $animatedColor;
    final /* synthetic */ long $animatedFontSize;
    final /* synthetic */ androidx.compose.ui.text.font.ZKBAd $animatedFontWeight;
    final /* synthetic */ long $animatedLetterSpacing;
    final /* synthetic */ long $animatedLineHeight;
    final /* synthetic */ int $contentDurationMs;
    final /* synthetic */ androidx.compose.ui.text.font.VI3TfJlk $fontFamily;
    final /* synthetic */ int $fontStyle;
    final /* synthetic */ int $overflow;
    final /* synthetic */ String $resolvedContent;
    final /* synthetic */ int $resolvedMaxLines;
    final /* synthetic */ androidx.compose.ui.text.style.JQAVH $textAlign;
    final /* synthetic */ androidx.compose.ui.text.style.Lx1jI $textDecoration;

    public DynamicLayoutKt$RenderText$displayedText$2(String str, TransitionController transitionController, int i10, long j10, long j11, int i11, androidx.compose.ui.text.font.ZKBAd zKBAd, androidx.compose.ui.text.font.VI3TfJlk vI3TfJlk, long j12, androidx.compose.ui.text.style.Lx1jI lx1jI, androidx.compose.ui.text.style.JQAVH jqavh, long j13, int i12, int i13) {
        this.$resolvedContent = str;
        this.$animController = transitionController;
        this.$contentDurationMs = i10;
        this.$animatedColor = j10;
        this.$animatedFontSize = j11;
        this.$fontStyle = i11;
        this.$animatedFontWeight = zKBAd;
        this.$fontFamily = vI3TfJlk;
        this.$animatedLetterSpacing = j12;
        this.$textDecoration = lx1jI;
        this.$textAlign = jqavh;
        this.$animatedLineHeight = j13;
        this.$overflow = i12;
        this.$resolvedMaxLines = i13;
    }

    private static final boolean invoke$lambda$4(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$5(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
        invoke(sFMiYa, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Object dynamicLayoutKt$RenderText$displayedText$2$1$1;
        androidx.compose.animation.core.MY3jR mY3jR;
        if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
            sFMiYa.qLLw0g();
            return;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1500157635, i10, -1, "com.paytm.sprint.sdk.sdui.engine.RenderText.<anonymous> (DynamicLayout.kt:2108)");
        }
        sFMiYa.rJCQt16(666432404);
        boolean zMTWLV = sFMiYa.mTWLV(this.$resolvedContent);
        String str = this.$resolvedContent;
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = Double.valueOf(NumericContentFormatKt.numericValueOrZero(str));
            sFMiYa.z3luKc(objSgXstV);
        }
        double dDoubleValue = ((Number) objSgXstV).doubleValue();
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(666435446);
        boolean zMTWLV2 = sFMiYa.mTWLV(this.$animController);
        TransitionController transitionController = this.$animController;
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            Intrinsics.checkNotNull(transitionController);
            objSgXstV2 = transitionController.contentNumberFormat();
            sFMiYa.z3luKc(objSgXstV2);
        }
        String str2 = (String) objSgXstV2;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(666441934);
        Object objSgXstV3 = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV3 == mY3jR2.eszJ2B0a()) {
            objSgXstV3 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
            sFMiYa.z3luKc(objSgXstV3);
        }
        androidx.compose.animation.core.MY3jR mY3jR3 = (androidx.compose.animation.core.MY3jR) objSgXstV3;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(666449813);
        Object objSgXstV4 = sFMiYa.sgXstV();
        if (objSgXstV4 == mY3jR2.eszJ2B0a()) {
            objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
            sFMiYa.z3luKc(objSgXstV4);
        }
        androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
        sFMiYa.uYRSwDm();
        Double dValueOf = Double.valueOf(dDoubleValue);
        sFMiYa.rJCQt16(666452616);
        boolean zANB31q = sFMiYa.aNB31q(mY3jR3) | sFMiYa.c1pvtY(dDoubleValue) | sFMiYa.n84TFkA9(this.$contentDurationMs);
        int i11 = this.$contentDurationMs;
        Object objSgXstV5 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV5 == mY3jR2.eszJ2B0a()) {
            mY3jR = mY3jR3;
            dynamicLayoutKt$RenderText$displayedText$2$1$1 = new DynamicLayoutKt$RenderText$displayedText$2$1$1(mY3jR, dDoubleValue, i11, fjjWA4N, null);
            sFMiYa.z3luKc(dynamicLayoutKt$RenderText$displayedText$2$1$1);
        } else {
            dynamicLayoutKt$RenderText$displayedText$2$1$1 = objSgXstV5;
            mY3jR = mY3jR3;
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.CWlPQz9u.dUI84(dValueOf, (Function2) dynamicLayoutKt$RenderText$displayedText$2$1$1, sFMiYa, 0);
        if (!invoke$lambda$4(fjjWA4N)) {
            dDoubleValue = ((Number) mY3jR.uYRSwDm()).floatValue();
        }
        androidx.compose.material3.IvVqPzQ.aXYSYCVY(NumericContentFormatKt.formatNumericContent(dDoubleValue, str2), null, this.$animatedColor, this.$animatedFontSize, androidx.compose.ui.text.font.IMpOqqn.eLbhX59K(this.$fontStyle), this.$animatedFontWeight, this.$fontFamily, this.$animatedLetterSpacing, this.$textDecoration, this.$textAlign, this.$animatedLineHeight, this.$overflow, false, this.$resolvedMaxLines, 0, null, null, sFMiYa, 0, 0, 118786);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }
}
