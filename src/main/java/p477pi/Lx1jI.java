package p477pi;

import Jg.UthFilterValue;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.beans.searchFilterV2.UthFilter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Lx1jI {
    public static final Lx1jI eszJ2B0a = new Lx1jI();
    public static final Gson aXYSYCVY = new Gson();
    public static final int eLbhX59K = 8;

    public final void aXYSYCVY(JsonObject jsonObject, String str, Object obj) {
        if (obj != null) {
            if (obj instanceof String) {
                jsonObject.addProperty(str, (String) obj);
                return;
            }
            if (obj instanceof Boolean) {
                jsonObject.addProperty(str, (Boolean) obj);
                return;
            }
            if (!(obj instanceof Number)) {
                jsonObject.addProperty(str, obj.toString());
                return;
            }
            Number number = (Number) obj;
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue) || dDoubleValue % 1.0d != 0.0d) {
                jsonObject.addProperty(str, number);
            } else {
                jsonObject.addProperty(str, Long.valueOf((long) dDoubleValue));
            }
        }
    }

    public final List dUI84(List filterList) {
        Object next;
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        Iterator it2 = filterList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((UthFilter) next).getRequestParam(), "accountFilter"));
        UthFilter uthFilter = (UthFilter) next;
        if (uthFilter == null) {
            return CollectionsKt.emptyList();
        }
        List<UthFilterValue> values = uthFilter.getValues();
        if (values == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            if (((UthFilterValue) obj).getSelected()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Map<String, Object> filterIdentifier = ((UthFilterValue) it3.next()).getFilterIdentifier();
            if (filterIdentifier != null) {
                arrayList2.add(filterIdentifier);
            }
        }
        return arrayList2;
    }

    public final HashMap eLbhX59K(HashMap params, List filterList) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        List listDUI84 = dUI84(filterList);
        if (listDUI84.isEmpty()) {
            return params;
        }
        HashMap map = new HashMap(params);
        map.put("filterIdentifier", oZ7qYn(listDUI84));
        return map;
    }

    public final String eszJ2B0a(UthFilterValue filterValue) {
        String string;
        Intrinsics.checkNotNullParameter(filterValue, "filterValue");
        Map<String, Object> filterIdentifier = filterValue.getFilterIdentifier();
        if (filterIdentifier == null) {
            return "";
        }
        Object obj = filterIdentifier.get("identifier");
        if (obj != null && (string = obj.toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        String json = aXYSYCVY.toJson(filterIdentifier);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final void ivfTYNl(JsonObject target, Map params) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(params, "params");
        for (Map.Entry entry : params.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (Intrinsics.areEqual(str, "filterIdentifier")) {
                target.add("filterIdentifier", eszJ2B0a.osx7Pl0E(str2));
            } else {
                target.addProperty(str, str2);
            }
        }
    }

    public final String oZ7qYn(List filterIdentifiers) {
        Intrinsics.checkNotNullParameter(filterIdentifiers, "filterIdentifiers");
        String string = rjljd6i(filterIdentifiers).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final JsonArray osx7Pl0E(String serialized) {
        Intrinsics.checkNotNullParameter(serialized, "serialized");
        JsonElement string = JsonParser.parseString(serialized);
        Intrinsics.checkNotNullExpressionValue(string, "parseString(...)");
        if (string.isJsonArray()) {
            JsonArray asJsonArray = string.getAsJsonArray();
            Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
            return asJsonArray;
        }
        if (!string.isJsonObject()) {
            return new JsonArray();
        }
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(string);
        return jsonArray;
    }

    public final JsonArray rjljd6i(List filterIdentifiers) {
        Intrinsics.checkNotNullParameter(filterIdentifiers, "filterIdentifiers");
        JsonArray jsonArray = new JsonArray();
        Iterator it2 = filterIdentifiers.iterator();
        while (it2.hasNext()) {
            Map map = (Map) it2.next();
            JsonObject jsonObject = new JsonObject();
            for (Map.Entry entry : map.entrySet()) {
                eszJ2B0a.aXYSYCVY(jsonObject, (String) entry.getKey(), entry.getValue());
            }
            jsonArray.add(jsonObject);
        }
        return jsonArray;
    }

    public final boolean zDWsfFRp(JsonObject jsonObject) {
        JsonElement jsonElement;
        JsonArray asJsonArray;
        JsonElement jsonElement2;
        String asString;
        if (jsonObject != null && (jsonElement = jsonObject.get("filterIdentifier")) != null) {
            if (jsonElement.isJsonArray()) {
                asJsonArray = jsonElement.getAsJsonArray();
            } else if (jsonElement.isJsonObject()) {
                JsonArray jsonArray = new JsonArray();
                jsonArray.add(jsonElement);
                asJsonArray = jsonArray;
            }
            Intrinsics.checkNotNull(asJsonArray);
            if ((asJsonArray instanceof Collection) && ((Collection) asJsonArray).isEmpty()) {
                return false;
            }
            for (JsonElement jsonElement3 : asJsonArray) {
                if (jsonElement3.isJsonObject() && (jsonElement2 = jsonElement3.getAsJsonObject().get(CJRConstants.PASS_ACCT_TYPE)) != null) {
                    if (jsonElement2.isJsonNull()) {
                        jsonElement2 = null;
                    }
                    if (jsonElement2 != null && (asString = jsonElement2.getAsString()) != null && StringsKt.equals(asString, "CREDIT", true)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean zPJpxWz(UthFilterValue filterValue) {
        Intrinsics.checkNotNullParameter(filterValue, "filterValue");
        return filterValue.getFilterIdentifier() != null;
    }
}
