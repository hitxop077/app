package com.google.android.gms.internal.measurement;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class X7A0Z9c {
    public static final byte[] aXYSYCVY;
    public static final Charset eszJ2B0a;

    static {
        Charset.forName("US-ASCII");
        eszJ2B0a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        aXYSYCVY = bArr;
        ByteBuffer.wrap(bArr);
        ZbNvtLI.eLbhX59K(bArr, 0, bArr.length, false);
    }

    public static int aXYSYCVY(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    public static boolean dUI84(Si68Zh si68Zh) {
        return false;
    }

    public static int eLbhX59K(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    public static int eszJ2B0a(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    public static Object ivfTYNl(Object obj) {
        obj.getClass();
        return obj;
    }

    public static Object osx7Pl0E(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static int zDWsfFRp(byte[] bArr) {
        int length = bArr.length;
        int iEszJ2B0a = eszJ2B0a(length, bArr, 0, length);
        if (iEszJ2B0a == 0) {
            return 1;
        }
        return iEszJ2B0a;
    }
}
