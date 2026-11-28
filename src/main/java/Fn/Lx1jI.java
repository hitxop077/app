package Fn;

import Gn.Gyx10a;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI {
    public static final Lx1jI eszJ2B0a = new Lx1jI();

    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    public final boolean aXYSYCVY(JsonArray jsonArray, Gyx10a gyx10a) {
        if (jsonArray == null || jsonArray.isEmpty()) {
            return true;
        }
        Iterator it2 = jsonArray.iterator();
        boolean z10 = true;
        while (it2.hasNext()) {
            JsonElement jsonElement = (JsonElement) it2.next();
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            String strDUI84 = jsonPrimitive != null ? jsonPrimitive.dUI84() : null;
            if (strDUI84 != null && strDUI84.length() != 0) {
                boolean z11 = strDUI84.charAt(0) == '!';
                if (z11) {
                    strDUI84 = strDUI84.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strDUI84, "substring(...)");
                }
                if (strDUI84.length() > 0) {
                    boolean zEszJ2B0a = SFMiYa.eszJ2B0a(gyx10a.getVerticalData(strDUI84));
                    if (z10) {
                        if (z11) {
                            zEszJ2B0a = !zEszJ2B0a;
                        }
                        if (zEszJ2B0a) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                }
            }
            if (!z10) {
                break;
            }
        }
        return z10;
    }

    public final boolean eszJ2B0a(JsonObject jsonObject, Gyx10a verticalData) {
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(verticalData, "verticalData");
        if (jsonObject == null || (jsonElement = (JsonElement) jsonObject.get("vkeys")) == null) {
            return true;
        }
        JsonArray<JsonElement> jsonArray = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
        if (jsonArray == null || jsonArray.isEmpty()) {
            return true;
        }
        while (true) {
            boolean z10 = false;
            for (JsonElement jsonElement2 : jsonArray) {
                if (!z10) {
                    if (aXYSYCVY(jsonElement2 instanceof JsonArray ? (JsonArray) jsonElement2 : null, verticalData)) {
                    }
                }
                z10 = true;
            }
            return z10;
        }
    }
}
