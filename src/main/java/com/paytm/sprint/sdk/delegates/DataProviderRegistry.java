package com.paytm.sprint.sdk.delegates;

import com.google.android.exoplayer2.WRf.SMGb;
import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.platform.PlatformContext;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0006J\u0010\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0006J\u0016\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006JZ\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0086@¢\u0006\u0002\u0010\u001dJ\u0006\u0010\u001e\u001a\u00020\tJ\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060 R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/paytm/sprint/sdk/delegates/DataProviderRegistry;", "", "<init>", "()V", "providers", "", "", "Lcom/paytm/sprint/sdk/delegates/SprintDataProvider;", "register", "", "provider", "unregister", "key", CJRConstants.KEY_ACTION_GET, "isRegistered", "", "isMethodSupported", "providerKey", "method", "fetch", "Lcom/paytm/sprint/sdk/ResponseResult;", "Lcom/paytm/sprint/sdk/delegates/DataProviderPayload;", "context", "Lcom/paytm/sprint/sdk/platform/PlatformContext;", "args", "", "input", "Lkotlinx/serialization/json/JsonElement;", "source", "(Lcom/paytm/sprint/sdk/platform/PlatformContext;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlinx/serialization/json/JsonElement;Lkotlinx/serialization/json/JsonElement;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "getRegisteredKeys", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DataProviderRegistry {
    public static final DataProviderRegistry INSTANCE = new DataProviderRegistry();
    private static final Map<String, SprintDataProvider> providers = new LinkedHashMap();
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.delegates.DataProviderRegistry$fetch$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.delegates.DataProviderRegistry", f = "DataProviderRegistry.kt", i = {}, l = {71}, m = "fetch", n = {}, s = {})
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
            return DataProviderRegistry.this.fetch(null, null, null, null, null, null, this);
        }
    }

    private DataProviderRegistry() {
    }

    public static /* synthetic */ Object fetch$default(DataProviderRegistry dataProviderRegistry, PlatformContext platformContext, String str, String str2, Map map, JsonElement jsonElement, JsonElement jsonElement2, Continuation continuation, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            jsonElement = null;
        }
        if ((i10 & 32) != 0) {
            jsonElement2 = null;
        }
        return dataProviderRegistry.fetch(platformContext, str, str2, map, jsonElement, jsonElement2, continuation);
    }

    public final void clear() {
        providers.clear();
        SprintLogger.INSTANCE.d("DataProviderRegistry", "Cleared all registrations");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetch(PlatformContext platformContext, String str, String str2, Map<String, String> map, JsonElement jsonElement, JsonElement jsonElement2, Continuation<? super ResponseResult<DataProviderPayload>> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                SprintDataProvider sprintDataProvider = get(str);
                if (sprintDataProvider == null) {
                    return ResponseResult.INSTANCE.failure(new IllegalStateException("DataProvider not registered: " + str + ". Available: " + providers.keySet()));
                }
                Function5<PlatformContext, Map<String, String>, JsonElement, JsonElement, Continuation<? super ResponseResult<DataProviderPayload>>, Object> function5 = sprintDataProvider.getMethodHandlers().get(str2);
                if (function5 == null) {
                    return ResponseResult.INSTANCE.failure(new IllegalArgumentException("Method not supported: " + str2 + " on " + str + ". Available: " + sprintDataProvider.getMethodHandlers().keySet()));
                }
                anonymousClass1.label = 1;
                objInvoke = function5.invoke(platformContext, map, jsonElement, jsonElement2, anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objInvoke);
            }
            return (ResponseResult) objInvoke;
        } catch (Exception e10) {
            return ResponseResult.INSTANCE.failure(e10);
        }
    }

    public final Set<String> getRegisteredKeys() {
        return CollectionsKt.toSet(providers.keySet());
    }

    public final boolean isMethodSupported(String providerKey, String method) {
        Intrinsics.checkNotNullParameter(providerKey, "providerKey");
        Intrinsics.checkNotNullParameter(method, "method");
        SprintDataProvider sprintDataProvider = get(providerKey);
        if (sprintDataProvider == null) {
            return false;
        }
        return sprintDataProvider.getMethodHandlers().containsKey(method);
    }

    public final boolean isRegistered(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return providers.containsKey(key);
    }

    public final void register(SprintDataProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        providers.put(provider.getProviderKey(), provider);
        SprintLogger sprintLogger = SprintLogger.INSTANCE;
        SprintLogger.Level level = SprintLogger.Level.DEBUG;
        if (sprintLogger.isEnabled(level)) {
            sprintLogger.log(level, "DataProviderRegistry", "Registered provider '" + provider.getProviderKey() + "'");
        }
    }

    public final void unregister(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        providers.remove(key);
        SprintLogger sprintLogger = SprintLogger.INSTANCE;
        SprintLogger.Level level = SprintLogger.Level.DEBUG;
        if (sprintLogger.isEnabled(level)) {
            sprintLogger.log(level, "DataProviderRegistry", "Unregistered provider '" + key + "'");
        }
    }

    public final SprintDataProvider get(String key) {
        Intrinsics.checkNotNullParameter(key, SMGb.fmgg);
        return providers.get(key);
    }
}
