package p604to;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MY3jR {
    public static final void aXYSYCVY(JsonObject jsonObject, String... keys) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(keys, "keys");
        for (String str : keys) {
            jsonObject.remove(str);
        }
    }

    public static final String eszJ2B0a(JsonObject jsonObject, String key, String str) {
        String asString;
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            JsonElement jsonElement = jsonObject.get(key);
            return (jsonElement == null || (asString = jsonElement.getAsString()) == null) ? str : asString;
        } catch (Exception unused) {
        }
    }
}
