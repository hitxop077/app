package com.google.crypto.tink.shaded.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class DrXCNOo9 {
    public static final DrXCNOo9 eLbhX59K = new DrXCNOo9();
    public final ConcurrentMap aXYSYCVY = new ConcurrentHashMap();
    public final IJQvNt eszJ2B0a = new Qq2TyU2J();

    public static DrXCNOo9 eszJ2B0a() {
        return eLbhX59K;
    }

    public CuakH3s9 aXYSYCVY(Class cls, CuakH3s9 cuakH3s9) {
        IMpOqqn.aXYSYCVY(cls, "messageType");
        IMpOqqn.aXYSYCVY(cuakH3s9, "schema");
        return (CuakH3s9) this.aXYSYCVY.putIfAbsent(cls, cuakH3s9);
    }

    public CuakH3s9 eLbhX59K(Class cls) {
        CuakH3s9 cuakH3s9AXYSYCVY;
        IMpOqqn.aXYSYCVY(cls, "messageType");
        CuakH3s9 cuakH3s9EszJ2B0a = (CuakH3s9) this.aXYSYCVY.get(cls);
        return (cuakH3s9EszJ2B0a != null || (cuakH3s9AXYSYCVY = aXYSYCVY(cls, (cuakH3s9EszJ2B0a = this.eszJ2B0a.eszJ2B0a(cls)))) == null) ? cuakH3s9EszJ2B0a : cuakH3s9AXYSYCVY;
    }

    public CuakH3s9 zDWsfFRp(Object obj) {
        return eLbhX59K(obj.getClass());
    }
}
