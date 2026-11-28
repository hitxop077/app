package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.color.SprintColorDelegate;
import com.paytm.sprint.sdk.sdui.dependencies.CacheService;
import com.paytm.sprint.sdk.sdui.dependencies.HttpClient;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lkotlin/Pair;", "", "Lcom/paytm/sprint/sdk/NetworkErrorType;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lkotlin/Pair;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$fetchNetworkCycle$2$dataDeferred$1", f = "SprintScreenViewModel.kt", i = {}, l = {1363}, m = "invokeSuspend", n = {}, s = {})
public final class SprintScreenViewModel$fetchNetworkCycle$2$dataDeferred$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Pair<? extends String, ? extends NetworkErrorType>>, Object> {
    final /* synthetic */ CacheService $cacheService;
    final /* synthetic */ HttpClient $httpClient;
    final /* synthetic */ SprintModel $model;
    final /* synthetic */ long $timeoutMs;
    int label;
    final /* synthetic */ SprintScreenViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SprintScreenViewModel$fetchNetworkCycle$2$dataDeferred$1(SprintScreenViewModel sprintScreenViewModel, SprintModel sprintModel, HttpClient httpClient, CacheService cacheService, long j10, Continuation<? super SprintScreenViewModel$fetchNetworkCycle$2$dataDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = sprintScreenViewModel;
        this.$model = sprintModel;
        this.$httpClient = httpClient;
        this.$cacheService = cacheService;
        this.$timeoutMs = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SprintScreenViewModel$fetchNetworkCycle$2$dataDeferred$1(this.this$0, this.$model, this.$httpClient, this.$cacheService, this.$timeoutMs, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Pair<? extends String, ? extends NetworkErrorType>> continuation) {
        return invoke2(qLaNltKD, (Continuation<? super Pair<String, ? extends NetworkErrorType>>) continuation);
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
        SprintColorDelegate colorDelegate = this.this$0.getConfig().getColorDelegate();
        boolean zIsDarkMode = colorDelegate != null ? colorDelegate.isDarkMode() : false;
        SprintScreenViewModel sprintScreenViewModel = this.this$0;
        SprintModel sprintModel = this.$model;
        HttpClient httpClient = this.$httpClient;
        CacheService cacheService = this.$cacheService;
        long j10 = this.$timeoutMs;
        this.label = 1;
        Object objFetchNetworkComponent = sprintScreenViewModel.fetchNetworkComponent(sprintModel, false, httpClient, cacheService, j10, zIsDarkMode, this);
        return objFetchNetworkComponent == coroutine_suspended ? coroutine_suspended : objFetchNetworkComponent;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Pair<String, ? extends NetworkErrorType>> continuation) {
        return ((SprintScreenViewModel$fetchNetworkCycle$2$dataDeferred$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
