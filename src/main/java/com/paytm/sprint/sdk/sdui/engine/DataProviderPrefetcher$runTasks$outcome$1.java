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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderResolveOutcome;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lcom/paytm/sprint/sdk/sdui/engine/DataProviderResolveOutcome;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DataProviderPrefetcher$runTasks$outcome$1", f = "DataProviderPrefetcher.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
public final class DataProviderPrefetcher$runTasks$outcome$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super DataProviderResolveOutcome>, Object> {
    final /* synthetic */ BindsValue $rootBind;
    final /* synthetic */ DataProviderPrefetcher.Task $task;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataProviderPrefetcher$runTasks$outcome$1(DataProviderPrefetcher.Task task, BindsValue bindsValue, Continuation<? super DataProviderPrefetcher$runTasks$outcome$1> continuation) {
        super(2, continuation);
        this.$task = task;
        this.$rootBind = bindsValue;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DataProviderPrefetcher$runTasks$outcome$1(this.$task, this.$rootBind, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        DataProviderResolutionEngine dataProviderResolutionEngine = DataProviderResolutionEngine.INSTANCE;
        ResolvedDataProviderConfig config = this.$task.getConfig();
        BindsValue scope = this.$task.getScope();
        BindsValue bindsValue = this.$rootBind;
        this.label = 1;
        Object objResolveAllSources = dataProviderResolutionEngine.resolveAllSources(config, scope, bindsValue, this);
        return objResolveAllSources == coroutine_suspended ? coroutine_suspended : objResolveAllSources;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super DataProviderResolveOutcome> continuation) {
        return ((DataProviderPrefetcher$runTasks$outcome$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
