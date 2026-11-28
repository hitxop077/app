package dwu4u;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmXmcSi {
    public static final JmXmcSi eszJ2B0a = new JmXmcSi();
    public static final ConcurrentHashMap aXYSYCVY = new ConcurrentHashMap();

    public static final void aXYSYCVY(String key, JSONObject value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        aXYSYCVY.put(key, value);
    }

    public static final JSONObject eszJ2B0a(String accessToken) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        return (JSONObject) aXYSYCVY.get(accessToken);
    }
}
