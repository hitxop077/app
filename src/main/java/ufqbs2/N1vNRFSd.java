package ufqbs2;

import dwu4u.Bv3FS;
import dwu4u.GU39Hcg;
import dwu4u.RkdvoZ;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public static boolean aXYSYCVY;
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static Map eLbhX59K = new HashMap();

    public static final void eszJ2B0a() {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return;
        }
        try {
            eszJ2B0a.eLbhX59K();
            if (eLbhX59K.isEmpty()) {
                return;
            }
            aXYSYCVY = true;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
        }
    }

    public static final String zDWsfFRp(String eventName) {
        String strAXYSYCVY;
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            return (!aXYSYCVY || (strAXYSYCVY = eszJ2B0a.aXYSYCVY(eventName)) == null) ? eventName : strAXYSYCVY;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
            return null;
        }
    }

    public final String aXYSYCVY(String str) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            for (String str2 : eLbhX59K.keySet()) {
                HashSet hashSet = (HashSet) eLbhX59K.get(str2);
                if (hashSet != null && hashSet.contains(str)) {
                    return str2;
                }
            }
            return null;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final void eLbhX59K() {
        int length;
        HashSet hashSetQ1ORKN;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            int i10 = 0;
            GU39Hcg gU39HcgRJCQt16 = Bv3FS.rJCQt16(O5Z56VT6.uTIfLNK0(), false);
            if (gU39HcgRJCQt16 == null) {
                return;
            }
            try {
                eLbhX59K = new HashMap();
                JSONArray jSONArrayZPJpxWz = gU39HcgRJCQt16.zPJpxWz();
                if (jSONArrayZPJpxWz == null || jSONArrayZPJpxWz.length() == 0 || (length = jSONArrayZPJpxWz.length()) <= 0) {
                    return;
                }
                while (true) {
                    int i11 = i10 + 1;
                    JSONObject jSONObject = jSONArrayZPJpxWz.getJSONObject(i10);
                    boolean zHas = jSONObject.has("key");
                    boolean zHas2 = jSONObject.has("value");
                    if (zHas && zHas2) {
                        String redactedString = jSONObject.getString("key");
                        JSONArray jSONArray = jSONObject.getJSONArray("value");
                        if (redactedString != null && (hashSetQ1ORKN = RkdvoZ.q1ORKN(jSONArray)) != null) {
                            Map map = eLbhX59K;
                            Intrinsics.checkNotNullExpressionValue(redactedString, "redactedString");
                            map.put(redactedString, hashSetQ1ORKN);
                        }
                    }
                    if (i11 >= length) {
                        return;
                    } else {
                        i10 = i11;
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }
}
