package com.google.android.gms.internal.icing;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class TPlO3 {
    public static final byte[] eLbhX59K;
    public static final YcaGN ivfTYNl;
    public static final ByteBuffer zDWsfFRp;
    public static final Charset eszJ2B0a = Charset.forName("UTF-8");
    public static final Charset aXYSYCVY = Charset.forName("ISO-8859-1");

    static {
        byte[] bArr = new byte[0];
        eLbhX59K = bArr;
        zDWsfFRp = ByteBuffer.wrap(bArr);
        QLaNltKD qLaNltKD = new QLaNltKD(bArr, 0, 0, false, null);
        try {
            qLaNltKD.eszJ2B0a(0);
            ivfTYNl = qLaNltKD;
        } catch (Q5YIo e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static Object aXYSYCVY(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static int dUI84(byte[] bArr) {
        int length = bArr.length;
        int iOZ7qYn = oZ7qYn(length, bArr, 0, length);
        if (iOZ7qYn == 0) {
            return 1;
        }
        return iOZ7qYn;
    }

    public static boolean eLbhX59K(byte[] bArr) {
        return Xad7syi.eszJ2B0a(bArr);
    }

    public static Object eszJ2B0a(Object obj) {
        obj.getClass();
        return obj;
    }

    public static int ivfTYNl(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    public static int oZ7qYn(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    public static int osx7Pl0E(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    public static Object rjljd6i(Object obj, Object obj2) {
        return ((HUwff) obj).rjljd6i().aB0u11((HUwff) obj2).qLLw0g();
    }

    public static String zDWsfFRp(byte[] bArr) {
        return new String(bArr, eszJ2B0a);
    }
}
