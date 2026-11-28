package net.one97.paytm.sprintSdk;

import com.paytm.sprint.sdk.analytics.AnalyticsPayload;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsDelegate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.paytm.app.CJRJarvisApplication;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w implements SprintAnalyticsDelegate {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map aXYSYCVY(JsonElement jsonElement) {
        if (!(jsonElement instanceof JsonObject)) {
            return null;
        }
        Map map = (Map) jsonElement;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), eszJ2B0a((JsonElement) entry.getValue()));
        }
        return linkedHashMap;
    }

    public final void eLbhX59K(AnalyticsPayload analyticsPayload) {
        analyticsPayload.getEventName();
        JsonElement data = analyticsPayload.getData();
        analyticsPayload.getEventType();
        Map<String, String> properties = analyticsPayload.getProperties();
        Objects.toString(data);
        Objects.toString(properties);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object eszJ2B0a(JsonElement jsonElement) {
        if (jsonElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
            Object objOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitive);
            return (objOsx7Pl0E == null && (objOsx7Pl0E = Db.JQAVH.rtsRj(jsonPrimitive)) == null && (objOsx7Pl0E = Db.JQAVH.rjljd6i(jsonPrimitive)) == null) ? jsonPrimitive.dUI84() : objOsx7Pl0E;
        }
        if (jsonElement instanceof JsonObject) {
            Map map = (Map) jsonElement;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), eszJ2B0a((JsonElement) entry.getValue()));
            }
            return linkedHashMap;
        }
        if (!(jsonElement instanceof JsonArray)) {
            if (jsonElement instanceof JsonNull) {
                return p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            throw new NoWhenBranchMatchedException();
        }
        Iterable iterable = (Iterable) jsonElement;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            arrayList.add(eszJ2B0a((JsonElement) it2.next()));
        }
        return arrayList;
    }

    public final void ivfTYNl(Map map, String str) {
        if (map == null || map.isEmpty()) {
            return;
        }
        net.one97.paytm.gtm.LNd998w.wzitIAJ8(new HashMap(map), str, true);
    }

    @Override // com.paytm.sprint.sdk.analytics.SprintAnalyticsDelegate
    public Object trackEvent(AnalyticsPayload analyticsPayload, Continuation continuation) {
        try {
            String eventName = analyticsPayload.getEventName();
            JsonElement data = analyticsPayload.getData();
            Map mapAXYSYCVY = data != null ? aXYSYCVY(data) : null;
            eLbhX59K(analyticsPayload);
            if (Intrinsics.areEqual(eventName, "promotionImpression")) {
                ivfTYNl(mapAXYSYCVY, "promotionImpression");
            } else if (Intrinsics.areEqual(eventName, "promotionClick")) {
                ivfTYNl(mapAXYSYCVY, "promotion_click");
            } else {
                zDWsfFRp(eventName, mapAXYSYCVY, analyticsPayload.getProperties());
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return Unit.INSTANCE;
    }

    public final void zDWsfFRp(String str, Map map, Map map2) {
        CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = CJRJarvisApplication.INSTANCE.aXYSYCVY();
        HashMap map3 = new HashMap();
        if (map != null) {
            map3.putAll(map);
        }
        for (Map.Entry entry : map2.entrySet()) {
            map3.put((String) entry.getKey(), (String) entry.getValue());
        }
        net.one97.paytm.gtm.LNd998w.jwHWK(str, map3, cJRJarvisApplicationAXYSYCVY);
    }
}
