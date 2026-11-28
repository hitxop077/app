package net.one97.paytm.nativesdk.orflow.promo.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/model/JsonUtils;", "", "<init>", "()V", "getObject", "jsonObject", "Lorg/json/JSONObject;", "key", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JsonUtils {
    public static final int $stable = 0;
    public static final JsonUtils INSTANCE = new JsonUtils();

    private JsonUtils() {
    }

    public final Object getObject(JSONObject jsonObject, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (jsonObject == null) {
            return null;
        }
        try {
            return jsonObject.get(key);
        } catch (JSONException unused) {
            return null;
        }
    }
}
