package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class S104V {
    public static final byte[] aXYSYCVY;
    public static final Charset eszJ2B0a;

    static {
        Charset.forName("US-ASCII");
        eszJ2B0a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        aXYSYCVY = bArr;
        ByteBuffer.wrap(bArr);
        int i10 = ZIAa4n.eszJ2B0a;
        try {
            new AjKBk(bArr, 0, 0, false, null).eLbhX59K(0);
        } catch (MHwrO e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int aXYSYCVY(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    public static Object eLbhX59K(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("messageType");
    }

    public static int eszJ2B0a(boolean z10) {
        return z10 ? 1231 : 1237;
    }
}
