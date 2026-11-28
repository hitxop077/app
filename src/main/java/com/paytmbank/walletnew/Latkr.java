package com.paytmbank.walletnew;

import android.net.Uri;
import android.text.TextUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Latkr {
    public static final Latkr eszJ2B0a = new Latkr();

    public static final List aXYSYCVY(String kycListStr) {
        Intrinsics.checkNotNullParameter(kycListStr, "kycListStr");
        try {
            if (TextUtils.isEmpty(kycListStr)) {
                return new ArrayList();
            }
            Object objFromJson = new Gson().fromJson(kycListStr, (Class<Object>) String[].class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return ArraysKt.asList((Object[]) objFromJson);
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public static final HashMap eszJ2B0a(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        HashMap map = new HashMap();
        Iterator<String> itKeys = json.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, json.get(next));
        }
        return map;
    }

    public static final boolean zDWsfFRp(List eligibleStateList, String status) {
        Intrinsics.checkNotNullParameter(eligibleStateList, "eligibleStateList");
        Intrinsics.checkNotNullParameter(status, "status");
        if ((eligibleStateList instanceof Collection) && eligibleStateList.isEmpty()) {
            return false;
        }
        Iterator it2 = eligibleStateList.iterator();
        while (it2.hasNext()) {
            if (StringsKt.equals((String) it2.next(), status, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean eLbhX59K(Object obj) {
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            return StringsKt.equals((String) obj, "true", true) || Intrinsics.areEqual(obj, "1");
        }
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                if (eLbhX59K(jSONObject.get(itKeys.next()))) {
                    return true;
                }
            }
            return false;
        }
        if (obj instanceof Collection) {
            Iterable iterable = (Iterable) obj;
            if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                return false;
            }
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                if (eszJ2B0a.eLbhX59K(it2.next())) {
                    return true;
                }
            }
            return false;
        }
        if (obj instanceof Map) {
            Collection collectionValues = ((Map) obj).values();
            if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                return false;
            }
            Iterator it3 = collectionValues.iterator();
            while (it3.hasNext()) {
                if (eszJ2B0a.eLbhX59K(it3.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String ivfTYNl(String str) {
        String queryParameter;
        return (str == null || str.length() == 0 || (queryParameter = Uri.parse(str).getQueryParameter("source")) == null) ? "" : queryParameter;
    }
}
