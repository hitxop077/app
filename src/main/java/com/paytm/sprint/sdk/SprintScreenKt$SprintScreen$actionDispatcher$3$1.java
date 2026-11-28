package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.sdui.actions.Action;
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
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "action", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ScrollTo;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenKt$SprintScreen$actionDispatcher$3$1", f = "SprintScreen.kt", i = {}, l = {209}, m = "invokeSuspend", n = {}, s = {})
public final class SprintScreenKt$SprintScreen$actionDispatcher$3$1 extends SuspendLambda implements Function2<Action.ScrollTo, Continuation<? super Unit>, Object> {
    final /* synthetic */ SprintScreenViewModel $vm;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SprintScreenKt$SprintScreen$actionDispatcher$3$1(SprintScreenViewModel sprintScreenViewModel, Continuation<? super SprintScreenKt$SprintScreen$actionDispatcher$3$1> continuation) {
        super(2, continuation);
        this.$vm = sprintScreenViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SprintScreenKt$SprintScreen$actionDispatcher$3$1 sprintScreenKt$SprintScreen$actionDispatcher$3$1 = new SprintScreenKt$SprintScreen$actionDispatcher$3$1(this.$vm, continuation);
        sprintScreenKt$SprintScreen$actionDispatcher$3$1.L$0 = obj;
        return sprintScreenKt$SprintScreen$actionDispatcher$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Action.ScrollTo scrollTo, Continuation<? super Unit> continuation) {
        return ((SprintScreenKt$SprintScreen$actionDispatcher$3$1) create(scrollTo, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            Action.ScrollTo scrollTo = (Action.ScrollTo) this.L$0;
            SprintScreenStateHolder stateHolder = this.$vm.getStateHolder();
            this.label = 1;
            if (stateHolder.scrollTo(scrollTo, this) == coroutine_suspended) {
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
}
