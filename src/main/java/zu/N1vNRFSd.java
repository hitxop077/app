package zu;

import com.android.volley.Cache;
import com.android.volley.NetworkResponse;
import com.android.volley.toolbox.HttpHeaderParser;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class N1vNRFSd {
    public static final Cache.Entry eszJ2B0a(NetworkResponse networkResponse) {
        String str = LksRT6.vskcqLTQ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, String> map = networkResponse.headers;
        String str2 = map != null ? map.get("Date") : null;
        long dateAsEpoch = str2 != null ? HttpHeaderParser.parseDateAsEpoch(str2) : 0L;
        String str3 = map != null ? map.get("ETag") : null;
        Cache.Entry entry = new Cache.Entry();
        entry.data = networkResponse.data;
        entry.etag = str3;
        entry.softTtl = 180000 + jCurrentTimeMillis;
        entry.ttl = jCurrentTimeMillis + 1000;
        entry.serverDate = dateAsEpoch;
        entry.responseHeaders = map;
        return entry;
    }
}
