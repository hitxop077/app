package ds0pr2c;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w {
    public final String aXYSYCVY;
    public final List eLbhX59K;
    public final String eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final Set ivfTYNl = new CopyOnWriteArraySet();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set aXYSYCVY() {
            HashSet hashSet = new HashSet();
            Iterator it2 = LNd998w.eszJ2B0a().iterator();
            while (it2.hasNext()) {
                hashSet.add(((LNd998w) it2.next()).eLbhX59K());
            }
            return hashSet;
        }

        public final Set eLbhX59K() {
            return new HashSet(LNd998w.eszJ2B0a());
        }

        public final void eszJ2B0a(JSONObject jSONObject) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(key);
                if (jSONObjectOptJSONObject != null) {
                    String k10 = jSONObjectOptJSONObject.optString("k");
                    String v10 = jSONObjectOptJSONObject.optString("v");
                    Intrinsics.checkNotNullExpressionValue(k10, "k");
                    if (k10.length() != 0) {
                        Set setEszJ2B0a = LNd998w.eszJ2B0a();
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        List listSplit$default = StringsKt.split$default((CharSequence) k10, new String[]{","}, false, 0, 6, (Object) null);
                        Intrinsics.checkNotNullExpressionValue(v10, "v");
                        setEszJ2B0a.add(new LNd998w(key, listSplit$default, v10, null));
                    }
                }
            }
        }

        public final void zDWsfFRp(String rulesFromServer) {
            Intrinsics.checkNotNullParameter(rulesFromServer, "rulesFromServer");
            try {
                LNd998w.eszJ2B0a().clear();
                eszJ2B0a(new JSONObject(rulesFromServer));
            } catch (JSONException unused) {
            }
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ LNd998w(String str, List list, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, str2);
    }

    public static final /* synthetic */ Set eszJ2B0a() {
        if (btgy23u.MY3jR.zDWsfFRp(LNd998w.class)) {
            return null;
        }
        try {
            return ivfTYNl;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, LNd998w.class);
            return null;
        }
    }

    public final List aXYSYCVY() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            return new ArrayList(this.eLbhX59K);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final String eLbhX59K() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            return this.eszJ2B0a;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final String zDWsfFRp() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            return this.aXYSYCVY;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public LNd998w(String str, List list, String str2) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = list;
    }
}
