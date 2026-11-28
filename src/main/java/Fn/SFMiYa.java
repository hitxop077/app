package Fn;

import En.JmXmcSi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class SFMiYa {
    public static final boolean aXYSYCVY(JmXmcSi jmXmcSi, String key) {
        Intrinsics.checkNotNullParameter(jmXmcSi, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        JsonObject propertiesMap = jmXmcSi.getPropertiesMap();
        JsonElement jsonElement = propertiesMap != null ? (JsonElement) propertiesMap.get(key) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        return eszJ2B0a(jsonPrimitive != null ? jsonPrimitive.dUI84() : null);
    }

    public static final String eLbhX59K(JmXmcSi jmXmcSi, String key) {
        Intrinsics.checkNotNullParameter(jmXmcSi, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        JsonObject propertiesMap = jmXmcSi.getPropertiesMap();
        JsonElement jsonElement = propertiesMap != null ? (JsonElement) propertiesMap.get(key) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return jsonPrimitive.dUI84();
        }
        return null;
    }

    public static final boolean eszJ2B0a(Object obj) {
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue() == 1.0d;
        }
        if (!(obj instanceof String)) {
            return false;
        }
        String string = StringsKt.trim((CharSequence) obj).toString();
        return Intrinsics.areEqual(string, "1") || Intrinsics.areEqual(string, "1.0") || StringsKt.equals(string, "true", true);
    }
}
