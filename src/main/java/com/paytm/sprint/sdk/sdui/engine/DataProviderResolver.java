package com.paytm.sprint.sdk.sdui.engine;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0002J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH\u0002J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH\u0002J\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r¨\u0006\u0015"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/DataProviderResolver;", "", "<init>", "()V", "resolve", "Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;", "templateConfig", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderConfig;", "bindValue", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "resolvePrefetchFlag", "", "rawPrefetch", "", "resolveSource", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;", "source", "resolveFilter", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderFilter;", "normalizeAbsoluteStoreAt", "storeAt", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DataProviderResolver {
    public static final int $stable = 0;
    public static final DataProviderResolver INSTANCE = new DataProviderResolver();

    private DataProviderResolver() {
    }

    private final DataProviderFilter resolveFilter(DataProviderSourceConfig source, BindsValue bindValue) {
        String filterTemplate = source.getFilterTemplate();
        if (filterTemplate == null) {
            return source.getFilter();
        }
        JsonElement jsonElementResolveToJsonElement = bindValue.resolveToJsonElement(filterTemplate);
        if (!(jsonElementResolveToJsonElement instanceof JsonObject)) {
            return source.getFilter();
        }
        Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(((JsonObject) jsonElementResolveToJsonElement).entrySet());
        if (entry == null) {
            return source.getFilter();
        }
        Object value = entry.getValue();
        JsonArray jsonArray = value instanceof JsonArray ? (JsonArray) value : null;
        if (jsonArray == null) {
            return source.getFilter();
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : jsonArray) {
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            String strDUI84 = jsonPrimitive != null ? Db.JQAVH.dUI84(jsonPrimitive) : null;
            if (strDUI84 != null) {
                arrayList.add(strDUI84);
            }
        }
        return arrayList.isEmpty() ? source.getFilter() : new DataProviderFilter((String) entry.getKey(), arrayList);
    }

    private final boolean resolvePrefetchFlag(String rawPrefetch, BindsValue bindValue) {
        String string = StringsKt.trim((CharSequence) rawPrefetch).toString();
        if (string.length() == 0 || StringsKt.equals(string, SDKConstants.FALSE, true)) {
            return false;
        }
        if (StringsKt.equals(string, "true", true)) {
            return true;
        }
        return StringsKt.equals(StringsKt.trim((CharSequence) bindValue.resolveString(string)).toString(), "true", true);
    }

    private final DataProviderSourceConfig resolveSource(DataProviderSourceConfig source, BindsValue bindValue) {
        String string = StringsKt.trim((CharSequence) bindValue.resolveString(source.getMethod())).toString();
        if (StringsKt.isBlank(string)) {
            return null;
        }
        DataProviderFilter dataProviderFilterResolveFilter = resolveFilter(source, bindValue);
        if (dataProviderFilterResolveFilter == null) {
            dataProviderFilterResolveFilter = source.getFilter();
        }
        return DataProviderSourceConfig.copy$default(source, null, string, null, null, null, null, null, null, null, dataProviderFilterResolveFilter, null, null, 2557, null);
    }

    public final String normalizeAbsoluteStoreAt(String storeAt) {
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        String string = StringsKt.trim((CharSequence) storeAt).toString();
        if (StringsKt.startsWith$default(string, "$", false, 2, (Object) null)) {
            return string;
        }
        return "$.resolved." + string;
    }

    public final ResolvedDataProviderConfig resolve(DataProviderConfig templateConfig, BindsValue bindValue) {
        Intrinsics.checkNotNullParameter(templateConfig, "templateConfig");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        String string = StringsKt.trim((CharSequence) bindValue.resolveString(templateConfig.getStoreAt())).toString();
        if (StringsKt.isBlank(string)) {
            return null;
        }
        List<DataProviderSourceConfig> sources = templateConfig.getSources();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = sources.iterator();
        while (it2.hasNext()) {
            DataProviderSourceConfig dataProviderSourceConfigResolveSource = INSTANCE.resolveSource((DataProviderSourceConfig) it2.next(), bindValue);
            if (dataProviderSourceConfigResolveSource != null) {
                arrayList.add(dataProviderSourceConfigResolveSource);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new ResolvedDataProviderConfig(arrayList, normalizeAbsoluteStoreAt(string), templateConfig.getRenderMode(), templateConfig.getShimmer(), templateConfig.getTtl(), resolvePrefetchFlag(templateConfig.getPrefetch(), bindValue));
    }
}
