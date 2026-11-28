package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd {
    public static final com.google.common.collect.GAJbYy zDWsfFRp = com.google.common.collect.GAJbYy.of("_syn", "_err", "_el");
    public long aXYSYCVY;
    public Map eLbhX59K;
    public String eszJ2B0a;

    public N1vNRFSd(String str, long j10, Map map) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = j10;
        HashMap map2 = new HashMap();
        this.eLbhX59K = map2;
        if (map != null) {
            map2.putAll(map);
        }
    }

    public static Object eLbhX59K(String str, Object obj, Object obj2) {
        if (zDWsfFRp.contains(str) && (obj2 instanceof Double)) {
            return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
        }
        if (str.startsWith("_")) {
            if (!(obj instanceof String) && obj != null) {
                return obj;
            }
        } else {
            if (obj instanceof Double) {
                return obj2;
            }
            if (obj instanceof Long) {
                return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
            }
            if (obj instanceof String) {
                return obj2.toString();
            }
        }
        return obj2;
    }

    public final Object aXYSYCVY(String str) {
        if (this.eLbhX59K.containsKey(str)) {
            return this.eLbhX59K.get(str);
        }
        return null;
    }

    public final /* synthetic */ Object clone() {
        return new N1vNRFSd(this.eszJ2B0a, this.aXYSYCVY, new HashMap(this.eLbhX59K));
    }

    public final Map dUI84() {
        return this.eLbhX59K;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        if (this.aXYSYCVY == n1vNRFSd.aXYSYCVY && this.eszJ2B0a.equals(n1vNRFSd.eszJ2B0a)) {
            return this.eLbhX59K.equals(n1vNRFSd.eLbhX59K);
        }
        return false;
    }

    public final long eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        long j10 = this.aXYSYCVY;
        return ((iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31) + this.eLbhX59K.hashCode();
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final void osx7Pl0E(String str) {
        this.eszJ2B0a = str;
    }

    public final String toString() {
        return "Event{name='" + this.eszJ2B0a + "', timestamp=" + this.aXYSYCVY + ", params=" + String.valueOf(this.eLbhX59K) + "}";
    }

    public final void zDWsfFRp(String str, Object obj) {
        if (obj == null) {
            this.eLbhX59K.remove(str);
        } else {
            this.eLbhX59K.put(str, eLbhX59K(str, this.eLbhX59K.get(str), obj));
        }
    }
}
