package com.google.common.collect;

import java.util.Arrays;
import kotlin.UByte;
import kotlin.UShort;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class OhhnIqrf {
    public static int aXYSYCVY(int i10, int i11) {
        return i10 & (~i11);
    }

    public static void dUI84(Object obj) {
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
    }

    public static int eLbhX59K(int i10, int i11) {
        return i10 & i11;
    }

    public static Object eszJ2B0a(int i10) {
        if (i10 >= 2 && i10 <= 1073741824 && Integer.highestOneBit(i10) == i10) {
            if (i10 <= 256) {
                return new byte[i10];
            }
            return i10 <= 65536 ? new short[i10] : new int[i10];
        }
        throw new IllegalArgumentException("must be power of 2 between 2^1 and 2^30: " + i10);
    }

    public static int ivfTYNl(int i10) {
        return (i10 < 32 ? 4 : 2) * (i10 + 1);
    }

    public static int oZ7qYn(Object obj, int i10) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i10] & UByte.MAX_VALUE;
        }
        return obj instanceof short[] ? ((short[]) obj)[i10] & UShort.MAX_VALUE : ((int[]) obj)[i10];
    }

    public static int osx7Pl0E(Object obj, Object obj2, int i10, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iELbhX59K = B7jyquGm.eLbhX59K(obj);
        int i11 = iELbhX59K & i10;
        int iOZ7qYn = oZ7qYn(obj3, i11);
        if (iOZ7qYn == 0) {
            return -1;
        }
        int iAXYSYCVY = aXYSYCVY(iELbhX59K, i10);
        int i12 = -1;
        while (true) {
            int i13 = iOZ7qYn - 1;
            int i14 = iArr[i13];
            if (aXYSYCVY(i14, i10) == iAXYSYCVY && com.google.common.base.VVpVRy.eszJ2B0a(obj, objArr[i13]) && (objArr2 == null || com.google.common.base.VVpVRy.eszJ2B0a(obj2, objArr2[i13]))) {
                int iELbhX59K2 = eLbhX59K(i14, i10);
                if (i12 == -1) {
                    rjljd6i(obj3, i11, iELbhX59K2);
                    return i13;
                }
                iArr[i12] = zDWsfFRp(iArr[i12], iELbhX59K2, i10);
                return i13;
            }
            int iELbhX59K3 = eLbhX59K(i14, i10);
            if (iELbhX59K3 == 0) {
                return -1;
            }
            i12 = i13;
            iOZ7qYn = iELbhX59K3;
        }
    }

    public static void rjljd6i(Object obj, int i10, int i11) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i10] = (byte) i11;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i10] = (short) i11;
        } else {
            ((int[]) obj)[i10] = i11;
        }
    }

    public static int zDWsfFRp(int i10, int i11, int i12) {
        return (i10 & (~i12)) | (i11 & i12);
    }

    public static int zPJpxWz(int i10) {
        return Math.max(4, B7jyquGm.eszJ2B0a(i10 + 1, 1.0d));
    }
}
