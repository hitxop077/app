package com.paytm.sprint.sdk;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/runtime/IGmZk;", "", "", "<anonymous>", "(Landroidx/compose/runtime/IGmZk;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenKt$RenderTabContent$now$2$1", f = "SprintScreen.kt", i = {0}, l = {1113}, m = "invokeSuspend", n = {"$this$produceState"}, s = {"L$0"})
public final class SprintScreenKt$RenderTabContent$now$2$1 extends SuspendLambda implements Function2<androidx.compose.runtime.IGmZk, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public SprintScreenKt$RenderTabContent$now$2$1(Continuation<? super SprintScreenKt$RenderTabContent$now$2$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SprintScreenKt$RenderTabContent$now$2$1 sprintScreenKt$RenderTabContent$now$2$1 = new SprintScreenKt$RenderTabContent$now$2$1(continuation);
        sprintScreenKt$RenderTabContent$now$2$1.L$0 = obj;
        return sprintScreenKt$RenderTabContent$now$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(androidx.compose.runtime.IGmZk iGmZk, Continuation<? super Unit> continuation) {
        return ((SprintScreenKt$RenderTabContent$now$2$1) create(iGmZk, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002d -> B:12:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x002f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r1 = r5.L$0
            androidx.compose.runtime.IGmZk r1 = (androidx.compose.runtime.IGmZk) r1
            kotlin.ResultKt.throwOnFailure(r6)
            goto L30
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1b:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r5.L$0
            androidx.compose.runtime.IGmZk r6 = (androidx.compose.runtime.IGmZk) r6
            r1 = r6
        L23:
            r5.L$0 = r1
            r5.label = r2
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r6 = kotlinx.coroutines.VX4rr.aXYSYCVY(r3, r5)
            if (r6 != r0) goto L30
            return r0
        L30:
            long r3 = com.paytm.sprint.sdk.platform.TimeUtils_androidKt.currentTimeMillis()
            java.lang.Long r6 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r3)
            r1.setValue(r6)
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.SprintScreenKt$RenderTabContent$now$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
