package com.google.android.gms.internal.icing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Bv3FS {
    public static final Map eszJ2B0a = new androidx.collection.MY3jR();
    public static final String[] aXYSYCVY = {"key", "value"};

    public static synchronized void eszJ2B0a() {
        Map map = eszJ2B0a;
        Iterator it2 = map.values().iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
        map.clear();
    }
}
