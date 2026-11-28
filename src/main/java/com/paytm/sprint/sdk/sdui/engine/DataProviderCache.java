package com.paytm.sprint.sdk.sdui.engine;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0007JB\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0007JH\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0007H\u0007J\u0006\u0010\u0013\u001a\u00020\u0011J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/DataProviderCache;", "", "<init>", "()V", p497q7.SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE, "", "", "Lkotlinx/serialization/json/JsonElement;", "cacheKey", "providerKey", "method", "storeAt", "datasourceType", "localScopeId", "requestSignature", CJRConstants.KEY_ACTION_GET, "put", "", "data", "clear", "invalidateForStoreAt", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DataProviderCache {
    public static final int $stable = 8;
    private final Map<String, JsonElement> cache = new LinkedHashMap();

    public static /* synthetic */ String cacheKey$default(DataProviderCache dataProviderCache, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str4 = DataProviderConfigKt.DATASOURCE_TYPE_GLOBAL;
        }
        return dataProviderCache.cacheKey(str, str2, str3, str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6);
    }

    public static /* synthetic */ JsonElement get$default(DataProviderCache dataProviderCache, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str4 = DataProviderConfigKt.DATASOURCE_TYPE_GLOBAL;
        }
        return dataProviderCache.get(str, str2, str3, str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invalidateForStoreAt$lambda$2(String str, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return StringsKt.startsWith$default(it2, str, false, 2, (Object) null);
    }

    public static /* synthetic */ void put$default(DataProviderCache dataProviderCache, String str, String str2, String str3, JsonElement jsonElement, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            str4 = DataProviderConfigKt.DATASOURCE_TYPE_GLOBAL;
        }
        dataProviderCache.put(str, str2, str3, jsonElement, str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    public final String cacheKey(String providerKey, String method, String storeAt, String datasourceType, String localScopeId, String requestSignature) {
        String str;
        Intrinsics.checkNotNullParameter(providerKey, "providerKey");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        Intrinsics.checkNotNullParameter(datasourceType, "datasourceType");
        String str2 = DataProviderConfigKt.DATASOURCE_TYPE_LOCAL;
        if (!Intrinsics.areEqual(datasourceType, DataProviderConfigKt.DATASOURCE_TYPE_LOCAL)) {
            str2 = "api";
            if (!Intrinsics.areEqual(datasourceType, "api")) {
                str2 = DataProviderConfigKt.DATASOURCE_TYPE_GLOBAL;
            }
        } else if (localScopeId != null) {
            String str3 = "local:" + localScopeId;
            if (str3 != null) {
                str2 = str3;
            }
        }
        if (requestSignature != null) {
            str = "|sig:" + requestSignature;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        return storeAt + "::" + str2 + "::" + providerKey + p497q7.SFMiYa.COLON + method + str;
    }

    public final void clear() {
        this.cache.clear();
    }

    public final JsonElement get(String providerKey, String method, String storeAt, String datasourceType, String localScopeId, String requestSignature) {
        Intrinsics.checkNotNullParameter(providerKey, "providerKey");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        Intrinsics.checkNotNullParameter(datasourceType, "datasourceType");
        return this.cache.get(cacheKey(providerKey, method, storeAt, datasourceType, localScopeId, requestSignature));
    }

    public final void invalidateForStoreAt(String storeAt) {
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        final String str = storeAt + "::";
        CollectionsKt.removeAll(this.cache.keySet(), new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DataProviderCache.invalidateForStoreAt$lambda$2(str, (String) obj));
            }
        });
    }

    public final void put(String providerKey, String method, String storeAt, JsonElement data, String datasourceType, String localScopeId, String requestSignature) {
        Intrinsics.checkNotNullParameter(providerKey, "providerKey");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(datasourceType, "datasourceType");
        this.cache.put(cacheKey(providerKey, method, storeAt, datasourceType, localScopeId, requestSignature), data);
    }

    @Deprecated(message = "Use the three-arg overload with storeAt")
    public final JsonElement get(String providerKey, String method) {
        Intrinsics.checkNotNullParameter(providerKey, "providerKey");
        Intrinsics.checkNotNullParameter(method, "method");
        return this.cache.get(providerKey + p497q7.SFMiYa.COLON + method);
    }

    @Deprecated(message = "Use the four-arg overload with storeAt")
    public final void put(String providerKey, String method, JsonElement data) {
        Intrinsics.checkNotNullParameter(providerKey, "providerKey");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(data, "data");
        this.cache.put(providerKey + p497q7.SFMiYa.COLON + method, data);
    }

    @Deprecated(message = "Use the three-arg overload with storeAt for capability-scoped caching")
    public final String cacheKey(String providerKey, String method) {
        Intrinsics.checkNotNullParameter(providerKey, "providerKey");
        Intrinsics.checkNotNullParameter(method, "method");
        return providerKey + p497q7.SFMiYa.COLON + method;
    }
}
