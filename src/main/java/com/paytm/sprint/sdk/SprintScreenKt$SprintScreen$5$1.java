package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.sdui.actions.DefaultStateProvider;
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
@DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenKt$SprintScreen$5$1", f = "SprintScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SprintScreenKt$SprintScreen$5$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ DefaultStateProvider $externalStateProvider;
    final /* synthetic */ SprintScreenViewModel $vm;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SprintScreenKt$SprintScreen$5$1(SprintScreenViewModel sprintScreenViewModel, DefaultStateProvider defaultStateProvider, Continuation<? super SprintScreenKt$SprintScreen$5$1> continuation) {
        super(2, continuation);
        this.$vm = sprintScreenViewModel;
        this.$externalStateProvider = defaultStateProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SprintScreenKt$SprintScreen$5$1(this.$vm, this.$externalStateProvider, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$vm.observeExternalState(this.$externalStateProvider);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((SprintScreenKt$SprintScreen$5$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
