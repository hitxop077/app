package net.one97.paytm.passbook.uthlisting.utility;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class UthFilterIdentifierOfflineMapper {
    public static final UthFilterIdentifierOfflineMapper eszJ2B0a = new UthFilterIdentifierOfflineMapper();
    public static final Gson aXYSYCVY = new Gson();
    public static final Type eLbhX59K = new TypeToken<List<? extends Map<String, ? extends Object>>>() { // from class: net.one97.paytm.passbook.uthlisting.utility.UthFilterIdentifierOfflineMapper$filterListType$1
    }.getType();
    public static final int zDWsfFRp = 8;

    public final String aXYSYCVY(Object obj) {
        Integer intOrNull;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return String.valueOf(((Number) obj).intValue());
        }
        if (!(obj instanceof String) || (intOrNull = StringsKt.toIntOrNull((String) obj)) == null) {
            return null;
        }
        return intOrNull.toString();
    }

    public final String eLbhX59K(String str, Set set) {
        List listSplit$default;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (str != null && (listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null)) != null) {
            List list = listSplit$default;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            linkedHashSet.addAll(arrayList2);
        }
        linkedHashSet.addAll(set);
        return CollectionsKt.joinToString$default(linkedHashSet, ",", null, null, 0, null, null, 62, null);
    }

    public final void eszJ2B0a(Map params) {
        String string;
        Intrinsics.checkNotNullParameter(params, "params");
        String str = (String) params.get("filterIdentifier");
        if (str == null) {
            return;
        }
        params.remove("filterIdentifier");
        List<Map> listZDWsfFRp = zDWsfFRp(str);
        if (listZDWsfFRp.isEmpty()) {
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        for (Map map : listZDWsfFRp) {
            Object obj = map.get("identifier");
            String str2 = null;
            if (obj != null && (string = obj.toString()) != null && string.length() > 0) {
                str2 = string;
            }
            UthFilterIdentifierOfflineMapper uthFilterIdentifierOfflineMapper = eszJ2B0a;
            String strAXYSYCVY = uthFilterIdentifierOfflineMapper.aXYSYCVY(map.get("subInstrumentType"));
            String strAXYSYCVY2 = uthFilterIdentifierOfflineMapper.aXYSYCVY(map.get("instrumentType"));
            if (str2 != null) {
                linkedHashSet3.add(str2);
            } else if (strAXYSYCVY != null) {
                linkedHashSet2.add(strAXYSYCVY);
            } else if (strAXYSYCVY2 != null) {
                linkedHashSet.add(strAXYSYCVY2);
            }
        }
        if (!linkedHashSet3.isEmpty()) {
            params.put("upiIdentifier", eLbhX59K((String) params.get("upiIdentifier"), linkedHashSet3));
        }
        if (!linkedHashSet2.isEmpty()) {
            params.put("subInstruments", eLbhX59K((String) params.get("subInstruments"), linkedHashSet2));
        }
        if (linkedHashSet.isEmpty()) {
            return;
        }
        params.put("instruments", eLbhX59K((String) params.get("instruments"), linkedHashSet));
    }

    public final List zDWsfFRp(String str) {
        try {
            JsonElement string = JsonParser.parseString(str);
            if (!string.isJsonArray()) {
                return string.isJsonObject() ? CollectionsKt.listOf(aXYSYCVY.fromJson(string, new TypeToken<Map<String, ? extends Object>>() { // from class: net.one97.paytm.passbook.uthlisting.utility.UthFilterIdentifierOfflineMapper$parse$1
                }.getType())) : CollectionsKt.emptyList();
            }
            Object objFromJson = aXYSYCVY.fromJson(string, eLbhX59K);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (List) objFromJson;
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        }
    }
}
