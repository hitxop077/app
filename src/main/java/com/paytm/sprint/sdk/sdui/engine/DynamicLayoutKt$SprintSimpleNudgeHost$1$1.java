package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$SprintSimpleNudgeHost$1$1", f = "DynamicLayout.kt", i = {}, l = {1430, 1433}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$SprintSimpleNudgeHost$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ Long $cooldownMs;
    final /* synthetic */ androidx.compose.runtime.AjKBk $displayCount$delegate;
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $firstAutoConsumed$delegate;
    final /* synthetic */ androidx.compose.runtime.Wg91SLQ $lastDismissedMs$delegate;
    final /* synthetic */ int $maxCount;
    final /* synthetic */ boolean $showEligible;
    final /* synthetic */ SimpleNudgeShowMode $showMode;
    final /* synthetic */ androidx.compose.material3.HTDmd $tooltipState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$SprintSimpleNudgeHost$1$1(SimpleNudgeShowMode simpleNudgeShowMode, androidx.compose.material3.HTDmd hTDmd, boolean z10, int i10, Long l10, androidx.compose.runtime.AjKBk ajKBk, androidx.compose.runtime.Wg91SLQ wg91SLQ, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super DynamicLayoutKt$SprintSimpleNudgeHost$1$1> continuation) {
        super(2, continuation);
        this.$showMode = simpleNudgeShowMode;
        this.$tooltipState = hTDmd;
        this.$showEligible = z10;
        this.$maxCount = i10;
        this.$cooldownMs = l10;
        this.$displayCount$delegate = ajKBk;
        this.$lastDismissedMs$delegate = wg91SLQ;
        this.$firstAutoConsumed$delegate = fjjWA4N;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$SprintSimpleNudgeHost$1$1(this.$showMode, this.$tooltipState, this.$showEligible, this.$maxCount, this.$cooldownMs, this.$displayCount$delegate, this.$lastDismissedMs$delegate, this.$firstAutoConsumed$delegate, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0088, code lost:
    
        if (androidx.compose.material3.HTDmd.zDWsfFRp(r8, null, r7, 1, null) == r0) goto L41;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r8)
            goto L8b
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L1f:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r7.$showEligible
            int r1 = r7.$maxCount
            java.lang.Long r4 = r7.$cooldownMs
            androidx.compose.runtime.AjKBk r5 = r7.$displayCount$delegate
            androidx.compose.runtime.Wg91SLQ r6 = r7.$lastDismissedMs$delegate
            boolean r8 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.access$SprintSimpleNudgeHost$canShowNow(r8, r1, r4, r5, r6)
            if (r8 != 0) goto L35
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L35:
            com.paytm.sprint.sdk.sdui.engine.SimpleNudgeShowMode r8 = r7.$showMode
            com.paytm.sprint.sdk.sdui.engine.SimpleNudgeShowMode r1 = com.paytm.sprint.sdk.sdui.engine.SimpleNudgeShowMode.FIRST_DISPLAY
            if (r8 == r1) goto L43
            com.paytm.sprint.sdk.sdui.engine.SimpleNudgeShowMode r4 = com.paytm.sprint.sdk.sdui.engine.SimpleNudgeShowMode.ON_APPEAR
            if (r8 != r4) goto L40
            goto L43
        L40:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L43:
            if (r8 != r1) goto L50
            androidx.compose.runtime.FjjWA4N r8 = r7.$firstAutoConsumed$delegate
            boolean r8 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.access$SprintSimpleNudgeHost$lambda$154(r8)
            if (r8 == 0) goto L50
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L50:
            r7.label = r3
            r4 = 48
            java.lang.Object r8 = kotlinx.coroutines.VX4rr.aXYSYCVY(r4, r7)
            if (r8 != r0) goto L5b
            goto L8a
        L5b:
            boolean r8 = r7.$showEligible
            int r1 = r7.$maxCount
            java.lang.Long r4 = r7.$cooldownMs
            androidx.compose.runtime.AjKBk r5 = r7.$displayCount$delegate
            androidx.compose.runtime.Wg91SLQ r6 = r7.$lastDismissedMs$delegate
            boolean r8 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.access$SprintSimpleNudgeHost$canShowNow(r8, r1, r4, r5, r6)
            if (r8 != 0) goto L6e
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L6e:
            com.paytm.sprint.sdk.sdui.engine.SimpleNudgeShowMode r8 = r7.$showMode
            com.paytm.sprint.sdk.sdui.engine.SimpleNudgeShowMode r1 = com.paytm.sprint.sdk.sdui.engine.SimpleNudgeShowMode.FIRST_DISPLAY
            if (r8 != r1) goto L7f
            androidx.compose.runtime.FjjWA4N r8 = r7.$firstAutoConsumed$delegate
            boolean r8 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.access$SprintSimpleNudgeHost$lambda$154(r8)
            if (r8 == 0) goto L7f
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L7f:
            androidx.compose.material3.HTDmd r8 = r7.$tooltipState
            r7.label = r2
            r1 = 0
            java.lang.Object r8 = androidx.compose.material3.HTDmd.zDWsfFRp(r8, r1, r7, r3, r1)
            if (r8 != r0) goto L8b
        L8a:
            return r0
        L8b:
            com.paytm.sprint.sdk.sdui.engine.SimpleNudgeShowMode r8 = r7.$showMode
            com.paytm.sprint.sdk.sdui.engine.SimpleNudgeShowMode r0 = com.paytm.sprint.sdk.sdui.engine.SimpleNudgeShowMode.FIRST_DISPLAY
            if (r8 != r0) goto L96
            androidx.compose.runtime.FjjWA4N r8 = r7.$firstAutoConsumed$delegate
            com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.access$SprintSimpleNudgeHost$lambda$155(r8, r3)
        L96:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$SprintSimpleNudgeHost$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$SprintSimpleNudgeHost$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
