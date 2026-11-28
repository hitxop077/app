package com.paytm.sprint.sdk.debug;

import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007J\u001e\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0002J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001Jz\u0010\u0015\u001a\u00020\u00162\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00182 \u0010\u0019\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00180\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b2\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001d2\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0018J0\u0010 \u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u00012\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u001f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/paytm/sprint/sdk/debug/StateTabSnapshotBuilder;", "", "<init>", "()V", "MAX_PREVIEW_LENGTH", "", "GROUP_STATE", "", "GROUP_OTHER", "GROUP_ORDER", "", "getGROUP_ORDER", "()Ljava/util/List;", "groupFor", "key", "preview", "Lkotlin/Pair;", "value", "truncate", "s", "normalize", "build", "Lcom/paytm/sprint/sdk/debug/StateTabSnapshot;", "state", "", "forms", "initialStateKeys", "", "boundValue", "Lkotlin/Function1;", "previous", "INITIAL_PREFIX", "isDivergent", "", "providerValue", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StateTabSnapshotBuilder {
    public static final String GROUP_STATE = "state";
    private static final String INITIAL_PREFIX = "\u0000initialState.";
    public static final int MAX_PREVIEW_LENGTH = 60;
    public static final StateTabSnapshotBuilder INSTANCE = new StateTabSnapshotBuilder();
    public static final String GROUP_OTHER = "other";
    private static final List<String> GROUP_ORDER = CollectionsKt.listOf((Object[]) new String[]{"sprintuistate", "state", "user_pref", "dataProvider", GROUP_OTHER});
    public static final int $stable = 8;

    private StateTabSnapshotBuilder() {
    }

    private final boolean isDivergent(String key, Object providerValue, Function1<? super String, ? extends Object> boundValue) {
        Object obj = null;
        Iterator it2 = (StringsKt.startsWith$default(key, "state.", false, 2, (Object) null) ? CollectionsKt.listOf((Object[]) new String[]{key, StringsKt.removePrefix(key, (CharSequence) "state.")}) : CollectionsKt.listOf(key)).iterator();
        while (it2.hasNext()) {
            Object objInvoke = boundValue.invoke((String) it2.next());
            if (objInvoke != null) {
                obj = objInvoke;
                break;
            }
        }
        if (obj == null) {
            return false;
        }
        return !Intrinsics.areEqual(normalize(obj), normalize(providerValue));
    }

    private final String truncate(String s10) {
        if (s10.length() <= 60) {
            return s10;
        }
        return StringsKt.take(s10, 60) + "…";
    }

    public final List<String> getGROUP_ORDER() {
        return GROUP_ORDER;
    }

    public final String groupFor(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) key, '.', 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            return "state";
        }
        String strSubstring = key.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return GROUP_ORDER.contains(strSubstring) ? strSubstring : GROUP_OTHER;
    }

    public final String normalize(Object value) {
        if (value == null || Intrinsics.areEqual(value, JsonNull.INSTANCE)) {
            return null;
        }
        if (value instanceof JsonPrimitive) {
            return ((JsonPrimitive) value).dUI84();
        }
        return value instanceof JsonElement ? ((JsonElement) value).toString() : value.toString();
    }

    public final Pair<String, String> preview(Object value) {
        if (value == null || Intrinsics.areEqual(value, JsonNull.INSTANCE)) {
            return TuplesKt.to(SFMiYa.ORDER_SUMMARY_STATUS_NULL, "[null]");
        }
        if (value instanceof Boolean) {
            return TuplesKt.to(String.valueOf(((Boolean) value).booleanValue()), "[bool]");
        }
        if ((value instanceof Integer) || (value instanceof Long) || (value instanceof Short) || (value instanceof Byte)) {
            return TuplesKt.to(value.toString(), "[int]");
        }
        if ((value instanceof Float) || (value instanceof Double)) {
            return TuplesKt.to(value.toString(), "[num]");
        }
        if (value instanceof JsonObject) {
            return TuplesKt.to("{object, " + ((JsonObject) value).size() + " keys}", "[json]");
        }
        if (value instanceof JsonArray) {
            return TuplesKt.to("[array, " + ((JsonArray) value).size() + "]", "[json]");
        }
        if (value instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) value;
            return TuplesKt.to(truncate(jsonPrimitive.dUI84()), jsonPrimitive.qLLw0g() ? null : "[json]");
        }
        if (value instanceof Map) {
            return TuplesKt.to("{map, " + ((Map) value).size() + " keys}", "[map]");
        }
        if (value instanceof Collection) {
            return TuplesKt.to("[list, " + ((Collection) value).size() + "]", "[list]");
        }
        if (value instanceof Object[]) {
            return TuplesKt.to("[list, " + ((Object[]) value).length + "]", "[list]");
        }
        if (value instanceof String) {
            return TuplesKt.to(truncate((String) value), null);
        }
        String strTruncate = truncate(value.toString());
        String simpleName = Reflection.getOrCreateKotlinClass(value.getClass()).getSimpleName();
        if (simpleName == null) {
            simpleName = "obj";
        }
        return TuplesKt.to(strTruncate, "[" + simpleName + "]");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x017f  */
    public final StateTabSnapshot build(Map<String, ? extends Object> state, Map<String, ? extends Map<String, ? extends Object>> forms, Set<String> initialStateKeys, Function1<? super String, ? extends Object> boundValue, Map<String, ? extends Object> previous) {
        Object obj;
        boolean z10;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(forms, "forms");
        Intrinsics.checkNotNullParameter(initialStateKeys, "initialStateKeys");
        Intrinsics.checkNotNullParameter(boundValue, tqdchUKWAvwgVj.sVaSjzHloCIeUm);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it2 = GROUP_ORDER.iterator();
        while (it2.hasNext()) {
            linkedHashMap.put((String) it2.next(), new ArrayList());
        }
        for (String str : CollectionsKt.sorted(state.keySet())) {
            Object obj2 = state.get(str);
            String strGroupFor = groupFor(str);
            Pair<String, String> pairPreview = preview(obj2);
            ((List) MapsKt.getValue(linkedHashMap, strGroupFor)).add(new StateTabRow(str, (Intrinsics.areEqual(strGroupFor, "state") || Intrinsics.areEqual(strGroupFor, GROUP_OTHER)) ? str : StringsKt.substringAfter$default(str, '.', (String) null, 2, (Object) null), strGroupFor, pairPreview.component1(), pairPreview.component2(), (previous == null || (previous.containsKey(str) && Intrinsics.areEqual(normalize(previous.get(str)), normalize(obj2)))) ? false : true, isDivergent(str, obj2, boundValue)));
        }
        Set<String> set = initialStateKeys;
        List<String> listSorted = CollectionsKt.sorted(set);
        int i10 = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSorted, 10));
        for (String str2 : listSorted) {
            Object objInvoke = boundValue.invoke(str2);
            StateTabSnapshotBuilder stateTabSnapshotBuilder = INSTANCE;
            Pair<String, String> pairPreview2 = stateTabSnapshotBuilder.preview(objInvoke);
            String strComponent1 = pairPreview2.component1();
            String strComponent2 = pairPreview2.component2();
            if (state.containsKey(str2)) {
                obj = state.get(str2);
            } else {
                obj = state.containsKey("state." + str2) ? state.get("state." + str2) : null;
            }
            if (previous != null) {
                if (previous.containsKey(INITIAL_PREFIX + str2)) {
                    if (Intrinsics.areEqual(stateTabSnapshotBuilder.normalize(previous.get(INITIAL_PREFIX + str2)), stateTabSnapshotBuilder.normalize(objInvoke))) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            arrayList.add(new StateTabRow(str2, str2, "initialState", strComponent1, strComponent2, z10, (obj == null || Intrinsics.areEqual(stateTabSnapshotBuilder.normalize(obj), stateTabSnapshotBuilder.normalize(objInvoke))) ? false : true));
        }
        List<Map.Entry> listSortedWith = CollectionsKt.sortedWith(forms.entrySet(), new Comparator() { // from class: com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder$build$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return ComparisonsKt.compareValues((String) ((Map.Entry) t10).getKey(), (String) ((Map.Entry) t11).getKey());
            }
        });
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        for (Map.Entry entry : listSortedWith) {
            String str3 = (String) entry.getKey();
            List<Map.Entry> listSortedWith2 = CollectionsKt.sortedWith(((Map) entry.getValue()).entrySet(), new Comparator() { // from class: com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder$build$lambda$5$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return ComparisonsKt.compareValues((String) ((Map.Entry) t10).getKey(), (String) ((Map.Entry) t11).getKey());
                }
            });
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith2, i10));
            for (Map.Entry entry2 : listSortedWith2) {
                String str4 = (String) entry2.getKey();
                Pair<String, String> pairPreview3 = INSTANCE.preview(entry2.getValue());
                arrayList3.add(new StateTabRow(str3 + "." + str4, str4, "forms", pairPreview3.component1(), pairPreview3.component2(), false, false));
            }
            arrayList2.add(TuplesKt.to(str3, arrayList3));
            i10 = 10;
        }
        HashMap map = new HashMap(state);
        for (String str5 : set) {
            map.put(INITIAL_PREFIX + str5, boundValue.invoke(str5));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            if (!((List) entry3.getValue()).isEmpty()) {
                linkedHashMap2.put(entry3.getKey(), entry3.getValue());
            }
        }
        ArrayList arrayList4 = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
            arrayList4.add(TuplesKt.to(entry4.getKey(), CollectionsKt.toList((Iterable) entry4.getValue())));
        }
        return new StateTabSnapshot(arrayList4, arrayList, arrayList2, map);
    }
}
