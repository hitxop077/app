package com.google.android.gms.internal.mlkit_vision_text_common;

import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ItX6BnZf {
    public static int aXYSYCVY(Object obj, Object obj2, int i10, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iEszJ2B0a = GMtmhHQ.eszJ2B0a(obj);
        int i11 = iEszJ2B0a & i10;
        int iELbhX59K = eLbhX59K(obj3, i11);
        if (iELbhX59K != 0) {
            int i12 = ~i10;
            int i13 = iEszJ2B0a & i12;
            int i14 = -1;
            while (true) {
                int i15 = iELbhX59K - 1;
                int i16 = iArr[i15];
                int i17 = i16 & i10;
                if ((i16 & i12) != i13 || !HNT2T7wl.eszJ2B0a(obj, objArr[i15]) || (objArr2 != null && !HNT2T7wl.eszJ2B0a(obj2, objArr2[i15]))) {
                    if (i17 == 0) {
                        break;
                    }
                    i14 = i15;
                    iELbhX59K = i17;
                } else {
                    if (i14 == -1) {
                        ivfTYNl(obj3, i11, i17);
                        return i15;
                    }
                    iArr[i14] = (iArr[i14] & i12) | (i17 & i10);
                    return i15;
                }
            }
        }
        return -1;
    }

    public static int eLbhX59K(Object obj, int i10) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i10] & UByte.MAX_VALUE;
        }
        return obj instanceof short[] ? (char) ((short[]) obj)[i10] : ((int[]) obj)[i10];
    }

    public static int eszJ2B0a(int i10) {
        return (i10 < 32 ? 4 : 2) * (i10 + 1);
    }

    public static void ivfTYNl(Object obj, int i10, int i11) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i10] = (byte) i11;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i10] = (short) i11;
        } else {
            ((int[]) obj)[i10] = i11;
        }
    }

    public static Object zDWsfFRp(int i10) {
        if (i10 >= 2 && i10 <= 1073741824 && Integer.highestOneBit(i10) == i10) {
            if (i10 <= 256) {
                return new byte[i10];
            }
            return i10 <= 65536 ? new short[i10] : new int[i10];
        }
        throw new IllegalArgumentException("must be power of 2 between 2^1 and 2^30: " + i10);
    }
}
