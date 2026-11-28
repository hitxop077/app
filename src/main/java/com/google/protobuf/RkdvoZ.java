package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RkdvoZ {
    public static final ByteBuffer ivfTYNl;
    public static final HicDZW osx7Pl0E;
    public static final byte[] zDWsfFRp;
    public static final Charset eszJ2B0a = Charset.forName("US-ASCII");
    public static final Charset aXYSYCVY = Charset.forName("UTF-8");
    public static final Charset eLbhX59K = Charset.forName("ISO-8859-1");

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w extends N1vNRFSd {
        int getInt(int i10);

        void lJEvO(int i10);

        @Override // com.google.protobuf.RkdvoZ.N1vNRFSd
        LNd998w zPJpxWz(int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        int getNumber();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd extends List, RandomAccess {
        boolean rJCQt16();

        void uTIfLNK0();

        N1vNRFSd zPJpxWz(int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        boolean eszJ2B0a(int i10);
    }

    static {
        byte[] bArr = new byte[0];
        zDWsfFRp = bArr;
        ivfTYNl = ByteBuffer.wrap(bArr);
        osx7Pl0E = HicDZW.zPJpxWz(bArr);
    }

    public static Object aXYSYCVY(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static boolean dUI84(byte[] bArr) {
        return OhhnIqrf.rtsRj(bArr);
    }

    public static int eLbhX59K(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    public static Object eszJ2B0a(Object obj) {
        obj.getClass();
        return obj;
    }

    public static int ivfTYNl(byte[] bArr, int i10, int i11) {
        int iOZ7qYn = oZ7qYn(i11, bArr, i10, i11);
        if (iOZ7qYn == 0) {
            return 1;
        }
        return iOZ7qYn;
    }

    public static int oZ7qYn(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    public static int osx7Pl0E(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    public static String rjljd6i(byte[] bArr) {
        return new String(bArr, aXYSYCVY);
    }

    public static int zDWsfFRp(byte[] bArr) {
        return ivfTYNl(bArr, 0, bArr.length);
    }
}
