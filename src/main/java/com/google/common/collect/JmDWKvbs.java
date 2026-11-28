package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class JmDWKvbs {
    public static Object[] aXYSYCVY(Object... objArr) {
        eLbhX59K(objArr, objArr.length);
        return objArr;
    }

    public static Object[] dUI84(Collection collection, Object[] objArr) {
        int size = collection.size();
        if (objArr.length < size) {
            objArr = ivfTYNl(objArr, size);
        }
        zDWsfFRp(collection, objArr);
        if (objArr.length > size) {
            objArr[size] = null;
        }
        return objArr;
    }

    public static Object[] eLbhX59K(Object[] objArr, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            eszJ2B0a(objArr[i11], i11);
        }
        return objArr;
    }

    public static Object eszJ2B0a(Object obj, int i10) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i10);
    }

    public static Object[] ivfTYNl(Object[] objArr, int i10) {
        return LoLNhIF.aXYSYCVY(objArr, i10);
    }

    public static Object[] oZ7qYn(Object[] objArr, int i10, int i11, Object[] objArr2) {
        com.google.common.base.O5Z56VT6.jAM6dcNA(i10, i10 + i11, objArr.length);
        if (objArr2.length < i11) {
            objArr2 = ivfTYNl(objArr2, i11);
        } else if (objArr2.length > i11) {
            objArr2[i11] = null;
        }
        System.arraycopy(objArr, i10, objArr2, 0, i11);
        return objArr2;
    }

    public static Object[] osx7Pl0E(Collection collection) {
        return zDWsfFRp(collection, new Object[collection.size()]);
    }

    public static Object[] zDWsfFRp(Iterable iterable, Object[] objArr) {
        Iterator it2 = iterable.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            objArr[i10] = it2.next();
            i10++;
        }
        return objArr;
    }
}
