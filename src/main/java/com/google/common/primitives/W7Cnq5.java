package com.google.common.primitives;

import com.google.common.base.O5Z56VT6;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class W7Cnq5 {
    public static final Map aXYSYCVY;
    public static final Map eszJ2B0a;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap(16);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(16);
        eszJ2B0a(linkedHashMap, linkedHashMap2, Boolean.TYPE, Boolean.class);
        eszJ2B0a(linkedHashMap, linkedHashMap2, Byte.TYPE, Byte.class);
        eszJ2B0a(linkedHashMap, linkedHashMap2, Character.TYPE, Character.class);
        eszJ2B0a(linkedHashMap, linkedHashMap2, Double.TYPE, Double.class);
        eszJ2B0a(linkedHashMap, linkedHashMap2, Float.TYPE, Float.class);
        eszJ2B0a(linkedHashMap, linkedHashMap2, Integer.TYPE, Integer.class);
        eszJ2B0a(linkedHashMap, linkedHashMap2, Long.TYPE, Long.class);
        eszJ2B0a(linkedHashMap, linkedHashMap2, Short.TYPE, Short.class);
        eszJ2B0a(linkedHashMap, linkedHashMap2, Void.TYPE, Void.class);
        eszJ2B0a = Collections.unmodifiableMap(linkedHashMap);
        aXYSYCVY = Collections.unmodifiableMap(linkedHashMap2);
    }

    public static Set aXYSYCVY() {
        return aXYSYCVY.keySet();
    }

    public static Class eLbhX59K(Class cls) {
        O5Z56VT6.uYRSwDm(cls);
        Class cls2 = (Class) aXYSYCVY.get(cls);
        return cls2 == null ? cls : cls2;
    }

    public static void eszJ2B0a(Map map, Map map2, Class cls, Class cls2) {
        map.put(cls, cls2);
        map2.put(cls2, cls);
    }

    public static Class zDWsfFRp(Class cls) {
        O5Z56VT6.uYRSwDm(cls);
        Class cls2 = (Class) eszJ2B0a.get(cls);
        return cls2 == null ? cls : cls2;
    }
}
