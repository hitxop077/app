package androidx.camera.core.impl;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MCUSO {
    public static final Object eszJ2B0a = new Object();
    public static final Map aXYSYCVY = new HashMap();

    public static EY5bX eszJ2B0a(Object obj) {
        EY5bX eY5bX;
        synchronized (eszJ2B0a) {
            eY5bX = (EY5bX) aXYSYCVY.get(obj);
        }
        return eY5bX == null ? EY5bX.eszJ2B0a : eY5bX;
    }
}
