package com.paytm.sprint.sdk.sdui.engine;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$TransitionsWrapper$16$1", f = "DynamicLayout.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$TransitionsWrapper$16$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ TransitionController $controller;
    final /* synthetic */ boolean $listItemVisible;
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $prevListItemVisible$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$TransitionsWrapper$16$1(TransitionController transitionController, boolean z10, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super DynamicLayoutKt$TransitionsWrapper$16$1> continuation) {
        super(2, continuation);
        this.$controller = transitionController;
        this.$listItemVisible = z10;
        this.$prevListItemVisible$delegate = fjjWA4N;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$TransitionsWrapper$16$1(this.$controller, this.$listItemVisible, this.$prevListItemVisible$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TransitionController transitionController = this.$controller;
        if (transitionController == null) {
            return Unit.INSTANCE;
        }
        List<TransitionConfig> entries = transitionController.getEntries();
        if (!(entries instanceof Collection) || !entries.isEmpty()) {
            Iterator<T> it2 = entries.iterator();
            while (it2.hasNext()) {
                TransitionTrigger trigger = ((TransitionConfig) it2.next()).getTrigger();
                TransitionTrigger transitionTrigger = TransitionTrigger.OnVisibilityChange;
                if (trigger == transitionTrigger) {
                    if (DynamicLayoutKt.TransitionsWrapper$lambda$72(this.$prevListItemVisible$delegate) == null) {
                        this.$prevListItemVisible$delegate.setValue(Boxing.boxBoolean(this.$listItemVisible));
                        return Unit.INSTANCE;
                    }
                    if (!Intrinsics.areEqual(DynamicLayoutKt.TransitionsWrapper$lambda$72(this.$prevListItemVisible$delegate), Boxing.boxBoolean(this.$listItemVisible))) {
                        AnimationEngineKt.fireTrigger(transitionController, transitionTrigger);
                        this.$prevListItemVisible$delegate.setValue(Boxing.boxBoolean(this.$listItemVisible));
                    }
                    return Unit.INSTANCE;
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$TransitionsWrapper$16$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
