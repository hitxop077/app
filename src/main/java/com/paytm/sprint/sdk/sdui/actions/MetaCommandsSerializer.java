package com.paytm.sprint.sdk.sdui.actions;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002*\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00020\u0004*\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/MetaCommandsSerializer;", "Lyb/AAnYcst;", "", "", "", "<init>", "()V", "Lkotlinx/serialization/json/JsonElement;", "toJsonElement", "(Ljava/lang/Object;)Lkotlinx/serialization/json/JsonElement;", "Lkotlinx/serialization/json/JsonObject;", "toMap", "(Lkotlinx/serialization/json/JsonObject;)Ljava/util/Map;", "toAny", "(Lkotlinx/serialization/json/JsonElement;)Ljava/lang/Object;", "LBb/XbU7b;", "encoder", "value", "", "serialize", "(LBb/XbU7b;Ljava/util/Map;)V", "LBb/N1vNRFSd;", "decoder", "deserialize", "(LBb/N1vNRFSd;)Ljava/util/Map;", "LAb/XbU7b;", "descriptor", "LAb/XbU7b;", "getDescriptor", "()LAb/XbU7b;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MetaCommandsSerializer implements p739yb.AAnYcst {
    public static final MetaCommandsSerializer INSTANCE = new MetaCommandsSerializer();
    private static final Ab.XbU7b descriptor = Ab.Bv3FS.ivfTYNl("MetaCommands", new Ab.XbU7b[0], null, 4, null);
    public static final int $stable = 8;

    private MetaCommandsSerializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object toAny(JsonElement jsonElement) {
        if (jsonElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
            if (jsonPrimitive.qLLw0g()) {
                return jsonPrimitive.dUI84();
            }
            if (Db.JQAVH.osx7Pl0E(jsonPrimitive) != null) {
                Boolean boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitive);
                Intrinsics.checkNotNull(boolOsx7Pl0E);
                return boolOsx7Pl0E;
            }
            if (Db.JQAVH.rtsRj(jsonPrimitive) != null) {
                Long lRtsRj = Db.JQAVH.rtsRj(jsonPrimitive);
                Intrinsics.checkNotNull(lRtsRj);
                return lRtsRj;
            }
            if (Db.JQAVH.rjljd6i(jsonPrimitive) == null) {
                return jsonPrimitive.dUI84();
            }
            Double dRjljd6i = Db.JQAVH.rjljd6i(jsonPrimitive);
            Intrinsics.checkNotNull(dRjljd6i);
            return dRjljd6i;
        }
        if (jsonElement instanceof JsonObject) {
            Set<Map.Entry<String, JsonElement>> setEntrySet = ((JsonObject) jsonElement).entrySet();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
            Iterator<T> it2 = setEntrySet.iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                Pair pair = TuplesKt.to((String) entry.getKey(), INSTANCE.toAny((JsonElement) entry.getValue()));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        }
        if (!(jsonElement instanceof JsonArray)) {
            if (jsonElement instanceof JsonNull) {
                return "";
            }
            throw new NoWhenBranchMatchedException();
        }
        Iterable iterable = (Iterable) jsonElement;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it3 = iterable.iterator();
        while (it3.hasNext()) {
            arrayList.add(INSTANCE.toAny((JsonElement) it3.next()));
        }
        return arrayList;
    }

    private final JsonElement toJsonElement(Object obj) {
        JsonElement jsonElement;
        if (obj instanceof String) {
            return Db.JQAVH.eLbhX59K((String) obj);
        }
        if (obj instanceof Number) {
            return Db.JQAVH.aXYSYCVY((Number) obj);
        }
        if (obj instanceof Boolean) {
            return Db.JQAVH.eszJ2B0a((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                return Db.JQAVH.eLbhX59K(obj.toString());
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Iterable) obj) {
                if (obj2 == null) {
                    obj2 = null;
                }
                JsonElement jsonElement2 = obj2 != null ? INSTANCE.toJsonElement(obj2) : null;
                if (jsonElement2 != null) {
                    arrayList.add(jsonElement2);
                }
            }
            return new JsonArray(arrayList);
        }
        Db.AliKj1I aliKj1I = new Db.AliKj1I();
        Map map = obj != null ? (Map) obj : null;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    value = null;
                }
                if (value == null || (jsonElement = INSTANCE.toJsonElement(value)) == null) {
                    jsonElement = JsonNull.INSTANCE;
                }
                aliKj1I.aXYSYCVY(str, jsonElement);
            }
        }
        return aliKj1I.eszJ2B0a();
    }

    private final Map<String, Object> toMap(JsonObject jsonObject) {
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        Iterator<T> it2 = setEntrySet.iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            Pair pair = TuplesKt.to((String) entry.getKey(), INSTANCE.toAny((JsonElement) entry.getValue()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return descriptor;
    }

    @Override // p739yb.MY3jR
    public Map<String, Object> deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Db.GU39Hcg gU39Hcg = decoder instanceof Db.GU39Hcg ? (Db.GU39Hcg) decoder : null;
        if (gU39Hcg == null) {
            return MapsKt.emptyMap();
        }
        JsonElement jsonElementBsO5Vo = gU39Hcg.bsO5Vo();
        return jsonElementBsO5Vo instanceof JsonObject ? toMap((JsonObject) jsonElementBsO5Vo) : MapsKt.emptyMap();
    }

    @Override // p739yb.VI3TfJlk
    public void serialize(Bb.XbU7b encoder, Map<String, ? extends Object> value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Db.O5Z56VT6 o5z56vt6 = encoder instanceof Db.O5Z56VT6 ? (Db.O5Z56VT6) encoder : null;
        if (o5z56vt6 == null) {
            return;
        }
        Db.AliKj1I aliKj1I = new Db.AliKj1I();
        for (Map.Entry<String, ? extends Object> entry : value.entrySet()) {
            aliKj1I.aXYSYCVY(entry.getKey(), INSTANCE.toJsonElement(entry.getValue()));
        }
        o5z56vt6.yxejkub(aliKj1I.eszJ2B0a());
    }
}
