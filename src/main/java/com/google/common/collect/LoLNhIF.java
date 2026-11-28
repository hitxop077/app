package com.google.common.collect;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LoLNhIF {
    public static Object[] aXYSYCVY(Object[] objArr, int i10) {
        if (objArr.length != 0) {
            objArr = Arrays.copyOf(objArr, 0);
        }
        return Arrays.copyOf(objArr, i10);
    }

    public static Map dUI84(int i10) {
        return IWF8xU2q.q1ORKN(i10);
    }

    public static Map eLbhX59K(int i10) {
        return FjjWA4N.createWithExpectedSize(i10);
    }

    public static Object[] eszJ2B0a(Object[] objArr, int i10, int i11, Object[] objArr2) {
        return Arrays.copyOfRange(objArr, i10, i11, objArr2.getClass());
    }

    public static Set ivfTYNl(int i10) {
        return HUwff.createWithExpectedSize(i10);
    }

    public static FgkUs1 oZ7qYn(FgkUs1 fgkUs1) {
        return fgkUs1.q1ORKN();
    }

    public static Map osx7Pl0E() {
        return FjjWA4N.create();
    }

    public static Map zDWsfFRp(int i10) {
        return MCUSO.createWithExpectedSize(i10);
    }
}
