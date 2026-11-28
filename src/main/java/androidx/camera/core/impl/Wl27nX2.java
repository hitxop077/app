package androidx.camera.core.impl;

import android.util.ArrayMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Wl27nX2 extends JnxaAci {
    public Wl27nX2(Map map) {
        super(map);
    }

    public static Wl27nX2 dUI84() {
        return new Wl27nX2(new ArrayMap());
    }

    public static Wl27nX2 oZ7qYn(JnxaAci jnxaAci) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : jnxaAci.ivfTYNl()) {
            arrayMap.put(str, jnxaAci.zDWsfFRp(str));
        }
        return new Wl27nX2(arrayMap);
    }

    public void osx7Pl0E(JnxaAci jnxaAci) {
        Map map;
        Map map2 = this.eszJ2B0a;
        if (map2 == null || (map = jnxaAci.eszJ2B0a) == null) {
            return;
        }
        map2.putAll(map);
    }

    public void rjljd6i(String str, Object obj) {
        this.eszJ2B0a.put(str, obj);
    }
}
