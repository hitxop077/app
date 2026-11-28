package com.google.common.primitives;

import com.google.common.base.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class XbU7b {
    public static long aXYSYCVY(long... jArr) {
        O5Z56VT6.zDWsfFRp(jArr.length > 0);
        long j10 = jArr[0];
        for (int i10 = 1; i10 < jArr.length; i10++) {
            long j11 = jArr[i10];
            if (j11 > j10) {
                j10 = j11;
            }
        }
        return j10;
    }

    public static int eszJ2B0a(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }
}
