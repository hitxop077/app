package net.one97.paytm.notification;

import android.content.Context;
import java.util.Map;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.storefront.utils.SFConstants;
import p466p6.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class MY3jR {
    public static MY3jR aXYSYCVY;
    public final String eszJ2B0a = MY3jR.class.getName();

    public static void eLbhX59K(Context context) {
        synchronized (MY3jR.class) {
            try {
                if (aXYSYCVY == null) {
                    aXYSYCVY = new MY3jR();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static MY3jR eszJ2B0a() {
        return aXYSYCVY;
    }

    public final void aXYSYCVY(String str, Map map, String str2) {
        str2.getClass();
        if (str2.equals("signal") || str2.equals("all")) {
            ivfTYNl(str, map);
        }
    }

    public final void ivfTYNl(String str, Object obj) {
        if (str == null) {
            return;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (map.isEmpty()) {
                return;
            }
            map.put("appVersion", "10.86.13");
            if (p497q7.LNd998w.ajI4U(CJRJarvisApplication.getAppContext()).booleanValue()) {
                map.put("ui_theme", SFConstants.UI_TYPE_DARK);
            } else {
                map.put("ui_theme", "light");
            }
        }
        p066c2.MY3jR.qLLw0g(new Lx1jI(str, obj, 0));
    }

    public void zDWsfFRp(String str, Map map, String str2) {
        aXYSYCVY(str, map, str2);
    }
}
