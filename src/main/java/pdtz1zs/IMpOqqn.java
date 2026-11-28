package pdtz1zs;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IMpOqqn {
    public final Map eszJ2B0a = new HashMap();
    public final Map aXYSYCVY = new HashMap();
    public final Map eLbhX59K = new HashMap();

    public final IMpOqqn aXYSYCVY(String str, String str2, int i10) {
        this.eszJ2B0a.put(str, str2);
        this.aXYSYCVY.put(str2, str);
        this.eLbhX59K.put(str, Integer.valueOf(i10));
        return this;
    }

    public final int eszJ2B0a(String str) {
        Integer num = (Integer) this.eLbhX59K.get(str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }
}
