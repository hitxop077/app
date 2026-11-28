package com.google.common.base;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class VVpVRy extends W7Cnq5 {
    public static int aXYSYCVY(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static boolean eszJ2B0a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
