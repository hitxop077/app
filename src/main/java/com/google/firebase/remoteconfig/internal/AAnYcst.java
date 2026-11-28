package com.google.firebase.remoteconfig.internal;

import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst {
    public static final Date oZ7qYn = new Date(0);
    public JSONObject aXYSYCVY;
    public JSONArray dUI84;
    public Date eLbhX59K;
    public JSONObject eszJ2B0a;
    public JSONObject ivfTYNl;
    public long osx7Pl0E;
    public JSONArray zDWsfFRp;

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0887AAnYcst {
        public Date aXYSYCVY;
        public JSONArray eLbhX59K;
        public JSONObject eszJ2B0a;
        public long ivfTYNl;
        public JSONArray osx7Pl0E;
        public JSONObject zDWsfFRp;

        public C0887AAnYcst aXYSYCVY(JSONObject jSONObject) {
            try {
                this.eszJ2B0a = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public C0887AAnYcst dUI84(long j10) {
            this.ivfTYNl = j10;
            return this;
        }

        public C0887AAnYcst eLbhX59K(JSONArray jSONArray) {
            try {
                this.eLbhX59K = new JSONArray(jSONArray.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public AAnYcst eszJ2B0a() {
            return new AAnYcst(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E);
        }

        public C0887AAnYcst ivfTYNl(JSONObject jSONObject) {
            try {
                this.zDWsfFRp = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public C0887AAnYcst osx7Pl0E(JSONArray jSONArray) {
            try {
                this.osx7Pl0E = new JSONArray(jSONArray.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public C0887AAnYcst zDWsfFRp(Date date) {
            this.aXYSYCVY = date;
            return this;
        }

        public C0887AAnYcst() {
            this.eszJ2B0a = new JSONObject();
            this.aXYSYCVY = AAnYcst.oZ7qYn;
            this.eLbhX59K = new JSONArray();
            this.zDWsfFRp = new JSONObject();
            this.ivfTYNl = 0L;
            this.osx7Pl0E = new JSONArray();
        }
    }

    public static AAnYcst aXYSYCVY(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("personalization_metadata_key");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rollout_metadata_key");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        return new AAnYcst(jSONObject.getJSONObject("configs_key"), new Date(jSONObject.getLong("fetch_time_key")), jSONObject.getJSONArray("abt_experiments_key"), jSONObject2, jSONObject.optLong("template_version_number_key"), jSONArrayOptJSONArray);
    }

    public static C0887AAnYcst q1ORKN() {
        return new C0887AAnYcst();
    }

    public static AAnYcst zDWsfFRp(JSONObject jSONObject) {
        return aXYSYCVY(new JSONObject(jSONObject.toString()));
    }

    public JSONObject dUI84() {
        return this.aXYSYCVY;
    }

    public final Map eLbhX59K() throws JSONException {
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < zPJpxWz().length(); i10++) {
            JSONObject jSONObject = zPJpxWz().getJSONObject(i10);
            String string = jSONObject.getString("rolloutId");
            String string2 = jSONObject.getString("variantId");
            JSONArray jSONArray = jSONObject.getJSONArray("affectedParameterKeys");
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                String string3 = jSONArray.getString(i11);
                if (!map.containsKey(string3)) {
                    map.put(string3, new HashMap());
                }
                Map map2 = (Map) map.get(string3);
                if (map2 != null) {
                    map2.put(string, string2);
                }
            }
        }
        return map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AAnYcst) {
            return this.eszJ2B0a.toString().equals(((AAnYcst) obj).toString());
        }
        return false;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public JSONArray ivfTYNl() {
        return this.zDWsfFRp;
    }

    public Date oZ7qYn() {
        return this.eLbhX59K;
    }

    public Set osx7Pl0E(AAnYcst aAnYcst) throws JSONException {
        JSONObject jSONObjectDUI84 = zDWsfFRp(aAnYcst.eszJ2B0a).dUI84();
        Map mapELbhX59K = eLbhX59K();
        Map mapELbhX59K2 = aAnYcst.eLbhX59K();
        HashSet hashSet = new HashSet();
        Iterator<String> itKeys = dUI84().keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!aAnYcst.dUI84().has(next)) {
                hashSet.add(next);
            } else if (!dUI84().get(next).equals(aAnYcst.dUI84().get(next))) {
                hashSet.add(next);
            } else if ((rjljd6i().has(next) && !aAnYcst.rjljd6i().has(next)) || (!rjljd6i().has(next) && aAnYcst.rjljd6i().has(next))) {
                hashSet.add(next);
            } else if (rjljd6i().has(next) && aAnYcst.rjljd6i().has(next) && !rjljd6i().getJSONObject(next).toString().equals(aAnYcst.rjljd6i().getJSONObject(next).toString())) {
                hashSet.add(next);
            } else if (mapELbhX59K.containsKey(next) != mapELbhX59K2.containsKey(next)) {
                hashSet.add(next);
            } else if (mapELbhX59K.containsKey(next) && mapELbhX59K2.containsKey(next) && !((Map) mapELbhX59K.get(next)).equals(mapELbhX59K2.get(next))) {
                hashSet.add(next);
            } else {
                jSONObjectDUI84.remove(next);
            }
        }
        Iterator<String> itKeys2 = jSONObjectDUI84.keys();
        while (itKeys2.hasNext()) {
            hashSet.add(itKeys2.next());
        }
        return hashSet;
    }

    public long qLLw0g() {
        return this.osx7Pl0E;
    }

    public JSONObject rjljd6i() {
        return this.ivfTYNl;
    }

    public String toString() {
        return this.eszJ2B0a.toString();
    }

    public JSONArray zPJpxWz() {
        return this.dUI84;
    }

    public AAnYcst(JSONObject jSONObject, Date date, JSONArray jSONArray, JSONObject jSONObject2, long j10, JSONArray jSONArray2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("configs_key", jSONObject);
        jSONObject3.put("fetch_time_key", date.getTime());
        jSONObject3.put("abt_experiments_key", jSONArray);
        jSONObject3.put("personalization_metadata_key", jSONObject2);
        jSONObject3.put("template_version_number_key", j10);
        jSONObject3.put("rollout_metadata_key", jSONArray2);
        this.aXYSYCVY = jSONObject;
        this.eLbhX59K = date;
        this.zDWsfFRp = jSONArray;
        this.ivfTYNl = jSONObject2;
        this.osx7Pl0E = j10;
        this.dUI84 = jSONArray2;
        this.eszJ2B0a = jSONObject3;
    }
}
