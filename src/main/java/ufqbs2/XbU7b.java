package ufqbs2;

import dwu4u.Bv3FS;
import dwu4u.GU39Hcg;
import dwu4u.RkdvoZ;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import p012a8.QSF.unxpZGuGQEiNMG;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class XbU7b {
    public static boolean aXYSYCVY;
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static HashSet eLbhX59K = new HashSet();
    public static Map zDWsfFRp = new HashMap();

    public static final void eszJ2B0a() {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return;
        }
        try {
            eszJ2B0a.aXYSYCVY();
            HashSet hashSet = eLbhX59K;
            if (hashSet == null || hashSet.isEmpty()) {
                Map map = zDWsfFRp;
                if (map != null) {
                    if (map.isEmpty()) {
                    }
                }
                aXYSYCVY = false;
                return;
            }
            aXYSYCVY = true;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
        }
    }

    public final void aXYSYCVY() {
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
                eLbhX59K = new HashSet();
                zDWsfFRp = new HashMap();
                JSONArray jSONArrayUTIfLNK0 = gU39HcgRJCQt16.uTIfLNK0();
                if (jSONArrayUTIfLNK0 == null || jSONArrayUTIfLNK0.length() == 0 || (length = jSONArrayUTIfLNK0.length()) <= 0) {
                    return;
                }
                while (true) {
                    int i11 = i10 + 1;
                    JSONObject jSONObject = jSONArrayUTIfLNK0.getJSONObject(i10);
                    boolean zHas = jSONObject.has("key");
                    boolean zHas2 = jSONObject.has("value");
                    if (zHas && zHas2) {
                        String sensitiveParamsScope = jSONObject.getString("key");
                        JSONArray jSONArray = jSONObject.getJSONArray("value");
                        if (sensitiveParamsScope != null && jSONArray != null && (hashSetQ1ORKN = RkdvoZ.q1ORKN(jSONArray)) != null) {
                            if (sensitiveParamsScope.equals("_MTSDK_Default_")) {
                                eLbhX59K = hashSetQ1ORKN;
                            } else {
                                Map map = zDWsfFRp;
                                Intrinsics.checkNotNullExpressionValue(sensitiveParamsScope, "sensitiveParamsScope");
                                map.put(sensitiveParamsScope, hashSetQ1ORKN);
                            }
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

    public final boolean zDWsfFRp(String str, HashSet hashSet) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            if (eLbhX59K.contains(str)) {
                return true;
            }
            return (hashSet == null || hashSet.isEmpty() || !hashSet.contains(str)) ? false : true;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }

    public static final void eLbhX59K(Map parameters, String str) {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            Intrinsics.checkNotNullParameter(str, pdEt.vzHv);
            if (aXYSYCVY) {
                HashSet hashSet = eLbhX59K;
                if (hashSet == null || hashSet.isEmpty()) {
                    if (!zDWsfFRp.containsKey(str)) {
                        return;
                    }
                }
                JSONArray jSONArray = new JSONArray();
                try {
                    HashSet hashSet2 = (HashSet) zDWsfFRp.get(str);
                    for (String str2 : new ArrayList(parameters.keySet())) {
                        if (eszJ2B0a.zDWsfFRp(str2, hashSet2)) {
                            parameters.remove(str2);
                            jSONArray.put(str2);
                        }
                    }
                } catch (Exception unused) {
                }
                if (jSONArray.length() > 0) {
                    parameters.put(unxpZGuGQEiNMG.vlzOOiHEVxc, jSONArray.toString());
                }
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
        }
    }
}
