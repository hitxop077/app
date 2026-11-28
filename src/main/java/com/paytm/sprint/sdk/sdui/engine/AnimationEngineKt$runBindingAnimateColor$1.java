package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.AnimationEngineKt", f = "AnimationEngine.kt", i = {2, 2}, l = {691, 695, 699}, m = "runBindingAnimateColor-42QJj7c", n = {"controller", "entry"}, s = {"L$0", "L$1"})
public final class AnimationEngineKt$runBindingAnimateColor$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public AnimationEngineKt$runBindingAnimateColor$1(Continuation<? super AnimationEngineKt$runBindingAnimateColor$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AnimationEngineKt.m359runBindingAnimateColor42QJj7c(null, null, null, 0L, this);
    }
}
