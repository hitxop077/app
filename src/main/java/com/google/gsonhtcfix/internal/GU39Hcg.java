package com.google.gsonhtcfix.internal;

import java.lang.reflect.Type;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class GU39Hcg {
    public static final Map aXYSYCVY;
    public static final Map eszJ2B0a;

    static {
        HashMap map = new HashMap(16);
        HashMap map2 = new HashMap(16);
        eszJ2B0a(map, map2, Boolean.TYPE, Boolean.class);
        eszJ2B0a(map, map2, Byte.TYPE, Byte.class);
        eszJ2B0a(map, map2, Character.TYPE, Character.class);
        eszJ2B0a(map, map2, Double.TYPE, Double.class);
        eszJ2B0a(map, map2, Float.TYPE, Float.class);
        eszJ2B0a(map, map2, Integer.TYPE, Integer.class);
        eszJ2B0a(map, map2, Long.TYPE, Long.class);
        eszJ2B0a(map, map2, Short.TYPE, Short.class);
        eszJ2B0a(map, map2, Void.TYPE, Void.class);
        eszJ2B0a = Collections.unmodifiableMap(map);
        aXYSYCVY = Collections.unmodifiableMap(map2);
    }

    public static boolean aXYSYCVY(Type type) {
        return eszJ2B0a.containsKey(type);
    }

    public static void eszJ2B0a(Map map, Map map2, Class cls, Class cls2) {
        map.put(cls, cls2);
        map2.put(cls2, cls);
    }
}
