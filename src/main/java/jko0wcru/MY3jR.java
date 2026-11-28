package jko0wcru;

import besgcl9a.LNd998w;
import dwu4u.Bv3FS;
import dwu4u.GU39Hcg;
import dwu4u.RkdvoZ;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static boolean aXYSYCVY;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final List eLbhX59K = new ArrayList();
    public static final Set zDWsfFRp = new HashSet();

    /* JADX INFO: renamed from: jko0wcru.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C1480MY3jR {
        public List aXYSYCVY;
        public String eszJ2B0a;

        public C1480MY3jR(String eventName, List deprecateParams) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(deprecateParams, "deprecateParams");
            this.eszJ2B0a = eventName;
            this.aXYSYCVY = deprecateParams;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final void eLbhX59K(List list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.aXYSYCVY = list;
        }

        public final List eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    public static final void eLbhX59K(Map parameters, String eventName) {
        if (btgy23u.MY3jR.zDWsfFRp(MY3jR.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            if (aXYSYCVY) {
                ArrayList<String> arrayList = new ArrayList(parameters.keySet());
                for (C1480MY3jR c1480MY3jR : new ArrayList(eLbhX59K)) {
                    if (Intrinsics.areEqual(c1480MY3jR.aXYSYCVY(), eventName)) {
                        for (String str : arrayList) {
                            if (c1480MY3jR.eszJ2B0a().contains(str)) {
                                parameters.remove(str);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, MY3jR.class);
        }
    }

    public static final void eszJ2B0a() {
        if (btgy23u.MY3jR.zDWsfFRp(MY3jR.class)) {
            return;
        }
        try {
            aXYSYCVY = true;
            eszJ2B0a.aXYSYCVY();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, MY3jR.class);
        }
    }

    public static final void zDWsfFRp(List events) {
        if (btgy23u.MY3jR.zDWsfFRp(MY3jR.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(events, "events");
            if (aXYSYCVY) {
                Iterator it2 = events.iterator();
                while (it2.hasNext()) {
                    if (zDWsfFRp.contains(((LNd998w) it2.next()).getName())) {
                        it2.remove();
                    }
                }
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, MY3jR.class);
        }
    }

    public final synchronized void aXYSYCVY() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            GU39Hcg gU39HcgRJCQt16 = Bv3FS.rJCQt16(O5Z56VT6.uTIfLNK0(), false);
            if (gU39HcgRJCQt16 == null) {
                return;
            }
            String strQLLw0g = gU39HcgRJCQt16.qLLw0g();
            if (strQLLw0g != null && strQLLw0g.length() > 0) {
                JSONObject jSONObject = new JSONObject(strQLLw0g);
                eLbhX59K.clear();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(key);
                    if (jSONObject2 != null) {
                        if (jSONObject2.optBoolean("is_deprecated_event")) {
                            Set set = zDWsfFRp;
                            Intrinsics.checkNotNullExpressionValue(key, "key");
                            set.add(key);
                        } else {
                            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("deprecated_param");
                            Intrinsics.checkNotNullExpressionValue(key, "key");
                            C1480MY3jR c1480MY3jR = new C1480MY3jR(key, new ArrayList());
                            if (jSONArrayOptJSONArray != null) {
                                c1480MY3jR.eLbhX59K(RkdvoZ.uTIfLNK0(jSONArrayOptJSONArray));
                            }
                            eLbhX59K.add(c1480MY3jR);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }
}
