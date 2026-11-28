package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1", f = "DynamicLayout.kt", i = {}, l = {7132}, m = "onPostFling-RZ2iAVY", n = {}, s = {})
public final class DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$1(DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1 dynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1, Continuation<? super DynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1$onPostFling$1> continuation) {
        super(continuation);
        this.this$0 = dynamicLayoutKt$RenderCollapsingLayout$nestedScroll$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo76onPostFlingRZ2iAVY(0L, 0L, this);
    }
}
