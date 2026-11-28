package com.paytm.sprint.sdk.cache;

import com.paytm.sprint.sdk.ResponseResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/paytm/sprint/sdk/cache/SprintCacheDataDelegate;", "", "fetch", "Lcom/paytm/sprint/sdk/ResponseResult;", "Lcom/paytm/sprint/sdk/cache/CacheDataResponse;", "request", "Lcom/paytm/sprint/sdk/cache/CacheRequest;", "(Lcom/paytm/sprint/sdk/cache/CacheRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", SFMiYa.PARAM_TYPE_UPDATE, "", "jsonBody", "(Lcom/paytm/sprint/sdk/cache/CacheRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SprintCacheDataDelegate {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Object fetch(SprintCacheDataDelegate sprintCacheDataDelegate, String str, Continuation<? super ResponseResult<CacheDataResponse>> continuation) {
            return sprintCacheDataDelegate.fetch(new CacheRequest(str, null, MapsKt.emptyMap()), continuation);
        }

        public static Object update(SprintCacheDataDelegate sprintCacheDataDelegate, CacheRequest cacheRequest, String str, Continuation<? super ResponseResult<Unit>> continuation) {
            return ResponseResult.INSTANCE.success(Unit.INSTANCE);
        }
    }

    Object fetch(CacheRequest cacheRequest, Continuation<? super ResponseResult<CacheDataResponse>> continuation);

    Object fetch(String str, Continuation<? super ResponseResult<CacheDataResponse>> continuation);

    Object update(CacheRequest cacheRequest, String str, Continuation<? super ResponseResult<Unit>> continuation);
}
