package com.paytm.sprint.sdk.cache;

import com.paytm.sprint.sdk.ResponseResult;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.VI3TfJlk;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\fJ \u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0010H\u0016J$\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/paytm/sprint/sdk/cache/SprintCacheDataDelegateCallback;", "Lcom/paytm/sprint/sdk/cache/SprintCacheDataDelegate;", "<init>", "()V", "fetch", "", "request", "Lcom/paytm/sprint/sdk/cache/CacheRequest;", "callback", "Lcom/paytm/sprint/sdk/cache/CacheDataCallback;", "Lcom/paytm/sprint/sdk/ResponseResult;", "Lcom/paytm/sprint/sdk/cache/CacheDataResponse;", "(Lcom/paytm/sprint/sdk/cache/CacheRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", SFMiYa.PARAM_TYPE_UPDATE, "jsonBody", "", "Lcom/paytm/sprint/sdk/cache/CacheUpdateCallback;", "(Lcom/paytm/sprint/sdk/cache/CacheRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SprintCacheDataDelegateCallback implements SprintCacheDataDelegate {
    public static final int $stable = 0;

    public static /* synthetic */ Object fetch$suspendImpl(SprintCacheDataDelegateCallback sprintCacheDataDelegateCallback, CacheRequest cacheRequest, Continuation<? super ResponseResult<CacheDataResponse>> continuation) throws Throwable {
        final VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        sprintCacheDataDelegateCallback.fetch(cacheRequest, new CacheDataCallback() { // from class: com.paytm.sprint.sdk.cache.SprintCacheDataDelegateCallback$fetch$2$1
            @Override // com.paytm.sprint.sdk.cache.CacheDataCallback
            public void onError(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                if (vI3TfJlk.isActive()) {
                    kotlinx.coroutines.SFMiYa sFMiYa = vI3TfJlk;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(ResponseResult.INSTANCE.failure(error)));
                }
            }

            @Override // com.paytm.sprint.sdk.cache.CacheDataCallback
            public void onSuccess(CacheDataResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                if (vI3TfJlk.isActive()) {
                    kotlinx.coroutines.SFMiYa sFMiYa = vI3TfJlk;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(ResponseResult.INSTANCE.success(response)));
                }
            }
        });
        vI3TfJlk.wtGiK9b(new Function1<Throwable, Unit>() { // from class: com.paytm.sprint.sdk.cache.SprintCacheDataDelegateCallback$fetch$2$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
            }
        });
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public static /* synthetic */ Object update$suspendImpl(SprintCacheDataDelegateCallback sprintCacheDataDelegateCallback, CacheRequest cacheRequest, String str, Continuation<? super ResponseResult<Unit>> continuation) throws Throwable {
        final VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        sprintCacheDataDelegateCallback.update(cacheRequest, str, new CacheUpdateCallback() { // from class: com.paytm.sprint.sdk.cache.SprintCacheDataDelegateCallback$update$2$1
            @Override // com.paytm.sprint.sdk.cache.CacheUpdateCallback
            public void onError(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                if (vI3TfJlk.isActive()) {
                    kotlinx.coroutines.SFMiYa sFMiYa = vI3TfJlk;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(ResponseResult.INSTANCE.failure(error)));
                }
            }

            @Override // com.paytm.sprint.sdk.cache.CacheUpdateCallback
            public void onSuccess(Unit unit) {
                Intrinsics.checkNotNullParameter(unit, "unit");
                if (vI3TfJlk.isActive()) {
                    kotlinx.coroutines.SFMiYa sFMiYa = vI3TfJlk;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(ResponseResult.INSTANCE.success(unit)));
                }
            }
        });
        vI3TfJlk.wtGiK9b(new Function1<Throwable, Unit>() { // from class: com.paytm.sprint.sdk.cache.SprintCacheDataDelegateCallback$update$2$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
            }
        });
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    @Override // com.paytm.sprint.sdk.cache.SprintCacheDataDelegate
    public Object fetch(CacheRequest cacheRequest, Continuation<? super ResponseResult<CacheDataResponse>> continuation) {
        return fetch$suspendImpl(this, cacheRequest, continuation);
    }

    public abstract void fetch(CacheRequest request, CacheDataCallback callback);

    @Override // com.paytm.sprint.sdk.cache.SprintCacheDataDelegate
    public Object update(CacheRequest cacheRequest, String str, Continuation<? super ResponseResult<Unit>> continuation) {
        return update$suspendImpl(this, cacheRequest, str, continuation);
    }

    @Override // com.paytm.sprint.sdk.cache.SprintCacheDataDelegate
    public Object fetch(String str, Continuation<? super ResponseResult<CacheDataResponse>> continuation) {
        return SprintCacheDataDelegate.DefaultImpls.fetch(this, str, continuation);
    }

    public void update(CacheRequest request, String jsonBody, CacheUpdateCallback callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onSuccess(Unit.INSTANCE);
    }
}
