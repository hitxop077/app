package fe6rs;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QLaNltKD {
    public final Map eszJ2B0a = new HashMap();

    public final CWlPQz9u aXYSYCVY() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.eszJ2B0a.entrySet()) {
            map.put((String) entry.getKey(), Collections.unmodifiableMap(new HashMap((Map) entry.getValue())));
        }
        return new CWlPQz9u(Collections.unmodifiableMap(map), null);
    }

    public final QLaNltKD eszJ2B0a(String str, String str2, String str3) {
        if (!this.eszJ2B0a.containsKey(str2)) {
            this.eszJ2B0a.put(str2, new HashMap());
        }
        ((Map) this.eszJ2B0a.get(str2)).put(str, str3);
        return this;
    }
}
