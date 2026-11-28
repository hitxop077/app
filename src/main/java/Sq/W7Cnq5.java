package Sq;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class W7Cnq5 {
    public static final Map eLbhX59K;
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();
    public static final CopyOnWriteArraySet aXYSYCVY = new CopyOnWriteArraySet();

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r10 = OkHttpClient.class.getPackage();
        String name = r10 != null ? r10.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        linkedHashMap.put(OkHttpClient.class.getName(), "okhttp.OkHttpClient");
        linkedHashMap.put(Oq.XbU7b.class.getName(), "okhttp.Http2");
        linkedHashMap.put(Kq.LNd998w.class.getName(), "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        eLbhX59K = MapsKt.toMap(linkedHashMap);
    }

    public final void aXYSYCVY() {
        try {
            for (Map.Entry entry : eLbhX59K.entrySet()) {
                eLbhX59K((String) entry.getKey(), (String) entry.getValue());
            }
        } catch (RuntimeException e10) {
            e10.printStackTrace();
        }
    }

    public final void eLbhX59K(String str, String str2) {
        Level level;
        Logger logger = Logger.getLogger(str);
        if (aXYSYCVY.add(logger)) {
            logger.setUseParentHandlers(false);
            if (Log.isLoggable(str2, 3)) {
                level = Level.FINE;
            } else {
                level = Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING;
            }
            logger.setLevel(level);
            logger.addHandler(GU39Hcg.eszJ2B0a);
        }
    }

    public final void eszJ2B0a(String loggerName, int i10, String message, Throwable th2) {
        int iMin;
        Intrinsics.checkNotNullParameter(loggerName, "loggerName");
        Intrinsics.checkNotNullParameter(message, "message");
        String strZDWsfFRp = zDWsfFRp(loggerName);
        if (Log.isLoggable(strZDWsfFRp, i10)) {
            if (th2 != null) {
                message = message + '\n' + Log.getStackTraceString(th2);
            }
            String str = message;
            int length = str.length();
            int i11 = 0;
            while (i11 < length) {
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '\n', i11, false, 4, (Object) null);
                if (iIndexOf$default == -1) {
                    iIndexOf$default = length;
                }
                while (true) {
                    iMin = Math.min(iIndexOf$default, i11 + 4000);
                    String strSubstring = str.substring(i11, iMin);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    Log.println(i10, strZDWsfFRp, strSubstring);
                    if (iMin >= iIndexOf$default) {
                        break;
                    } else {
                        i11 = iMin;
                    }
                }
                i11 = iMin + 1;
            }
        }
    }

    public final String zDWsfFRp(String str) {
        String str2 = (String) eLbhX59K.get(str);
        return str2 == null ? StringsKt.take(str, 23) : str2;
    }
}
