package y6wqyh;

import dwu4u.Bv3FS;
import dwu4u.GU39Hcg;
import dwu4u.RkdvoZ;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static boolean aXYSYCVY;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final String eLbhX59K = MY3jR.class.getCanonicalName();
    public static final List zDWsfFRp = new ArrayList();
    public static final Set ivfTYNl = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: y6wqyh.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C2357MY3jR {
        public Map aXYSYCVY;
        public String eszJ2B0a;

        public C2357MY3jR(String eventName, Map restrictiveParams) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(restrictiveParams, "restrictiveParams");
            this.eszJ2B0a = eventName;
            this.aXYSYCVY = restrictiveParams;
        }

        public final Map aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final void eLbhX59K(Map map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.aXYSYCVY = map;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public static final void eszJ2B0a() {
        if (btgy23u.MY3jR.zDWsfFRp(MY3jR.class)) {
            return;
        }
        try {
            aXYSYCVY = true;
            eszJ2B0a.eLbhX59K();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, MY3jR.class);
        }
    }

    public static final String ivfTYNl(String eventName) {
        if (btgy23u.MY3jR.zDWsfFRp(MY3jR.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            return (aXYSYCVY && eszJ2B0a.zDWsfFRp(eventName)) ? "_removed_" : eventName;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, MY3jR.class);
            return null;
        }
    }

    public static final void osx7Pl0E(Map parameters, String eventName) {
        if (btgy23u.MY3jR.zDWsfFRp(MY3jR.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            if (aXYSYCVY) {
                HashMap map = new HashMap();
                for (String str : new ArrayList(parameters.keySet())) {
                    String strAXYSYCVY = eszJ2B0a.aXYSYCVY(eventName, str);
                    if (strAXYSYCVY != null) {
                        map.put(str, strAXYSYCVY);
                        parameters.remove(str);
                    }
                }
                if (map.isEmpty()) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject.put((String) entry.getKey(), (String) entry.getValue());
                    }
                    parameters.put("_restrictedParams", jSONObject.toString());
                } catch (JSONException unused) {
                }
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, MY3jR.class);
        }
    }

    public final String aXYSYCVY(String str, String str2) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            for (C2357MY3jR c2357MY3jR : new ArrayList(zDWsfFRp)) {
                if (c2357MY3jR != null && Intrinsics.areEqual(str, c2357MY3jR.eszJ2B0a())) {
                    for (String str3 : c2357MY3jR.aXYSYCVY().keySet()) {
                        if (Intrinsics.areEqual(str2, str3)) {
                            return (String) c2357MY3jR.aXYSYCVY().get(str3);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
        return null;
    }

    public final void eLbhX59K() {
        String strQLLw0g;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            GU39Hcg gU39HcgRJCQt16 = Bv3FS.rJCQt16(O5Z56VT6.uTIfLNK0(), false);
            if (gU39HcgRJCQt16 == null || (strQLLw0g = gU39HcgRJCQt16.qLLw0g()) == null || strQLLw0g.length() == 0) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strQLLw0g);
            zDWsfFRp.clear();
            ivfTYNl.clear();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(key);
                if (jSONObject2 != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("restrictive_param");
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    C2357MY3jR c2357MY3jR = new C2357MY3jR(key, new HashMap());
                    if (jSONObjectOptJSONObject != null) {
                        c2357MY3jR.eLbhX59K(RkdvoZ.yxejkub(jSONObjectOptJSONObject));
                        zDWsfFRp.add(c2357MY3jR);
                    }
                    if (jSONObject2.has("process_event_name")) {
                        ivfTYNl.add(c2357MY3jR.eszJ2B0a());
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final boolean zDWsfFRp(String str) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            return ivfTYNl.contains(str);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }
}
