package wjevkne;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd implements RFQ3AA8 {
    public final Map eLbhX59K;
    public volatile Map zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements LNd998w {
        public final String eszJ2B0a;

        public AAnYcst(String str) {
            this.eszJ2B0a = str;
        }

        public boolean equals(Object obj) {
            if (obj instanceof AAnYcst) {
                return this.eszJ2B0a.equals(((AAnYcst) obj).eszJ2B0a);
            }
            return false;
        }

        @Override // wjevkne.LNd998w
        public String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.eszJ2B0a + "'}";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final Map ivfTYNl;
        public static final String zDWsfFRp;
        public boolean eszJ2B0a = true;
        public Map aXYSYCVY = ivfTYNl;
        public boolean eLbhX59K = true;

        static {
            String strDUI84 = dUI84();
            zDWsfFRp = strDUI84;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strDUI84)) {
                map.put("User-Agent", Collections.singletonList(new AAnYcst(strDUI84)));
            }
            ivfTYNl = Collections.unmodifiableMap(map);
        }

        public static String dUI84() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb2 = new StringBuilder(property.length());
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = property.charAt(i10);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb2.append(cCharAt);
                } else {
                    sb2.append('?');
                }
            }
            return sb2.toString();
        }

        public MY3jR aXYSYCVY(String str, LNd998w lNd998w) {
            if (this.eLbhX59K && "User-Agent".equalsIgnoreCase(str)) {
                return oZ7qYn(str, lNd998w);
            }
            ivfTYNl();
            osx7Pl0E(str).add(lNd998w);
            return this;
        }

        public N1vNRFSd eLbhX59K() {
            this.eszJ2B0a = true;
            return new N1vNRFSd(this.aXYSYCVY);
        }

        public MY3jR eszJ2B0a(String str, String str2) {
            return aXYSYCVY(str, new AAnYcst(str2));
        }

        public final void ivfTYNl() {
            if (this.eszJ2B0a) {
                this.eszJ2B0a = false;
                this.aXYSYCVY = zDWsfFRp();
            }
        }

        public MY3jR oZ7qYn(String str, LNd998w lNd998w) {
            ivfTYNl();
            if (lNd998w == null) {
                this.aXYSYCVY.remove(str);
            } else {
                List listOsx7Pl0E = osx7Pl0E(str);
                listOsx7Pl0E.clear();
                listOsx7Pl0E.add(lNd998w);
            }
            if (this.eLbhX59K && "User-Agent".equalsIgnoreCase(str)) {
                this.eLbhX59K = false;
            }
            return this;
        }

        public final List osx7Pl0E(String str) {
            List list = (List) this.aXYSYCVY.get(str);
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            this.aXYSYCVY.put(str, arrayList);
            return arrayList;
        }

        public final Map zDWsfFRp() {
            HashMap map = new HashMap(this.aXYSYCVY.size());
            for (Map.Entry entry : this.aXYSYCVY.entrySet()) {
                map.put(entry.getKey(), new ArrayList((Collection) entry.getValue()));
            }
            return map;
        }
    }

    public N1vNRFSd(Map map) {
        this.eLbhX59K = Collections.unmodifiableMap(map);
    }

    public final String aXYSYCVY(List list) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strEszJ2B0a = ((LNd998w) list.get(i10)).eszJ2B0a();
            if (!TextUtils.isEmpty(strEszJ2B0a)) {
                sb2.append(strEszJ2B0a);
                if (i10 != list.size() - 1) {
                    sb2.append(',');
                }
            }
        }
        return sb2.toString();
    }

    public final Map eLbhX59K() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.eLbhX59K.entrySet()) {
            String strAXYSYCVY = aXYSYCVY((List) entry.getValue());
            if (!TextUtils.isEmpty(strAXYSYCVY)) {
                map.put(entry.getKey(), strAXYSYCVY);
            }
        }
        return map;
    }

    public boolean equals(Object obj) {
        if (obj instanceof N1vNRFSd) {
            return this.eLbhX59K.equals(((N1vNRFSd) obj).eLbhX59K);
        }
        return false;
    }

    @Override // wjevkne.RFQ3AA8
    public Map eszJ2B0a() {
        if (this.zDWsfFRp == null) {
            synchronized (this) {
                try {
                    if (this.zDWsfFRp == null) {
                        this.zDWsfFRp = Collections.unmodifiableMap(eLbhX59K());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.zDWsfFRp;
    }

    public int hashCode() {
        return this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.eLbhX59K + '}';
    }
}
