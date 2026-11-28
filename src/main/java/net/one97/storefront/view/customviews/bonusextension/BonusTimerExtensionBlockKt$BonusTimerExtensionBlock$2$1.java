package net.one97.storefront.view.customviews.bonusextension;

import androidx.compose.runtime.FjjWA4N;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1", f = "BonusTimerExtensionBlock.kt", i = {}, l = {185, 186, 202, 206}, m = "invokeSuspend", n = {}, s = {})
public final class BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ FjjWA4N $bonusTextVisible$delegate;
    final /* synthetic */ BonusExtensionConfig $config;
    final /* synthetic */ DayFlipController $flipController;
    final /* synthetic */ Function0<Unit> $onAnimationComplete;
    final /* synthetic */ FjjWA4N $pillVisible$delegate;
    final /* synthetic */ FjjWA4N $rollCompleteSignal;
    final /* synthetic */ boolean $trigger;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1(boolean z10, FjjWA4N fjjWA4N, DayFlipController dayFlipController, BonusExtensionConfig bonusExtensionConfig, Function0<Unit> function0, FjjWA4N fjjWA4N2, FjjWA4N fjjWA4N3, Continuation<? super BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1> continuation) {
        super(2, continuation);
        this.$trigger = z10;
        this.$rollCompleteSignal = fjjWA4N;
        this.$flipController = dayFlipController;
        this.$config = bonusExtensionConfig;
        this.$onAnimationComplete = function0;
        this.$pillVisible$delegate = fjjWA4N2;
        this.$bonusTextVisible$delegate = fjjWA4N3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1(this.$trigger, this.$rollCompleteSignal, this.$flipController, this.$config, this.$onAnimationComplete, this.$pillVisible$delegate, this.$bonusTextVisible$delegate, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009d  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00aa, code lost:
    
        if (kotlinx.coroutines.VX4rr.aXYSYCVY(60, r9) == r0) goto L32;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L2f
            if (r1 == r6) goto L2b
            if (r1 == r4) goto L27
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lad
        L1a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L22:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L9d
        L27:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7d
        L2b:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L72
        L2f:
            kotlin.ResultKt.throwOnFailure(r10)
            boolean r10 = r9.$trigger
            r1 = 0
            if (r10 != 0) goto L5b
            androidx.compose.runtime.FjjWA4N r10 = r9.$pillVisible$delegate
            net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt.access$BonusTimerExtensionBlock$lambda$4(r10, r5)
            androidx.compose.runtime.FjjWA4N r10 = r9.$bonusTextVisible$delegate
            net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt.access$BonusTimerExtensionBlock$lambda$7(r10, r5)
            androidx.compose.runtime.FjjWA4N r10 = r9.$rollCompleteSignal
            java.lang.Object r10 = r10.getValue()
            kotlinx.coroutines.H8UuVVi r10 = (kotlinx.coroutines.H8UuVVi) r10
            if (r10 == 0) goto L4e
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(r10, r1, r6, r1)
        L4e:
            androidx.compose.runtime.FjjWA4N r10 = r9.$rollCompleteSignal
            r10.setValue(r1)
            net.one97.storefront.view.customviews.bonusextension.DayFlipController r10 = r9.$flipController
            r10.reset()
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L5b:
            kotlinx.coroutines.H8UuVVi r10 = kotlinx.coroutines.RkdvoZ.aXYSYCVY(r1, r6, r1)
            androidx.compose.runtime.FjjWA4N r1 = r9.$rollCompleteSignal
            r1.setValue(r10)
            androidx.compose.runtime.FjjWA4N r1 = r9.$bonusTextVisible$delegate
            net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt.access$BonusTimerExtensionBlock$lambda$7(r1, r6)
            r9.label = r6
            java.lang.Object r10 = r10.rjljd6i(r9)
            if (r10 != r0) goto L72
            goto Lac
        L72:
            r9.label = r4
            r7 = 350(0x15e, double:1.73E-321)
            java.lang.Object r10 = kotlinx.coroutines.VX4rr.aXYSYCVY(r7, r9)
            if (r10 != r0) goto L7d
            goto Lac
        L7d:
            androidx.compose.runtime.FjjWA4N r10 = r9.$bonusTextVisible$delegate
            net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt.access$BonusTimerExtensionBlock$lambda$7(r10, r5)
            androidx.compose.runtime.FjjWA4N r10 = r9.$pillVisible$delegate
            net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt.access$BonusTimerExtensionBlock$lambda$4(r10, r6)
            net.one97.storefront.view.customviews.bonusextension.DayFlipController r10 = r9.$flipController
            net.one97.storefront.view.customviews.bonusextension.BonusExtensionConfig r1 = r9.$config
            java.lang.String r1 = r1.getNewDayDigits()
            r10.trigger(r1)
            r9.label = r3
            r3 = 400(0x190, double:1.976E-321)
            java.lang.Object r10 = kotlinx.coroutines.VX4rr.aXYSYCVY(r3, r9)
            if (r10 != r0) goto L9d
            goto Lac
        L9d:
            kotlin.jvm.functions.Function0<kotlin.Unit> r10 = r9.$onAnimationComplete
            r10.invoke()
            r9.label = r2
            r1 = 60
            java.lang.Object r10 = kotlinx.coroutines.VX4rr.aXYSYCVY(r1, r9)
            if (r10 != r0) goto Lad
        Lac:
            return r0
        Lad:
            net.one97.storefront.view.customviews.bonusextension.DayFlipController r10 = r9.$flipController
            r10.reset()
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.view.customviews.bonusextension.BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((BonusTimerExtensionBlockKt$BonusTimerExtensionBlock$2$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
