package androidx.camera.core.impl;

import android.util.ArrayMap;
import android.util.Pair;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class JnxaAci {
    public static final JnxaAci aXYSYCVY = new JnxaAci(new ArrayMap());
    public final Map eszJ2B0a;

    public JnxaAci(Map map) {
        this.eszJ2B0a = map;
    }

    public static JnxaAci aXYSYCVY() {
        return aXYSYCVY;
    }

    public static JnxaAci eLbhX59K(JnxaAci jnxaAci) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : jnxaAci.ivfTYNl()) {
            arrayMap.put(str, jnxaAci.zDWsfFRp(str));
        }
        return new JnxaAci(arrayMap);
    }

    public static JnxaAci eszJ2B0a(Pair pair) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put((String) pair.first, pair.second);
        return new JnxaAci(arrayMap);
    }

    public Set ivfTYNl() {
        return this.eszJ2B0a.keySet();
    }

    public final String toString() {
        return "android.hardware.camera2.CaptureRequest.setTag.CX";
    }

    public Object zDWsfFRp(String str) {
        return this.eszJ2B0a.get(str);
    }
}
