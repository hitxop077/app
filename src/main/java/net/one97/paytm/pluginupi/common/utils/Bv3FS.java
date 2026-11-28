package net.one97.paytm.pluginupi.common.utils;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Bv3FS {
    public static final Bv3FS eszJ2B0a = new Bv3FS();
    public static final Set aXYSYCVY = SetsKt.setOf((Object[]) new String[]{"GALLERY_SCAN", "UNVERIFIED_MERCHANT"});
    public static final int eLbhX59K = 8;

    public final String aXYSYCVY(String caseName, JsonObject integrityConfig) {
        Intrinsics.checkNotNullParameter(caseName, "caseName");
        Intrinsics.checkNotNullParameter(integrityConfig, "integrityConfig");
        return (!aXYSYCVY.contains(caseName) && eLbhX59K(integrityConfig, "2", caseName)) ? "Blocked" : "Allowed";
    }

    public final boolean eLbhX59K(JsonObject jsonObject, String str, String str2) {
        JsonArray asJsonArray;
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement == null) {
            return false;
        }
        if (!jsonElement.isJsonArray()) {
            jsonElement = null;
        }
        if (jsonElement == null || (asJsonArray = jsonElement.getAsJsonArray()) == null) {
            return false;
        }
        return eszJ2B0a(asJsonArray, str2);
    }

    public final boolean eszJ2B0a(JsonArray jsonArray, String str) {
        Iterator<JsonElement> it2 = jsonArray.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            JsonElement next = it2.next();
            if (next.isJsonPrimitive() && next.getAsJsonPrimitive().isString() && Intrinsics.areEqual(next.getAsString(), str)) {
                return true;
            }
        }
        return false;
    }

    public final String ivfTYNl(String caseName) {
        Intrinsics.checkNotNullParameter(caseName, "caseName");
        return aXYSYCVY(caseName, zDWsfFRp());
    }

    public final JsonObject zDWsfFRp() {
        JsonObject jsonObjectYdGaB1bU = JQAVH.ydGaB1bU();
        try {
            JsonObject jsonObjectUYRSwDm = p557s7.XbU7b.eszJ2B0a.uYRSwDm("integrity_config");
            return jsonObjectUYRSwDm == null ? jsonObjectYdGaB1bU : jsonObjectUYRSwDm;
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
