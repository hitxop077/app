package Db;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AliKj1I {
    public final Map eszJ2B0a = new LinkedHashMap();

    public final JsonElement aXYSYCVY(String key, JsonElement element) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        return (JsonElement) this.eszJ2B0a.put(key, element);
    }

    public final JsonObject eszJ2B0a() {
        return new JsonObject(this.eszJ2B0a);
    }
}
