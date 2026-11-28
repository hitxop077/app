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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$SprintRichNudgeHost$1$1", f = "DynamicLayout.kt", i = {}, l = {1284, 1285}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$SprintRichNudgeHost$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $firstDisplayConsumed$delegate;
    final /* synthetic */ boolean $showEligible;
    final /* synthetic */ String $showOn;
    final /* synthetic */ androidx.compose.material3.HTDmd $tooltipState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$SprintRichNudgeHost$1$1(String str, boolean z10, androidx.compose.material3.HTDmd hTDmd, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super DynamicLayoutKt$SprintRichNudgeHost$1$1> continuation) {
        super(2, continuation);
        this.$showOn = str;
        this.$showEligible = z10;
        this.$tooltipState = hTDmd;
        this.$firstDisplayConsumed$delegate = fjjWA4N;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$SprintRichNudgeHost$1$1(this.$showOn, this.$showEligible, this.$tooltipState, this.$firstDisplayConsumed$delegate, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
    
        if (androidx.compose.material3.HTDmd.zDWsfFRp(r7, null, r6, 1, null) == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4e
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L42
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.String r7 = r6.$showOn
            java.lang.String r1 = "first_display"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r1)
            if (r7 == 0) goto L53
            boolean r7 = r6.$showEligible
            if (r7 == 0) goto L53
            androidx.compose.runtime.FjjWA4N r7 = r6.$firstDisplayConsumed$delegate
            boolean r7 = com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.access$SprintRichNudgeHost$lambda$135(r7)
            if (r7 != 0) goto L53
            r6.label = r3
            r4 = 48
            java.lang.Object r7 = kotlinx.coroutines.VX4rr.aXYSYCVY(r4, r6)
            if (r7 != r0) goto L42
            goto L4d
        L42:
            androidx.compose.material3.HTDmd r7 = r6.$tooltipState
            r6.label = r2
            r1 = 0
            java.lang.Object r7 = androidx.compose.material3.HTDmd.zDWsfFRp(r7, r1, r6, r3, r1)
            if (r7 != r0) goto L4e
        L4d:
            return r0
        L4e:
            androidx.compose.runtime.FjjWA4N r7 = r6.$firstDisplayConsumed$delegate
            com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt.access$SprintRichNudgeHost$lambda$136(r7, r3)
        L53:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$SprintRichNudgeHost$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$SprintRichNudgeHost$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
