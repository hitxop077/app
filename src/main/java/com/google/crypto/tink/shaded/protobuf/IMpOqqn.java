package com.google.crypto.tink.shaded.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class IMpOqqn {
    public static final byte[] eLbhX59K;
    public static final JQAVH ivfTYNl;
    public static final ByteBuffer zDWsfFRp;
    public static final Charset eszJ2B0a = Charset.forName("UTF-8");
    public static final Charset aXYSYCVY = Charset.forName("ISO-8859-1");

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w extends List, RandomAccess {
        boolean rJCQt16();

        void uTIfLNK0();

        LNd998w zPJpxWz(int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        boolean eszJ2B0a(int i10);
    }

    static {
        byte[] bArr = new byte[0];
        eLbhX59K = bArr;
        zDWsfFRp = ByteBuffer.wrap(bArr);
        ivfTYNl = JQAVH.rjljd6i(bArr);
    }

    public static Object aXYSYCVY(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static boolean dUI84(byte[] bArr) {
        return Wg91SLQ.rtsRj(bArr);
    }

    public static int eLbhX59K(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    public static Object eszJ2B0a(Object obj) {
        obj.getClass();
        return obj;
    }

    public static int ivfTYNl(byte[] bArr, int i10, int i11) {
        int iRjljd6i = rjljd6i(i11, bArr, i10, i11);
        if (iRjljd6i == 0) {
            return 1;
        }
        return iRjljd6i;
    }

    public static Object oZ7qYn(Object obj, Object obj2) {
        return ((QLaNltKD) obj).zDWsfFRp().mtvoSHYx((QLaNltKD) obj2).yxejkub();
    }

    public static int osx7Pl0E(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    public static int rjljd6i(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    public static int zDWsfFRp(byte[] bArr) {
        return ivfTYNl(bArr, 0, bArr.length);
    }

    public static String zPJpxWz(byte[] bArr) {
        return new String(bArr, eszJ2B0a);
    }
}
