package com.google.android.gms.internal.common;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class NUIvmoc {
    public static Object aXYSYCVY(Class cls, String str, Object obj, boolean z10, Gyx10a... gyx10aArr) {
        int length = gyx10aArr.length;
        Class<?>[] clsArr = new Class[length];
        Object[] objArr = new Object[length];
        Object obj2 = null;
        if (gyx10aArr.length <= 0) {
            return cls.getDeclaredMethod(str, clsArr).invoke(null, objArr);
        }
        Gyx10a gyx10a = gyx10aArr[0];
        obj2.getClass();
        throw null;
    }

    public static Object eszJ2B0a(Class cls, String str, Gyx10a... gyx10aArr) {
        return aXYSYCVY(cls, "isIsolated", null, false, gyx10aArr);
    }
}
