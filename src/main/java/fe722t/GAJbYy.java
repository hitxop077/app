package fe722t;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GAJbYy {
    public final Map aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String osx7Pl0E;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final LinkedHashMap aXYSYCVY = new LinkedHashMap();
        public String eLbhX59K;
        public final String eszJ2B0a;
        public String ivfTYNl;
        public String osx7Pl0E;
        public String zDWsfFRp;

        public MY3jR(String str) {
            this.eszJ2B0a = str;
        }

        public final MY3jR aXYSYCVY(String str, String str2) {
            this.aXYSYCVY.put(str, str2);
            return this;
        }

        public final MY3jR eLbhX59K(String str) {
            this.zDWsfFRp = str;
            return this;
        }

        public final GAJbYy eszJ2B0a() {
            return new GAJbYy(this.eszJ2B0a, MapsKt.toMap(this.aXYSYCVY), this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, null);
        }

        public final MY3jR ivfTYNl(String str) {
            this.osx7Pl0E = str;
            return this;
        }

        public final MY3jR osx7Pl0E(String str) {
            this.eLbhX59K = str;
            return this;
        }

        public final MY3jR zDWsfFRp(String str) {
            this.ivfTYNl = str;
            return this;
        }
    }

    public GAJbYy(String str, Map map, String str2, String str3, String str4, String str5, DefaultConstructorMarker defaultConstructorMarker) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = map;
        this.eLbhX59K = str2;
        this.zDWsfFRp = str3;
        this.ivfTYNl = str4;
        this.osx7Pl0E = str5;
    }

    public final String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final String eLbhX59K() {
        return this.ivfTYNl;
    }

    public final Map eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final String ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final String osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
