package com.paytm.sprint.sdk.sdui.dependencies;

import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.cache.CacheDataResponse;
import com.paytm.sprint.sdk.cache.CacheRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007J$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/dependencies/CacheService;", "", "fetch", "Lcom/paytm/sprint/sdk/ResponseResult;", "Lcom/paytm/sprint/sdk/cache/CacheDataResponse;", "request", "Lcom/paytm/sprint/sdk/cache/CacheRequest;", "(Lcom/paytm/sprint/sdk/cache/CacheRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", SFConstants.ACTION_UPDATE_CACHE_HOME, "", "jsonBody", "", "(Lcom/paytm/sprint/sdk/cache/CacheRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CacheService {
    Object fetch(CacheRequest cacheRequest, Continuation<? super ResponseResult<CacheDataResponse>> continuation);

    Object updateCache(CacheRequest cacheRequest, String str, Continuation<? super ResponseResult<Unit>> continuation);
}
