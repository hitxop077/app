package xt;

import java.io.ByteArrayOutputStream;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public abstract class XbU7b {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

    public static byte[] aXYSYCVY(String str) {
        try {
            return eszJ2B0a.eszJ2B0a(str, 0, str.length());
        } catch (Exception e10) {
            throw new RFQ3AA8("exception decoding Hex string: " + e10.getMessage(), e10);
        }
    }

    public static String dUI84(byte[] bArr, int i10, int i11) {
        return AXWzg4r.aXYSYCVY(ivfTYNl(bArr, i10, i11));
    }

    public static byte[] eLbhX59K(String str, int i10, int i11) {
        try {
            return eszJ2B0a.eszJ2B0a(str, i10, i11);
        } catch (Exception e10) {
            throw new RFQ3AA8("exception decoding Hex string: " + e10.getMessage(), e10);
        }
    }

    public static byte[] eszJ2B0a(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            eszJ2B0a.decode(str, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e10) {
            throw new RFQ3AA8("exception decoding Hex string: " + e10.getMessage(), e10);
        }
    }

    public static byte[] ivfTYNl(byte[] bArr, int i10, int i11) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            eszJ2B0a.encode(bArr, i10, i11, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e10) {
            throw new N1vNRFSd("exception encoding Hex string: " + e10.getMessage(), e10);
        }
    }

    public static String osx7Pl0E(byte[] bArr) {
        return dUI84(bArr, 0, bArr.length);
    }

    public static byte[] zDWsfFRp(byte[] bArr) {
        return ivfTYNl(bArr, 0, bArr.length);
    }
}
