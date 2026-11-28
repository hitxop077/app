package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.TransitionController$handleBindingChangeColor$2", f = "AnimationEngine.kt", i = {}, l = {258}, m = "invokeSuspend", n = {}, s = {})
public final class TransitionController$handleBindingChangeColor$2 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ TransitionConfig $entry;
    final /* synthetic */ AnimatableProperty $property;
    final /* synthetic */ long $value;
    int label;
    final /* synthetic */ TransitionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransitionController$handleBindingChangeColor$2(TransitionController transitionController, TransitionConfig transitionConfig, AnimatableProperty animatableProperty, long j10, Continuation<? super TransitionController$handleBindingChangeColor$2> continuation) {
        super(2, continuation);
        this.this$0 = transitionController;
        this.$entry = transitionConfig;
        this.$property = animatableProperty;
        this.$value = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransitionController$handleBindingChangeColor$2(this.this$0, this.$entry, this.$property, this.$value, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            TransitionController transitionController = this.this$0;
            TransitionConfig transitionConfig = this.$entry;
            AnimatableProperty animatableProperty = this.$property;
            long j10 = this.$value;
            this.label = 1;
            if (AnimationEngineKt.m359runBindingAnimateColor42QJj7c(transitionController, transitionConfig, animatableProperty, j10, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((TransitionController$handleBindingChangeColor$2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
