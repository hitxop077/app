package net.one97.paytm.phoenix.analytics;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import net.one97.paytm.phoenix.util.AXWzg4r;
import net.one97.paytm.phoenix.util.YcaGN;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static Map aXYSYCVY;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final int eLbhX59K = 8;

    public final Map aXYSYCVY() {
        if (aXYSYCVY == null) {
            aXYSYCVY = eszJ2B0a();
        }
        return aXYSYCVY;
    }

    public final JSONObject eLbhX59K(String BridgeName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(BridgeName, "BridgeName");
        JSONObject jSONObject2 = new JSONObject();
        Map mapAXYSYCVY = aXYSYCVY();
        List<String> list = mapAXYSYCVY != null ? (List) mapAXYSYCVY.get(BridgeName) : null;
        if (list != null) {
            try {
                for (String str : list) {
                    String strOptString = jSONObject != null ? jSONObject.optString(str) : null;
                    if (strOptString != null && strOptString.length() != 0) {
                        jSONObject2.putOpt(str, strOptString);
                    }
                }
            } catch (JSONException e10) {
                YcaGN.eszJ2B0a.aXYSYCVY("BridgeTelemetryDataHandler", "Error parsing telemetry data: " + e10.getMessage());
            }
        }
        return jSONObject2;
    }

    public final Map eszJ2B0a() {
        ArrayList arrayList;
        String strELbhX59K = AXWzg4r.eszJ2B0a.eLbhX59K();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (strELbhX59K != null) {
            try {
                if (strELbhX59K.length() != 0) {
                    JSONObject jSONObject = new JSONObject(strELbhX59K);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                        if (jSONArrayOptJSONArray != null) {
                            IntRange intRangeUntil = RangesKt.until(0, jSONArrayOptJSONArray.length());
                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                            Iterator<Integer> it2 = intRangeUntil.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(jSONArrayOptJSONArray.optString(((IntIterator) it2).nextInt()));
                            }
                        } else {
                            arrayList = null;
                        }
                        if (arrayList != null) {
                            linkedHashMap.put(next, arrayList);
                        }
                    }
                    YcaGN.eszJ2B0a.eszJ2B0a("BridgeTelemetryDataHandler", "map is " + linkedHashMap);
                    return linkedHashMap;
                }
            } catch (JSONException e10) {
                YcaGN.eszJ2B0a.aXYSYCVY("BridgeTelemetryDataHandler", "Error parsing bridgeTelemetryList: " + e10.getMessage());
            }
        }
        return linkedHashMap;
    }

    public final boolean zDWsfFRp(String bridgeName) {
        Map mapAXYSYCVY;
        Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
        Map mapAXYSYCVY2 = aXYSYCVY();
        return (mapAXYSYCVY2 == null || mapAXYSYCVY2.isEmpty() || (mapAXYSYCVY = aXYSYCVY()) == null || !mapAXYSYCVY.containsKey(bridgeName)) ? false : true;
    }
}
