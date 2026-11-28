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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderText$displayedText$3$1$1", f = "DynamicLayout.kt", i = {}, l = {2151, 2152}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderText$displayedText$3$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $contentDurationMs;
    final /* synthetic */ int $targetLength;
    final /* synthetic */ androidx.compose.animation.core.MY3jR $typingLength;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$RenderText$displayedText$3$1$1(androidx.compose.animation.core.MY3jR mY3jR, int i10, int i11, Continuation<? super DynamicLayoutKt$RenderText$displayedText$3$1$1> continuation) {
        super(2, continuation);
        this.$typingLength = mY3jR;
        this.$targetLength = i10;
        this.$contentDurationMs = i11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderText$displayedText$3$1$1(this.$typingLength, this.$targetLength, this.$contentDurationMs, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        if (androidx.compose.animation.core.MY3jR.osx7Pl0E(r4, r5, r6, null, null, r12, 12, null) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L1e
            if (r1 == r2) goto L1a
            if (r1 != r3) goto L12
            kotlin.ResultKt.throwOnFailure(r13)
            goto L55
        L12:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1a:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L31
        L1e:
            kotlin.ResultKt.throwOnFailure(r13)
            androidx.compose.animation.core.MY3jR r13 = r12.$typingLength
            r1 = 0
            java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
            r12.label = r2
            java.lang.Object r13 = r13.n84TFkA9(r1, r12)
            if (r13 != r0) goto L31
            goto L54
        L31:
            androidx.compose.animation.core.MY3jR r4 = r12.$typingLength
            int r13 = r12.$targetLength
            float r13 = (float) r13
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r13)
            int r13 = r12.$contentDurationMs
            androidx.compose.animation.core.ItX6BnZf r1 = androidx.compose.animation.core.ZKBAd.ivfTYNl()
            r2 = 0
            r6 = 0
            androidx.compose.animation.core.AjKBk r6 = androidx.compose.animation.core.JQAVH.uYRSwDm(r13, r6, r1, r3, r2)
            r12.label = r3
            r7 = 0
            r8 = 0
            r10 = 12
            r11 = 0
            r9 = r12
            java.lang.Object r13 = androidx.compose.animation.core.MY3jR.osx7Pl0E(r4, r5, r6, r7, r8, r9, r10, r11)
            if (r13 != r0) goto L55
        L54:
            return r0
        L55:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderText$displayedText$3$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$RenderText$displayedText$3$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
