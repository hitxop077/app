package com.paytm.sprint.sdk.cache;

import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.sdui.platform.PlatformJsonLoader;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/paytm/sprint/sdk/cache/PlatformJsonLoaderCacheDelegate;", "Lcom/paytm/sprint/sdk/cache/SprintCacheDataDelegate;", "<init>", "()V", "tagToFileNameMap", "", "", "configureTagMapping", "", Item.KEY_TAG, HawkEyeUtils.FILE_NAME, "fetch", "Lcom/paytm/sprint/sdk/ResponseResult;", "Lcom/paytm/sprint/sdk/cache/CacheDataResponse;", "request", "Lcom/paytm/sprint/sdk/cache/CacheRequest;", "(Lcom/paytm/sprint/sdk/cache/CacheRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlatformJsonLoaderCacheDelegate implements SprintCacheDataDelegate {
    public static final PlatformJsonLoaderCacheDelegate INSTANCE = new PlatformJsonLoaderCacheDelegate();
    private static final Map<String, String> tagToFileNameMap = new LinkedHashMap();
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.cache.PlatformJsonLoaderCacheDelegate$fetch$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.cache.PlatformJsonLoaderCacheDelegate", f = "PlatformJsonLoaderCacheDelegate.kt", i = {}, l = {101}, m = "fetch", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlatformJsonLoaderCacheDelegate.this.fetch((CacheRequest) null, this);
        }
    }

    private PlatformJsonLoaderCacheDelegate() {
    }

    public final void configureTagMapping(String tag, String fileName) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        tagToFileNameMap.put(tag, fileName);
    }

    @Override // com.paytm.sprint.sdk.cache.SprintCacheDataDelegate
    public Object fetch(String str, Continuation<? super ResponseResult<CacheDataResponse>> continuation) {
        return SprintCacheDataDelegate.DefaultImpls.fetch(this, str, continuation);
    }

    @Override // com.paytm.sprint.sdk.cache.SprintCacheDataDelegate
    public Object update(CacheRequest cacheRequest, String str, Continuation<? super ResponseResult<Unit>> continuation) {
        return SprintCacheDataDelegate.DefaultImpls.update(this, cacheRequest, str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.sprint.sdk.cache.SprintCacheDataDelegate
    public Object fetch(CacheRequest cacheRequest, Continuation<? super ResponseResult<CacheDataResponse>> continuation) {
        AnonymousClass1 anonymousClass1;
        String url;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objLoadJsonByName = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objLoadJsonByName);
                boolean z10 = cacheRequest.getTag() != null && tagToFileNameMap.containsKey(cacheRequest.getTag());
                if (z10) {
                    String str = tagToFileNameMap.get(cacheRequest.getTag());
                    Intrinsics.checkNotNull(str);
                    url = str;
                } else {
                    if (cacheRequest.getUrl().length() <= 0) {
                        return ResponseResult.INSTANCE.failure(new Exception("No cache available: tag=" + cacheRequest.getTag() + ", url=" + cacheRequest.getUrl()));
                    }
                    url = cacheRequest.getUrl();
                }
                if (!z10 && (StringsKt.startsWith$default(cacheRequest.getUrl(), "http://", false, 2, (Object) null) || StringsKt.startsWith$default(cacheRequest.getUrl(), "https://", false, 2, (Object) null))) {
                    return ResponseResult.INSTANCE.failure(new Exception("No local cache available for network URL: " + cacheRequest.getUrl()));
                }
                PlatformJsonLoader platformJsonLoader = PlatformJsonLoader.INSTANCE;
                anonymousClass1.label = 1;
                objLoadJsonByName = platformJsonLoader.loadJsonByName(url, anonymousClass1);
                if (objLoadJsonByName == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objLoadJsonByName);
            }
            return ResponseResult.INSTANCE.success(new CacheDataResponse((String) objLoadJsonByName, CacheType.BUNDLE));
        } catch (Exception e10) {
            return ResponseResult.INSTANCE.failure(e10);
        }
    }
}
