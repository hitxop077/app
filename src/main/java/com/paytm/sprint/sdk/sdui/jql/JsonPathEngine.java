package com.paytm.sprint.sdk.sdui.jql;

import Db.JQAVH;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\nJB\u0010\u000b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\nH\u0002JP\u0010\u0010\u001a\u0004\u0018\u00010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0014\u001a\u00020\u0006H\u0002JV\u0010\u0015\u001a\u0004\u0018\u00010\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00162\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u0016\u0010\u001a\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u0018\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0018H\u0002J\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00012\u0006\u0010 \u001a\u00020!H\u0002J\u001c\u0010\"\u001a\u0004\u0018\u00010\u00012\u0006\u0010#\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0002J\u001c\u0010$\u001a\u0004\u0018\u00010\u00012\b\u0010\u001f\u001a\u0004\u0018\u00010\u00012\u0006\u0010%\u001a\u00020&H\u0002J\u000e\u0010'\u001a\u0004\u0018\u00010\u0001*\u00020\bH\u0002¨\u0006("}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JsonPathEngine;", "", "<init>", "()V", "resolve", "path", "", "json", "Lkotlinx/serialization/json/JsonElement;", SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE, "", "findLongestCachedPrefix", "Lkotlin/Pair;", "", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken;", "tokens", "evaluateFromValue", "startValue", "remainingTokens", "fullTokenList", "fullPathString", "evaluate", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPath;", "tokenIndex", "", "accumulatedTokens", "tokensToPathString", "resolveIndex", "size", "index", "filterElements", "current", "predicate", "Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;", "applyFunction", "name", "firstOrLast", "first", "", "toKotlinValue", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JsonPathEngine {
    public static final int $stable = 0;
    public static final JsonPathEngine INSTANCE = new JsonPathEngine();

    private JsonPathEngine() {
    }

    private final Object applyFunction(String name, Object current) {
        int iHashCode = name.hashCode();
        if (iHashCode != -1106363674) {
            if (iHashCode != 3314326) {
                if (iHashCode == 97440432 && name.equals("first")) {
                    return firstOrLast(current, true);
                }
            } else if (name.equals("last")) {
                return firstOrLast(current, false);
            }
        } else if (name.equals("length")) {
            if (current instanceof JsonArray) {
                return Integer.valueOf(((JsonArray) current).size());
            }
            if (current instanceof JsonObject) {
                return Integer.valueOf(((JsonObject) current).size());
            }
            if (current instanceof List) {
                return Integer.valueOf(((List) current).size());
            }
            if (current instanceof String) {
                return Integer.valueOf(((String) current).length());
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:139:0x020c  */
    private final Object evaluate(Object json, JsonPath path, Map<String, Object> cache, String fullPathString, int tokenIndex, List<? extends JsonPathToken> accumulatedTokens) {
        ArrayList arrayList;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        List<JsonPathToken> tokens = path.getTokens();
        Object objApplyFunction = json;
        List<? extends JsonPathToken> listPlus = accumulatedTokens;
        for (int i10 = tokenIndex; i10 < tokens.size(); i10++) {
            JsonPathToken jsonPathToken = tokens.get(i10);
            listPlus = CollectionsKt.plus((Collection) listPlus, (Iterable) CollectionsKt.listOf(jsonPathToken));
            String pathSoFar = tokenIndex == 0 ? tokensToPathString(listPlus) : jsonPathToken.getPathSoFar();
            if (cache == null || tokenIndex == 0 || !cache.containsKey(pathSoFar)) {
                if (jsonPathToken instanceof JsonPathToken.Key) {
                    if (objApplyFunction instanceof JsonObject) {
                        JsonElement jsonElement4 = (JsonElement) ((JsonObject) objApplyFunction).get(((JsonPathToken.Key) jsonPathToken).getName());
                        objApplyFunction = jsonElement4 != null ? toKotlinValue(jsonElement4) : null;
                        if (tokenIndex != 0 && cache != null) {
                            cache.put(pathSoFar, objApplyFunction);
                        }
                    } else if (objApplyFunction instanceof List) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : (Iterable) objApplyFunction) {
                            JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
                            Object kotlinValue = (jsonObject == null || (jsonElement3 = (JsonElement) jsonObject.get(((JsonPathToken.Key) jsonPathToken).getName())) == null) ? null : INSTANCE.toKotlinValue(jsonElement3);
                            if (kotlinValue != null) {
                                arrayList2.add(kotlinValue);
                            }
                        }
                        if (tokenIndex != 0 && cache != null) {
                            cache.put(pathSoFar, arrayList2);
                        }
                        objApplyFunction = arrayList2;
                    } else {
                        if (!(objApplyFunction instanceof JsonElement)) {
                            if (tokenIndex != 0 && cache != null) {
                                cache.put(pathSoFar, null);
                            }
                            return null;
                        }
                        JsonObject jsonObject2 = objApplyFunction instanceof JsonObject ? (JsonObject) objApplyFunction : null;
                        objApplyFunction = (jsonObject2 == null || (jsonElement2 = (JsonElement) jsonObject2.get(((JsonPathToken.Key) jsonPathToken).getName())) == null) ? null : toKotlinValue(jsonElement2);
                        if (tokenIndex != 0 && cache != null) {
                            cache.put(pathSoFar, objApplyFunction);
                        }
                    }
                } else if (jsonPathToken instanceof JsonPathToken.Index) {
                    if (objApplyFunction instanceof JsonArray) {
                        JsonElement jsonElement5 = (JsonElement) CollectionsKt.getOrNull((List) objApplyFunction, resolveIndex(((JsonArray) objApplyFunction).size(), ((JsonPathToken.Index) jsonPathToken).getIndex()));
                        objApplyFunction = jsonElement5 != null ? toKotlinValue(jsonElement5) : null;
                        if (tokenIndex != 0 && cache != null) {
                            cache.put(pathSoFar, objApplyFunction);
                        }
                    } else if (objApplyFunction instanceof List) {
                        List list = (List) objApplyFunction;
                        objApplyFunction = CollectionsKt.getOrNull(list, resolveIndex(list.size(), ((JsonPathToken.Index) jsonPathToken).getIndex()));
                        if (tokenIndex != 0 && cache != null) {
                            cache.put(pathSoFar, objApplyFunction);
                        }
                    } else {
                        if (!(objApplyFunction instanceof JsonElement)) {
                            if (tokenIndex != 0 && cache != null) {
                                cache.put(pathSoFar, null);
                            }
                            return null;
                        }
                        JsonArray jsonArray = objApplyFunction instanceof JsonArray ? (JsonArray) objApplyFunction : null;
                        objApplyFunction = (jsonArray == null || (jsonElement = (JsonElement) CollectionsKt.getOrNull(jsonArray, resolveIndex(jsonArray.size(), ((JsonPathToken.Index) jsonPathToken).getIndex()))) == null) ? null : toKotlinValue(jsonElement);
                        if (tokenIndex != 0 && cache != null) {
                            cache.put(pathSoFar, objApplyFunction);
                        }
                    }
                } else if (jsonPathToken instanceof JsonPathToken.Filter) {
                    objApplyFunction = filterElements(objApplyFunction, ((JsonPathToken.Filter) jsonPathToken).getPredicate());
                    if (objApplyFunction == null) {
                        if (tokenIndex != 0 && cache != null) {
                            cache.put(pathSoFar, null);
                        }
                        return null;
                    }
                    if (tokenIndex != 0 && cache != null) {
                        cache.put(pathSoFar, objApplyFunction);
                    }
                } else if (jsonPathToken instanceof JsonPathToken.Func) {
                    objApplyFunction = applyFunction(((JsonPathToken.Func) jsonPathToken).getName(), objApplyFunction);
                    if (tokenIndex != 0 && cache != null) {
                        cache.put(pathSoFar, objApplyFunction);
                    }
                } else {
                    if (jsonPathToken instanceof JsonPathToken.Wildcard) {
                        if (objApplyFunction instanceof JsonArray) {
                            Iterable iterable = (Iterable) objApplyFunction;
                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                            Iterator it2 = iterable.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(INSTANCE.toKotlinValue((JsonElement) it2.next()));
                            }
                        } else if (objApplyFunction instanceof JsonElement) {
                            JsonArray jsonArray2 = objApplyFunction instanceof JsonArray ? (JsonArray) objApplyFunction : null;
                            if (jsonArray2 != null) {
                                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray2, 10));
                                Iterator<JsonElement> it3 = jsonArray2.iterator();
                                while (it3.hasNext()) {
                                    arrayList.add(INSTANCE.toKotlinValue(it3.next()));
                                }
                            } else {
                                arrayList = null;
                            }
                        } else {
                            arrayList = null;
                        }
                        if (arrayList == null) {
                            if (tokenIndex != 0 && cache != null) {
                                cache.put(pathSoFar, null);
                            }
                            return null;
                        }
                        if (cache != null) {
                            cache.put(pathSoFar, arrayList);
                        }
                        int i11 = i10 + 1;
                        if (i11 >= tokens.size()) {
                            return arrayList;
                        }
                        List<? extends JsonPathToken> listPlus2 = CollectionsKt.plus((Collection) CollectionsKt.listOf(new JsonPathToken.Root("$")), (Iterable) tokens.subList(i11, tokens.size()));
                        ArrayList arrayList3 = arrayList;
                        JsonPath jsonPath = new JsonPath(listPlus2, null, 2, null);
                        String str = tokensToPathString(listPlus2);
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it4 = arrayList3.iterator();
                        while (it4.hasNext()) {
                            Object objEvaluate = INSTANCE.evaluate(it4.next(), jsonPath, cache, str, 0, CollectionsKt.listOf(new JsonPathToken.Root("$")));
                            if (objEvaluate != null) {
                                arrayList4.add(objEvaluate);
                            }
                        }
                        if (cache != null) {
                            cache.put(fullPathString, arrayList4);
                        }
                        return arrayList4;
                    }
                    if (!(jsonPathToken instanceof JsonPathToken.Root)) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                if (objApplyFunction == null) {
                    return null;
                }
            } else {
                objApplyFunction = cache.get(pathSoFar);
                if (objApplyFunction == null) {
                    return null;
                }
            }
        }
        return objApplyFunction;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object evaluate$default(JsonPathEngine jsonPathEngine, Object obj, JsonPath jsonPath, Map map, String str, int i10, List list, int i11, Object obj2) {
        if ((i11 & 16) != 0) {
            i10 = 1;
        }
        int i12 = i10;
        if ((i11 & 32) != 0) {
            list = CollectionsKt.listOf(new JsonPathToken.Root("$"));
        }
        return jsonPathEngine.evaluate(obj, jsonPath, map, str, i12, list);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x001a A[SYNTHETIC] */
    private final Object evaluateFromValue(Object startValue, List<? extends JsonPathToken> remainingTokens, Map<String, Object> cache, List<? extends JsonPathToken> fullTokenList, String fullPathString) {
        Collection list;
        JsonElement jsonElement;
        if (startValue == null) {
            return null;
        }
        List<? extends JsonPathToken> listSubList = fullTokenList.subList(0, fullTokenList.size() - remainingTokens.size());
        int size = remainingTokens.size();
        int i10 = 0;
        while (i10 < size) {
            JsonPathToken jsonPathToken = remainingTokens.get(i10);
            i10++;
            List<? extends JsonPathToken> listPlus = CollectionsKt.plus((Collection) listSubList, (Iterable) remainingTokens.subList(0, i10));
            String str = tokensToPathString(listPlus);
            if (cache == null || !cache.containsKey(str)) {
                if (jsonPathToken instanceof JsonPathToken.Key) {
                    if (startValue instanceof JsonObject) {
                        JsonElement jsonElement2 = (JsonElement) ((JsonObject) startValue).get(((JsonPathToken.Key) jsonPathToken).getName());
                        startValue = jsonElement2 != null ? toKotlinValue(jsonElement2) : null;
                        if (cache != null) {
                            cache.put(str, startValue);
                        }
                    } else {
                        if (!(startValue instanceof List)) {
                            if (cache != null) {
                                cache.put(str, null);
                            }
                            return null;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : (Iterable) startValue) {
                            Object kotlinValue = (!(obj instanceof JsonObject) || (jsonElement = (JsonElement) ((JsonObject) obj).get(((JsonPathToken.Key) jsonPathToken).getName())) == null) ? null : INSTANCE.toKotlinValue(jsonElement);
                            if (kotlinValue != null) {
                                arrayList.add(kotlinValue);
                            }
                        }
                        if (cache != null) {
                            cache.put(str, arrayList);
                        }
                        startValue = arrayList;
                    }
                } else if (jsonPathToken instanceof JsonPathToken.Index) {
                    if (startValue instanceof JsonArray) {
                        JsonElement jsonElement3 = (JsonElement) CollectionsKt.getOrNull((List) startValue, resolveIndex(((JsonArray) startValue).size(), ((JsonPathToken.Index) jsonPathToken).getIndex()));
                        startValue = jsonElement3 != null ? toKotlinValue(jsonElement3) : null;
                        if (cache != null) {
                            cache.put(str, startValue);
                        }
                    } else {
                        if (!(startValue instanceof List)) {
                            if (cache != null) {
                                cache.put(str, null);
                            }
                            return null;
                        }
                        List list2 = (List) startValue;
                        startValue = CollectionsKt.getOrNull(list2, resolveIndex(list2.size(), ((JsonPathToken.Index) jsonPathToken).getIndex()));
                        if (cache != null) {
                            cache.put(str, startValue);
                        }
                    }
                } else if (jsonPathToken instanceof JsonPathToken.Filter) {
                    startValue = filterElements(startValue, ((JsonPathToken.Filter) jsonPathToken).getPredicate());
                    if (startValue == null) {
                        if (cache != null) {
                            cache.put(str, null);
                        }
                        return null;
                    }
                    if (cache != null) {
                        cache.put(str, startValue);
                    }
                } else {
                    if (jsonPathToken instanceof JsonPathToken.Func) {
                        startValue = applyFunction(((JsonPathToken.Func) jsonPathToken).getName(), startValue);
                        if (cache != null) {
                            cache.put(str, startValue);
                        }
                    } else {
                        if (jsonPathToken instanceof JsonPathToken.Wildcard) {
                            if (startValue instanceof JsonArray) {
                                Iterable iterable = (Iterable) startValue;
                                list = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                                Iterator it2 = iterable.iterator();
                                while (it2.hasNext()) {
                                    list.add(INSTANCE.toKotlinValue((JsonElement) it2.next()));
                                }
                            } else {
                                if (!(startValue instanceof List)) {
                                    if (cache != null) {
                                        cache.put(str, null);
                                    }
                                    return null;
                                }
                                list = CollectionsKt.toList((Iterable) startValue);
                            }
                            if (cache != null) {
                                cache.put(str, list);
                            }
                            if (i10 >= remainingTokens.size()) {
                                return list;
                            }
                            List<? extends JsonPathToken> listSubList2 = remainingTokens.subList(i10, remainingTokens.size());
                            List<? extends JsonPathToken> listPlus2 = CollectionsKt.plus((Collection) listPlus, (Iterable) listSubList2);
                            String str2 = tokensToPathString(listPlus2);
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                Object objEvaluateFromValue = INSTANCE.evaluateFromValue(it3.next(), listSubList2, cache, listPlus2, str2);
                                if (objEvaluateFromValue != null) {
                                    arrayList2.add(objEvaluateFromValue);
                                }
                            }
                            if (cache != null) {
                                cache.put(fullPathString, arrayList2);
                            }
                            return arrayList2;
                        }
                        if (!(jsonPathToken instanceof JsonPathToken.Root)) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    if (startValue == null) {
                        return null;
                    }
                }
                if (startValue == null) {
                    return null;
                }
            } else {
                startValue = cache.get(str);
                if (startValue == null) {
                    return null;
                }
            }
        }
        return startValue;
    }

    private final List<JsonElement> filterElements(Object current, JqlPredicate predicate) {
        List list;
        if (current instanceof JsonArray) {
            list = CollectionsKt.toList((Iterable) current);
        } else if (current instanceof JsonObject) {
            list = CollectionsKt.toList(((JsonObject) current).values());
        } else {
            if (!(current instanceof List)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : (Iterable) current) {
                if (obj instanceof JsonElement) {
                    arrayList.add(obj);
                }
            }
            list = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (PredicateEvaluator.INSTANCE.matches((JsonElement) obj2, predicate)) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    private final Pair<Object, List<JsonPathToken>> findLongestCachedPrefix(List<? extends JsonPathToken> tokens, Map<String, Object> cache) {
        String pathSoFar;
        if (cache == null) {
            return new Pair<>(null, tokens);
        }
        int size = tokens.size();
        do {
            size--;
            if (-1 >= size) {
                return new Pair<>(null, tokens);
            }
            pathSoFar = tokens.get(size).getPathSoFar();
        } while (!cache.containsKey(pathSoFar));
        int i10 = size + 1;
        return new Pair<>(cache.get(pathSoFar), i10 < tokens.size() ? tokens.subList(i10, tokens.size()) : CollectionsKt.emptyList());
    }

    private final Object firstOrLast(Object current, boolean first) {
        if (!(current instanceof JsonArray)) {
            if (!(current instanceof List)) {
                return null;
            }
            List list = (List) current;
            return first ? CollectionsKt.firstOrNull(list) : CollectionsKt.lastOrNull(list);
        }
        List list2 = (List) current;
        JsonElement jsonElement = (JsonElement) (first ? CollectionsKt.firstOrNull(list2) : CollectionsKt.lastOrNull(list2));
        if (jsonElement != null) {
            return toKotlinValue(jsonElement);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object resolve$default(JsonPathEngine jsonPathEngine, String str, JsonElement jsonElement, Map map, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            map = null;
        }
        return jsonPathEngine.resolve(str, jsonElement, map);
    }

    private final int resolveIndex(int size, int index) {
        return index < 0 ? size + index : index;
    }

    private final Object toKotlinValue(JsonElement jsonElement) {
        if (!(jsonElement instanceof JsonPrimitive)) {
            if ((jsonElement instanceof JsonObject) || (jsonElement instanceof JsonArray)) {
                return jsonElement;
            }
            if (Intrinsics.areEqual(jsonElement, JsonNull.INSTANCE)) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
        if (jsonPrimitive.qLLw0g()) {
            return jsonPrimitive.dUI84();
        }
        if (JQAVH.osx7Pl0E(jsonPrimitive) != null) {
            return Boolean.valueOf(JQAVH.ivfTYNl(jsonPrimitive));
        }
        if (JQAVH.uTIfLNK0(jsonPrimitive) != null) {
            return Integer.valueOf(JQAVH.q1ORKN(jsonPrimitive));
        }
        if (JQAVH.rtsRj(jsonPrimitive) != null) {
            return Long.valueOf(JQAVH.jAM6dcNA(jsonPrimitive));
        }
        if (JQAVH.qLLw0g(jsonPrimitive) != null) {
            return Float.valueOf(JQAVH.zPJpxWz(jsonPrimitive));
        }
        return JQAVH.rjljd6i(jsonPrimitive) != null ? Double.valueOf(JQAVH.oZ7qYn(jsonPrimitive)) : jsonPrimitive.dUI84();
    }

    private final String tokensToPathString(List<? extends JsonPathToken> tokens) {
        if (tokens.isEmpty() || !(tokens.get(0) instanceof JsonPathToken.Root)) {
            return tokensToPathString(CollectionsKt.plus((Collection) CollectionsKt.listOf(new JsonPathToken.Root("$")), (Iterable) tokens));
        }
        StringBuilder sb2 = new StringBuilder("$");
        int size = tokens.size();
        for (int i10 = 1; i10 < size; i10++) {
            JsonPathToken jsonPathToken = tokens.get(i10);
            if (jsonPathToken instanceof JsonPathToken.Key) {
                JsonPathToken.Key key = (JsonPathToken.Key) jsonPathToken;
                String name = key.getName();
                int i11 = 0;
                while (true) {
                    if (i11 >= name.length()) {
                        sb2.append(".");
                        sb2.append(key.getName());
                        break;
                    }
                    char cCharAt = name.charAt(i11);
                    if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '_') {
                        sb2.append("[\"");
                        sb2.append(key.getName());
                        sb2.append("\"]");
                        break;
                    }
                    i11++;
                }
            } else if (jsonPathToken instanceof JsonPathToken.Index) {
                sb2.append("[");
                sb2.append(((JsonPathToken.Index) jsonPathToken).getIndex());
                sb2.append("]");
            } else if (jsonPathToken instanceof JsonPathToken.Wildcard) {
                sb2.append("[*]");
            } else if (jsonPathToken instanceof JsonPathToken.Filter) {
                sb2.append("[?(");
                sb2.append(((JsonPathToken.Filter) jsonPathToken).getRawPredicate());
                sb2.append(")]");
            } else if (jsonPathToken instanceof JsonPathToken.Func) {
                sb2.append(".");
                sb2.append(((JsonPathToken.Func) jsonPathToken).getName());
                sb2.append("()");
            } else {
                if (!(jsonPathToken instanceof JsonPathToken.Root)) {
                    throw new NoWhenBranchMatchedException();
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final Object resolve(String path, JsonElement json, Map<String, Object> cache) {
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(json, "json");
        JsonPath jsonPath = new JsonPathParser(path).parse();
        List<JsonPathToken> tokens = jsonPath.getTokens();
        String pathString = jsonPath.getPathString();
        if (pathString == null) {
            pathString = tokensToPathString(tokens);
        }
        String str = pathString;
        if (cache != null && cache.containsKey(str)) {
            return cache.get(str);
        }
        Pair<Object, List<JsonPathToken>> pairFindLongestCachedPrefix = findLongestCachedPrefix(tokens, cache);
        String str2 = str;
        Object objComponent1 = pairFindLongestCachedPrefix.component1();
        List<JsonPathToken> listComponent2 = pairFindLongestCachedPrefix.component2();
        if (objComponent1 == null || listComponent2.isEmpty()) {
            map = cache;
            if (objComponent1 == null) {
                Object objEvaluate$default = evaluate$default(this, json, jsonPath, map, str2, 0, null, 48, null);
                str2 = str2;
                objComponent1 = objEvaluate$default;
            }
        } else {
            objComponent1 = evaluateFromValue(objComponent1, listComponent2, cache, tokens, str2);
            map = cache;
        }
        if (map != null) {
            map.put(str2, objComponent1);
        }
        return objComponent1;
    }
}
