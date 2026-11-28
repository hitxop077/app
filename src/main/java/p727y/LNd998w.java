package p727y;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p579t.W7Cnq5;
import p669w.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final Map eszJ2B0a = new HashMap();

    public LNd998w(int i10, int i11) {
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
    }

    public static String eLbhX59K(String str, int i10) {
        if (str == null) {
            return str;
        }
        String strTrim = str.trim();
        return strTrim.length() > i10 ? strTrim.substring(0, i10) : strTrim;
    }

    public final String aXYSYCVY(String str) {
        if (str != null) {
            return eLbhX59K(str, this.eLbhX59K);
        }
        throw new IllegalArgumentException("Custom attribute key must not be null.");
    }

    public synchronized Map eszJ2B0a() {
        return Collections.unmodifiableMap(new HashMap(this.eszJ2B0a));
    }

    public synchronized void ivfTYNl(Map map) {
        try {
            int i10 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String strAXYSYCVY = aXYSYCVY((String) entry.getKey());
                if (this.eszJ2B0a.size() < this.aXYSYCVY || this.eszJ2B0a.containsKey(strAXYSYCVY)) {
                    String str = (String) entry.getValue();
                    this.eszJ2B0a.put(strAXYSYCVY, str == null ? "" : eLbhX59K(str, this.eLbhX59K));
                } else {
                    i10++;
                }
            }
            if (i10 > 0) {
                W7Cnq5.osx7Pl0E().qLLw0g("Ignored " + i10 + " entries when adding custom keys. Maximum allowable: " + this.aXYSYCVY);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized boolean zDWsfFRp(String str, String str2) {
        String strAXYSYCVY = aXYSYCVY(str);
        if (this.eszJ2B0a.size() >= this.aXYSYCVY && !this.eszJ2B0a.containsKey(strAXYSYCVY)) {
            W7Cnq5.osx7Pl0E().qLLw0g("Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.aXYSYCVY);
            return false;
        }
        String strELbhX59K = eLbhX59K(str2, this.eLbhX59K);
        if (HicDZW.eImdmIyv((String) this.eszJ2B0a.get(strAXYSYCVY), strELbhX59K)) {
            return false;
        }
        Map map = this.eszJ2B0a;
        if (str2 == null) {
            strELbhX59K = "";
        }
        map.put(strAXYSYCVY, strELbhX59K);
        return true;
    }
}
