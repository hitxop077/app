package com.paytm.sprint.sdk.sdui.engine;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nJ:\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u00052\u0006\u0010\u000e\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nJ2\u0010\u0010\u001a\u00020\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u00052\u0006\u0010\u000e\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0002J:\u0010\u0011\u001a\u00020\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u00052\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0002J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0018H\u0002J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\n*\u0004\u0018\u00010\fH\u0002¨\u0006\u001d"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/DataProviderMergeEngine;", "", "<init>", "()V", "splitItemsByFilter", "", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;", "Lkotlinx/serialization/json/JsonArray;", "items", "sources", "", "mergeResults", "Lkotlinx/serialization/json/JsonElement;", "sourceResults", "unclaimedItems", "originalItems", "mergeByPosition", "mergeByOriginalOrder", "matchesFilter", "", TooltipItemAddressModel.TYPE_ITEM, Ac.RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_FILTER_VALUE, "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderFilter;", "resolveFieldValue", "", "obj", "Lkotlinx/serialization/json/JsonObject;", "matchField", "toFlatList", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DataProviderMergeEngine {
    public static final int $stable = 0;
    public static final DataProviderMergeEngine INSTANCE = new DataProviderMergeEngine();

    private DataProviderMergeEngine() {
    }

    private final boolean matchesFilter(JsonElement item, DataProviderFilter filter) {
        String strResolveFieldValue;
        if (filter == null) {
            return false;
        }
        JsonObject jsonObject = item instanceof JsonObject ? (JsonObject) item : null;
        if (jsonObject == null || (strResolveFieldValue = resolveFieldValue(jsonObject, filter.getMatchField())) == null) {
            return false;
        }
        return filter.getValues().contains(strResolveFieldValue);
    }

    private final JsonArray mergeByOriginalOrder(Map<DataProviderSourceConfig, ? extends JsonElement> sourceResults, JsonArray unclaimedItems, JsonArray originalItems, List<DataProviderSourceConfig> sources) {
        Object next;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(sourceResults.size()));
        Iterator<T> it2 = sourceResults.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            linkedHashMap.put(entry.getKey(), CollectionsKt.toMutableList((Collection) INSTANCE.toFlatList((JsonElement) entry.getValue())));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it3 = originalItems.iterator();
        while (it3.hasNext()) {
            JsonElement jsonElement = (JsonElement) it3.next();
            Iterator<T> it4 = sources.iterator();
            do {
                if (!it4.hasNext()) {
                    next = null;
                    break;
                }
                next = it4.next();
            } while (!INSTANCE.matchesFilter(jsonElement, ((DataProviderSourceConfig) next).getFilter()));
            DataProviderSourceConfig dataProviderSourceConfig = (DataProviderSourceConfig) next;
            if (dataProviderSourceConfig != null) {
                List list = (List) linkedHashMap.get(dataProviderSourceConfig);
                if (list != null) {
                    List list2 = list;
                    if (!list2.isEmpty()) {
                        arrayList.addAll(list2);
                        list.clear();
                    }
                }
            } else {
                arrayList.add(jsonElement);
            }
        }
        Iterator it5 = linkedHashMap.values().iterator();
        while (it5.hasNext()) {
            arrayList.addAll((List) it5.next());
        }
        return new JsonArray(arrayList);
    }

    private final JsonArray mergeByPosition(Map<DataProviderSourceConfig, ? extends JsonElement> sourceResults, JsonArray unclaimedItems, List<DataProviderSourceConfig> sources) {
        List listSortedWith = CollectionsKt.sortedWith(sources, new Comparator() { // from class: com.paytm.sprint.sdk.sdui.engine.DataProviderMergeEngine$mergeByPosition$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                Integer position = ((DataProviderSourceConfig) t10).getPosition();
                int iIntValue = IntCompanionObject.MAX_VALUE;
                Integer numValueOf = Integer.valueOf(position != null ? position.intValue() : Integer.MAX_VALUE);
                Integer position2 = ((DataProviderSourceConfig) t11).getPosition();
                if (position2 != null) {
                    iIntValue = position2.intValue();
                }
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iIntValue));
            }
        });
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listSortedWith.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList, INSTANCE.toFlatList(sourceResults.get((DataProviderSourceConfig) it2.next())));
        }
        return new JsonArray(CollectionsKt.plus((Collection) arrayList, (Iterable) unclaimedItems));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlinx.serialization.json.JsonObject] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12, types: [kotlinx.serialization.json.JsonElement] */
    /* JADX WARN: Type inference failed for: r8v8, types: [kotlinx.serialization.json.JsonElement] */
    /* JADX WARN: Type inference failed for: r8v9 */
    private final String resolveFieldValue(JsonObject obj, String matchField) {
        Integer intOrNull;
        String string = StringsKt.trim((CharSequence) StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.removeSuffix(StringsKt.removePrefix(matchField, (CharSequence) "{"), (CharSequence) "}"), (CharSequence) "item."), (CharSequence) "$item.")).toString();
        if (string.length() == 0) {
            return null;
        }
        for (String str : StringsKt.split$default((CharSequence) string, new String[]{"."}, false, 0, 6, (Object) null)) {
            if (!(obj instanceof JsonObject)) {
                if ((obj instanceof JsonArray) && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
                    obj = (JsonElement) CollectionsKt.getOrNull((List) obj, intOrNull.intValue());
                    if (obj == 0) {
                    }
                }
                return null;
            }
            obj = (JsonElement) ((JsonObject) obj).get(str);
            if (obj == 0) {
                return null;
            }
        }
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return Db.JQAVH.dUI84(jsonPrimitive);
        }
        return null;
    }

    private final List<JsonElement> toFlatList(JsonElement jsonElement) {
        if (jsonElement instanceof JsonArray) {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            Iterator it2 = ((JsonArray) jsonElement).iterator();
            while (it2.hasNext()) {
                listCreateListBuilder.add((JsonElement) it2.next());
            }
            return CollectionsKt.build(listCreateListBuilder);
        }
        if (jsonElement instanceof JsonObject) {
            return CollectionsKt.listOf(jsonElement);
        }
        if (jsonElement instanceof JsonPrimitive) {
            return CollectionsKt.listOf(jsonElement);
        }
        return jsonElement == null ? CollectionsKt.emptyList() : CollectionsKt.emptyList();
    }

    public final JsonElement mergeResults(Map<DataProviderSourceConfig, ? extends JsonElement> sourceResults, JsonArray unclaimedItems, JsonArray originalItems, List<DataProviderSourceConfig> sources) {
        Intrinsics.checkNotNullParameter(sourceResults, "sourceResults");
        Intrinsics.checkNotNullParameter(unclaimedItems, "unclaimedItems");
        Intrinsics.checkNotNullParameter(sources, "sources");
        if (sources.size() == 1 && sources.get(0).getFilter() == null && (originalItems == null || originalItems.isEmpty())) {
            JsonElement jsonElement = (JsonElement) CollectionsKt.firstOrNull(sourceResults.values());
            return jsonElement == null ? new JsonArray(CollectionsKt.emptyList()) : jsonElement;
        }
        List<DataProviderSourceConfig> list = sources;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                if (((DataProviderSourceConfig) it2.next()).getPosition() != null) {
                    return mergeByPosition(sourceResults, unclaimedItems, sources);
                }
            }
        }
        if (originalItems == null) {
            originalItems = new JsonArray(CollectionsKt.emptyList());
        }
        return mergeByOriginalOrder(sourceResults, unclaimedItems, originalItems, sources);
    }

    public final Map<DataProviderSourceConfig, JsonArray> splitItemsByFilter(JsonArray items, List<DataProviderSourceConfig> sources) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(sources, "sources");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = items.iterator();
        while (true) {
            Object obj = null;
            if (!it2.hasNext()) {
                break;
            }
            JsonElement jsonElement = (JsonElement) it2.next();
            for (Object obj2 : sources) {
                if (INSTANCE.matchesFilter(jsonElement, ((DataProviderSourceConfig) obj2).getFilter())) {
                    obj = obj2;
                    break;
                }
            }
            DataProviderSourceConfig dataProviderSourceConfig = (DataProviderSourceConfig) obj;
            if (dataProviderSourceConfig != null) {
                Object arrayList2 = linkedHashMap.get(dataProviderSourceConfig);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(dataProviderSourceConfig, arrayList2);
                }
                ((List) arrayList2).add(jsonElement);
            } else {
                arrayList.add(jsonElement);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put((DataProviderSourceConfig) entry.getKey(), new JsonArray((List) entry.getValue()));
        }
        linkedHashMap2.put(null, new JsonArray(arrayList));
        return linkedHashMap2;
    }
}
