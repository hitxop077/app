package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class DynamicLayoutKt$RenderText$displayedText$1 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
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

    public DynamicLayoutKt$RenderText$displayedText$1(String str, int i10, long j10, long j11, int i11, androidx.compose.ui.text.font.ZKBAd zKBAd, androidx.compose.ui.text.font.VI3TfJlk vI3TfJlk, long j12, androidx.compose.ui.text.style.Lx1jI lx1jI, androidx.compose.ui.text.style.JQAVH jqavh, long j13, int i12, int i13) {
        this.$resolvedContent = str;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.NUIvmoc invoke$lambda$1$lambda$0(int i10, androidx.compose.animation.XbU7b AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return androidx.compose.animation.AAnYcst.ivfTYNl(androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(i10, 0, null, 6, null), 0.0f, 2, null), androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(i10, 0, null, 6, null), 0.0f, 2, null));
    }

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
            androidx.compose.runtime.Gyx10a.rrOpSI(459982348, i10, -1, "com.paytm.sprint.sdk.sdui.engine.RenderText.<anonymous> (DynamicLayout.kt:2080)");
        }
        String str = this.$resolvedContent;
        sFMiYa.rJCQt16(666391940);
        boolean zN84TFkA9 = sFMiYa.n84TFkA9(this.$contentDurationMs);
        final int i11 = this.$contentDurationMs;
        Object objSgXstV = sFMiYa.sgXstV();
        if (zN84TFkA9 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.HjFhl
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DynamicLayoutKt$RenderText$displayedText$1.invoke$lambda$1$lambda$0(i11, (androidx.compose.animation.XbU7b) obj);
                }
            };
            sFMiYa.z3luKc(objSgXstV);
        }
        Function1 function1 = (Function1) objSgXstV;
        sFMiYa.uYRSwDm();
        final long j10 = this.$animatedColor;
        final long j11 = this.$animatedFontSize;
        final int i12 = this.$fontStyle;
        final androidx.compose.ui.text.font.ZKBAd zKBAd = this.$animatedFontWeight;
        final androidx.compose.ui.text.font.VI3TfJlk vI3TfJlk = this.$fontFamily;
        final long j12 = this.$animatedLetterSpacing;
        final androidx.compose.ui.text.style.Lx1jI lx1jI = this.$textDecoration;
        final androidx.compose.ui.text.style.JQAVH jqavh = this.$textAlign;
        final long j13 = this.$animatedLineHeight;
        final int i13 = this.$overflow;
        final int i14 = this.$resolvedMaxLines;
        androidx.compose.animation.AAnYcst.aXYSYCVY(str, null, function1, null, "crossFade", null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1654126882, true, new Function4<androidx.compose.animation.LNd998w, String, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderText$displayedText$1.2
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.LNd998w lNd998w, String str2, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                invoke(lNd998w, str2, sFMiYa2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.animation.LNd998w AnimatedContent, String value, androidx.compose.runtime.SFMiYa sFMiYa2, int i15) {
                Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                Intrinsics.checkNotNullParameter(value, "value");
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1654126882, i15, -1, "com.paytm.sprint.sdk.sdui.engine.RenderText.<anonymous>.<anonymous> (DynamicLayout.kt:2088)");
                }
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(value, null, j10, j11, androidx.compose.ui.text.font.IMpOqqn.eLbhX59K(i12), zKBAd, vI3TfJlk, j12, lx1jI, jqavh, j13, i13, false, i14, 0, null, null, sFMiYa2, (i15 >> 3) & 14, 0, 118786);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }, sFMiYa, 54), sFMiYa, 1597440, 42);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }
}
