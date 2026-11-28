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
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenKt$SprintScreen$3$1", f = "SprintScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SprintScreenKt$SprintScreen$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ DefaultStateProvider $externalStateProvider;
    final /* synthetic */ SprintModel $model;
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $previousModel$delegate;
    final /* synthetic */ SprintScreenViewModel $vm;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SprintScreenKt$SprintScreen$3$1(DefaultStateProvider defaultStateProvider, SprintModel sprintModel, SprintScreenViewModel sprintScreenViewModel, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super SprintScreenKt$SprintScreen$3$1> continuation) {
        super(2, continuation);
        this.$externalStateProvider = defaultStateProvider;
        this.$model = sprintModel;
        this.$vm = sprintScreenViewModel;
        this.$previousModel$delegate = fjjWA4N;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SprintScreenKt$SprintScreen$3$1(this.$externalStateProvider, this.$model, this.$vm, this.$previousModel$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SprintModel sprintModelSprintScreen$lambda$11 = SprintScreenKt.SprintScreen$lambda$11(this.$previousModel$delegate);
        if (this.$externalStateProvider == null && sprintModelSprintScreen$lambda$11 != null && Intrinsics.areEqual(sprintModelSprintScreen$lambda$11.getLayout(), this.$model.getLayout()) && !Intrinsics.areEqual(sprintModelSprintScreen$lambda$11.getData(), this.$model.getData()) && this.$vm.reloadDataOnlyIfPossible(sprintModelSprintScreen$lambda$11, this.$model)) {
            this.$previousModel$delegate.setValue(this.$model);
            return Unit.INSTANCE;
        }
        this.$vm.loadScreen(this.$model);
        this.$previousModel$delegate.setValue(this.$model);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((SprintScreenKt$SprintScreen$3$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
