package p742yf;

import Db.AAnYcst;
import Db.JQAVH;
import Db.Jg4Z0Io9;
import Db.N1vNRFSd;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class N1vNRFSd {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final int zDWsfFRp = 8;
    public final AAnYcst aXYSYCVY;
    public final Cf.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public N1vNRFSd(Cf.MY3jR storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.eszJ2B0a = storage;
        this.aXYSYCVY = Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: yf.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return N1vNRFSd.aXYSYCVY((N1vNRFSd) obj);
            }
        }, 1, null);
    }

    public static final Unit aXYSYCVY(Db.N1vNRFSd Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.osx7Pl0E(true);
        Json.zDWsfFRp(true);
        return Unit.INSTANCE;
    }

    public final Map eLbhX59K() {
        JsonPrimitive jsonPrimitiveMTWLV;
        String strDUI84;
        Long longOrNull;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String strDUI85;
        Integer intOrNull;
        String strEszJ2B0a = Cf.MY3jR.C0019MY3jR.eszJ2B0a(this.eszJ2B0a, "numpad_gradient_animation_tracking_data", null, 2, null);
        if (strEszJ2B0a == null) {
            return MapsKt.emptyMap();
        }
        try {
            Set<Map.Entry<String, JsonElement>> setEntrySet = JQAVH.yxejkub(AAnYcst.zDWsfFRp.oZ7qYn(strEszJ2B0a)).entrySet();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
            Iterator<T> it2 = setEntrySet.iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str = (String) entry.getKey();
                JsonObject jsonObjectYxejkub = JQAVH.yxejkub((JsonElement) entry.getValue());
                JsonElement jsonElement = (JsonElement) jsonObjectYxejkub.get("count");
                int iIntValue = (jsonElement == null || (jsonPrimitiveMTWLV2 = JQAVH.mTWLV(jsonElement)) == null || (strDUI85 = jsonPrimitiveMTWLV2.dUI84()) == null || (intOrNull = StringsKt.toIntOrNull(strDUI85)) == null) ? 0 : intOrNull.intValue();
                JsonElement jsonElement2 = (JsonElement) jsonObjectYxejkub.get("timestamp");
                Pair pair = TuplesKt.to(str, new Pair(Integer.valueOf(iIntValue), Long.valueOf((jsonElement2 == null || (jsonPrimitiveMTWLV = JQAVH.mTWLV(jsonElement2)) == null || (strDUI84 = jsonPrimitiveMTWLV.dUI84()) == null || (longOrNull = StringsKt.toLongOrNull(strDUI84)) == null) ? 0L : longOrNull.longValue())));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        } catch (Exception unused) {
            return MapsKt.emptyMap();
        }
    }

    public final void zDWsfFRp(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Set<Map.Entry> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            String str = (String) entry.getKey();
            Pair pair = (Pair) entry.getValue();
            Pair pair2 = TuplesKt.to(str, new JsonObject(MapsKt.mapOf(TuplesKt.to("count", JQAVH.aXYSYCVY((Number) pair.getFirst())), TuplesKt.to("timestamp", JQAVH.aXYSYCVY((Number) pair.getSecond())))));
            linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
        }
        JsonObject jsonObject = new JsonObject(linkedHashMap);
        AAnYcst aAnYcst = this.aXYSYCVY;
        aAnYcst.eszJ2B0a();
        this.eszJ2B0a.putString("numpad_gradient_animation_tracking_data", aAnYcst.aXYSYCVY(JsonObject.INSTANCE.serializer(), jsonObject));
    }
}
