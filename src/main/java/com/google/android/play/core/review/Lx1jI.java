package com.google.android.play.core.review;

import android.os.Bundle;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Lx1jI {
    public static final Set eszJ2B0a = new HashSet(Arrays.asList(SFMiYa.NATIVE, "unity"));
    public static final Map aXYSYCVY = new HashMap();
    public static final b8fb4bsn.HicDZW eLbhX59K = new b8fb4bsn.HicDZW("PlayCoreVersion");

    public static synchronized Map aXYSYCVY() {
        Map map;
        map = aXYSYCVY;
        map.put("java", 11004);
        return map;
    }

    public static Bundle eszJ2B0a() {
        Bundle bundle = new Bundle();
        Map mapAXYSYCVY = aXYSYCVY();
        bundle.putInt("playcore_version_code", ((Integer) mapAXYSYCVY.get("java")).intValue());
        if (mapAXYSYCVY.containsKey(SFMiYa.NATIVE)) {
            bundle.putInt("playcore_native_version", ((Integer) mapAXYSYCVY.get(SFMiYa.NATIVE)).intValue());
        }
        if (mapAXYSYCVY.containsKey("unity")) {
            bundle.putInt("playcore_unity_version", ((Integer) mapAXYSYCVY.get("unity")).intValue());
        }
        return bundle;
    }
}
