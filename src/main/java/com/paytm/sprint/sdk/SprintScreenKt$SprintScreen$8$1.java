package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import kotlin.KotlinNothingValueException;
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
@DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenKt$SprintScreen$8$1", f = "SprintScreen.kt", i = {}, l = {231}, m = "invokeSuspend", n = {}, s = {})
public final class SprintScreenKt$SprintScreen$8$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ SprintScreenViewModel $vm;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SprintScreenKt$SprintScreen$8$1(SprintScreenViewModel sprintScreenViewModel, ActionDispatcher actionDispatcher, Continuation<? super SprintScreenKt$SprintScreen$8$1> continuation) {
        super(2, continuation);
        this.$vm = sprintScreenViewModel;
        this.$actionDispatcher = actionDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SprintScreenKt$SprintScreen$8$1(this.$vm, this.$actionDispatcher, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.Qq2TyU2J hostActionRequests = this.$vm.getHostActionRequests();
            final ActionDispatcher actionDispatcher = this.$actionDispatcher;
            final SprintScreenViewModel sprintScreenViewModel = this.$vm;
            kotlinx.coroutines.flow.JQAVH jqavh = new kotlinx.coroutines.flow.JQAVH() { // from class: com.paytm.sprint.sdk.SprintScreenKt$SprintScreen$8$1.1
                @Override // kotlinx.coroutines.flow.JQAVH
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Action) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(Action action, Continuation<? super Unit> continuation) {
                    Object objDispatch$default = ActionDispatcher.dispatch$default(actionDispatcher, action, null, null, null, sprintScreenViewModel.getBindsValue(), continuation, 14, null);
                    return objDispatch$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDispatch$default : Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (hostActionRequests.collect(jqavh, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((SprintScreenKt$SprintScreen$8$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
