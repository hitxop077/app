package Wi;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public static final C0221MY3jR oZ7qYn = new C0221MY3jR(null);
    public static final int rjljd6i = 8;
    public Integer aXYSYCVY;
    public String dUI84;
    public JSONArray eLbhX59K;
    public String eszJ2B0a;
    public Map ivfTYNl;
    public String osx7Pl0E;
    public JSONObject zDWsfFRp;

    /* JADX INFO: renamed from: Wi.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0221MY3jR {
        public /* synthetic */ C0221MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0221MY3jR() {
        }
    }

    public MY3jR(String str, Integer num, JSONArray headersArray, JSONObject headerJsonOb, Map map, String str2, String str3) {
        Intrinsics.checkNotNullParameter(headersArray, "headersArray");
        Intrinsics.checkNotNullParameter(headerJsonOb, "headerJsonOb");
        this.aXYSYCVY = 0;
        this.eLbhX59K = new JSONArray();
        new JSONObject();
        this.eszJ2B0a = str;
        this.aXYSYCVY = num;
        this.eLbhX59K = headersArray;
        this.zDWsfFRp = headerJsonOb;
        this.ivfTYNl = map;
        this.osx7Pl0E = str2;
        this.dUI84 = str3;
    }

    public final JSONObject aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final Map eLbhX59K() {
        return this.ivfTYNl;
    }

    public final String eszJ2B0a() {
        return this.dUI84;
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "HttpRequest{url='" + this.eszJ2B0a + "', timeoutMs=" + this.aXYSYCVY + ", headersArray=" + this.eLbhX59K + ", headerJsonOb=" + this.zDWsfFRp + ", headersMap=" + this.ivfTYNl + ", method='" + this.osx7Pl0E + "', data='" + this.dUI84 + "'}";
    }

    public final String zDWsfFRp() {
        return this.osx7Pl0E;
    }
}
