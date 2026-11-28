package com.paytm.sprint.sdk.widget;

import com.paytm.sprint.sdk.sdui.actions.DefaultStateProvider;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.widget.SprintWidgetComposableKt$SprintWidget$4$1", f = "SprintWidgetComposable.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
public final class SprintWidgetComposableKt$SprintWidget$4$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ BindsValue $binds;
    final /* synthetic */ DefaultStateProvider $stateProvider;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SprintWidgetComposableKt$SprintWidget$4$1(DefaultStateProvider defaultStateProvider, BindsValue bindsValue, Continuation<? super SprintWidgetComposableKt$SprintWidget$4$1> continuation) {
        super(2, continuation);
        this.$stateProvider = defaultStateProvider;
        this.$binds = bindsValue;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SprintWidgetComposableKt$SprintWidget$4$1(this.$stateProvider, this.$binds, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            CWlPQz9u stateVersion = this.$stateProvider.getStateVersion();
            final BindsValue bindsValue = this.$binds;
            final DefaultStateProvider defaultStateProvider = this.$stateProvider;
            JQAVH jqavh = new JQAVH() { // from class: com.paytm.sprint.sdk.widget.SprintWidgetComposableKt$SprintWidget$4$1.1
                @Override // kotlinx.coroutines.flow.JQAVH
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit(((Number) obj2).longValue(), (Continuation<? super Unit>) continuation);
                }

                public final Object emit(long j10, Continuation<? super Unit> continuation) {
                    SprintWidgetStateSyncKt.mergeWidgetState(bindsValue, (Map) defaultStateProvider.getStateFlow().getValue());
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (stateVersion.collect(jqavh, this) == coroutine_suspended) {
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
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((SprintWidgetComposableKt$SprintWidget$4$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
