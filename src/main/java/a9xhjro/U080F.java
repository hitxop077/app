package a9xhjro;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class U080F {
    public static final Set eszJ2B0a = new HashSet(Arrays.asList("app_update", p497q7.SFMiYa.SELLAR_RATING_REVIEW));
    public static final Set aXYSYCVY = new HashSet(Arrays.asList(p497q7.SFMiYa.NATIVE, "unity"));
    public static final Map eLbhX59K = new HashMap();
    public static final O5Z56VT6 zDWsfFRp = new O5Z56VT6("PlayCoreVersion");

    public static synchronized Map eszJ2B0a(String str) {
        Map map;
        try {
            map = eLbhX59K;
            if (!map.containsKey("app_update")) {
                HashMap map2 = new HashMap();
                map2.put("java", 11004);
                map.put("app_update", map2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (Map) map.get("app_update");
    }
}
