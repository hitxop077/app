package Gr;

import kotlin.UByte;
import kotlin.io.encoding.Base64;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public class H8UuVVi implements org.bouncycastle.crypto.N1vNRFSd {
    public static final byte[] dUI84 = {-4, -18, -35, 17, -49, 110, 49, 22, -5, -60, -6, -38, 35, -59, 4, 77, -23, 119, -16, -37, -109, 46, -103, -70, 23, 54, -15, -69, 20, -51, 95, -63, -7, 24, 101, 90, -30, 92, -17, 33, -127, 28, 60, 66, -117, 1, -114, 79, 5, -124, 2, -82, -29, 106, -113, -96, 6, 11, -19, -104, ByteCompanionObject.MAX_VALUE, -44, -45, 31, -21, 52, 44, 81, -22, -56, 72, -85, -14, 42, 104, -94, -3, 58, -50, -52, -75, 112, 14, 86, 8, 12, 118, 18, -65, 114, 19, 71, -100, -73, 93, -121, 21, -95, -106, 41, 16, 123, -102, -57, -13, -111, 120, 111, -99, -98, -78, -79, 50, 117, 25, Base64.padSymbol, -1, 53, -118, 126, 109, 84, -58, ByteCompanionObject.MIN_VALUE, -61, -67, 13, 87, -33, -11, 36, -87, 62, -88, 67, -55, -41, 121, -42, -10, 124, 34, -71, 3, -32, 15, -20, -34, 122, -108, -80, -68, -36, -24, 40, 80, 78, 51, 10, 74, -89, -105, 96, 115, 30, 0, 98, 68, 26, -72, 56, -126, 100, -97, 38, 65, -83, 69, 70, -110, 39, 94, 85, 47, -116, -93, -91, 125, 105, -43, -107, 59, 7, 88, -77, 64, -122, -84, 29, -9, 48, 55, 107, -28, -120, -39, -25, -119, -31, 27, -125, 73, 76, 63, -8, -2, -115, 83, -86, -112, -54, -40, -123, 97, 32, 113, 103, -92, 45, 43, 9, 91, -53, -101, 37, -48, -66, -27, 108, 82, 89, -90, 116, -46, -26, -12, -76, -64, -47, 102, -81, -62, 57, 75, 99, -74};
    public static final byte[] oZ7qYn = {-91, 45, 50, -113, 14, 48, 56, -64, 84, -26, -98, 57, 85, 126, 82, -111, 100, 3, 87, 90, 28, 96, 7, 24, 33, 114, -88, -47, 41, -58, -92, 63, -32, 39, -115, 12, -126, -22, -82, -76, -102, 99, 73, -27, 66, -28, 21, -73, -56, 6, 112, -99, 65, 117, 25, -55, -86, -4, 77, -65, 42, 115, -124, -43, -61, -81, 43, -122, -89, -79, -78, 91, 70, -45, -97, -3, -44, 15, -100, 47, -101, 67, -17, -39, 121, -74, 83, ByteCompanionObject.MAX_VALUE, -63, -16, 35, -25, 37, 94, -75, 30, -94, -33, -90, -2, -84, 34, -7, -30, 74, -68, 53, -54, -18, 120, 5, 107, 81, -31, 89, -93, -14, 113, 86, 17, 106, -119, -108, 101, -116, -69, 119, 60, 123, 40, -85, -46, 49, -34, -60, 95, -52, -49, 118, 44, -72, -40, 46, 54, -37, 105, -77, 20, -107, -66, 98, -95, 59, 22, 102, -23, 92, 108, 109, -83, 55, 97, 75, -71, -29, -70, -15, -96, -123, -125, -38, 71, -59, -80, 51, -6, -106, 111, 110, -62, -10, 80, -1, 93, -87, -114, 23, 27, -105, 125, -20, 88, -9, 31, -5, 124, 9, 13, 122, 103, 69, -121, -36, -24, 79, 29, 78, 4, -21, -8, -13, 62, Base64.padSymbol, -67, -118, -120, -35, -51, 11, 19, -104, 2, -109, ByteCompanionObject.MIN_VALUE, -112, -48, 36, 52, -53, -19, -12, -50, -103, 16, 68, 64, -110, 58, 1, 38, 18, 26, 72, 104, -11, -127, -117, -57, -42, 32, 10, 8, 0, 76, -41, 116};
    public boolean ivfTYNl;
    public final byte[] eszJ2B0a = {-108, 32, -123, 16, -62, -64, 1, -5, 1, -64, -62, 16, -123, 32, -108, 1};
    public int aXYSYCVY = 32;
    public int eLbhX59K = 32 / 2;
    public byte[][] zDWsfFRp = null;
    public byte[][] osx7Pl0E = yxejkub();

    public static byte rtsRj(byte b10, byte b11) {
        byte b12 = 0;
        for (byte b13 = 0; b13 < 8 && b10 != 0 && b11 != 0; b13 = (byte) (b13 + 1)) {
            if ((b11 & 1) != 0) {
                b12 = (byte) (b12 ^ b10);
            }
            byte b14 = (byte) (b10 & ByteCompanionObject.MIN_VALUE);
            b10 = (byte) (b10 << 1);
            if (b14 != 0) {
                b10 = (byte) (b10 ^ 195);
            }
            b11 = (byte) (b11 >> 1);
        }
        return b12;
    }

    public static byte[][] yxejkub() {
        byte[][] bArr = new byte[256][];
        for (int i10 = 0; i10 < 256; i10++) {
            bArr[i10] = new byte[256];
            for (int i11 = 0; i11 < 256; i11++) {
                bArr[i10][i11] = rtsRj((byte) i10, (byte) i11);
            }
        }
        return bArr;
    }

    public final void dUI84(byte[] bArr, int i10, byte[] bArr2, int i11) {
        byte[][] bArr3;
        byte[] bArrBsO5Vo = new byte[16];
        System.arraycopy(bArr, i10, bArrBsO5Vo, 0, 16);
        int i12 = 9;
        if (this.ivfTYNl) {
            for (int i13 = 0; i13 < 9; i13++) {
                bArrBsO5Vo = wt.MY3jR.bsO5Vo(rjljd6i(this.zDWsfFRp[i13], bArrBsO5Vo), 16);
            }
            q1ORKN(bArrBsO5Vo, this.zDWsfFRp[9]);
        } else {
            while (true) {
                bArr3 = this.zDWsfFRp;
                if (i12 <= 0) {
                    break;
                }
                bArrBsO5Vo = wt.MY3jR.bsO5Vo(uTIfLNK0(bArr3[i12], bArrBsO5Vo), 16);
                i12--;
            }
            q1ORKN(bArrBsO5Vo, bArr3[0]);
        }
        System.arraycopy(bArrBsO5Vo, 0, bArr2, i11, 16);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (this.zDWsfFRp == null) {
            throw new IllegalStateException("GOST3412_2015 engine not initialised");
        }
        if (i10 + 16 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i11 + 16 > bArr2.length) {
            throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
        }
        dUI84(bArr, i10, bArr2, i11);
        return 16;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return "GOST3412_2015";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (jqavh instanceof Or.VX4rr) {
            this.ivfTYNl = z10;
            uYRSwDm(((Or.VX4rr) jqavh).aXYSYCVY());
        } else {
            if (jqavh == null) {
                return;
            }
            throw new IllegalArgumentException("invalid parameter passed to GOST3412_2015 init - " + jqavh.getClass().getName());
        }
    }

    public final void ivfTYNl(byte[] bArr, int i10) {
        wt.MY3jR.dUI84(bArr);
        bArr[15] = (byte) i10;
        oZ7qYn(bArr);
    }

    public final void jAM6dcNA(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr[i10] = oZ7qYn[n84TFkA9(bArr[i10])];
        }
    }

    public final void mTWLV(byte[] bArr) {
        for (int i10 = 0; i10 < 16; i10++) {
            rJCQt16(bArr);
        }
    }

    public final int n84TFkA9(byte b10) {
        return b10 & UByte.MAX_VALUE;
    }

    public final void oZ7qYn(byte[] bArr) {
        for (int i10 = 0; i10 < 16; i10++) {
            zPJpxWz(bArr);
        }
    }

    public final void osx7Pl0E(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArrRjljd6i = rjljd6i(bArr, bArr2);
        q1ORKN(bArrRjljd6i, bArr3);
        System.arraycopy(bArr2, 0, bArr3, 0, this.eLbhX59K);
        System.arraycopy(bArrRjljd6i, 0, bArr2, 0, this.eLbhX59K);
    }

    public final byte oyaOvpOs(byte[] bArr) {
        byte b10 = bArr[15];
        for (int i10 = 14; i10 >= 0; i10--) {
            b10 = (byte) (b10 ^ this.osx7Pl0E[n84TFkA9(bArr[i10])][n84TFkA9(this.eszJ2B0a[i10])]);
        }
        return b10;
    }

    public final void q1ORKN(byte[] bArr, byte[] bArr2) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
    }

    public final void qLLw0g(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr[i10] = dUI84[n84TFkA9(bArr[i10])];
        }
    }

    public final void rJCQt16(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 1, bArr2, 0, 15);
        bArr2[15] = bArr[0];
        byte bOyaOvpOs = oyaOvpOs(bArr2);
        System.arraycopy(bArr, 1, bArr, 0, 15);
        bArr[15] = bOyaOvpOs;
    }

    public final byte[] rjljd6i(byte[] bArr, byte[] bArr2) {
        byte[] bArrBsO5Vo = wt.MY3jR.bsO5Vo(bArr, bArr.length);
        q1ORKN(bArrBsO5Vo, bArr2);
        qLLw0g(bArrBsO5Vo);
        oZ7qYn(bArrBsO5Vo);
        return bArrBsO5Vo;
    }

    public final byte[] uTIfLNK0(byte[] bArr, byte[] bArr2) {
        byte[] bArrBsO5Vo = wt.MY3jR.bsO5Vo(bArr, bArr.length);
        q1ORKN(bArrBsO5Vo, bArr2);
        mTWLV(bArrBsO5Vo);
        jAM6dcNA(bArrBsO5Vo);
        return bArrBsO5Vo;
    }

    public final void uYRSwDm(byte[] bArr) {
        int i10;
        if (bArr.length != this.aXYSYCVY) {
            throw new IllegalArgumentException("Key length invalid. Key needs to be 32 byte - 256 bit!!!");
        }
        this.zDWsfFRp = new byte[10][];
        for (int i11 = 0; i11 < 10; i11++) {
            this.zDWsfFRp[i11] = new byte[this.eLbhX59K];
        }
        int i12 = this.eLbhX59K;
        byte[] bArr2 = new byte[i12];
        byte[] bArr3 = new byte[i12];
        int i13 = 0;
        while (true) {
            i10 = this.eLbhX59K;
            if (i13 >= i10) {
                break;
            }
            byte[][] bArr4 = this.zDWsfFRp;
            byte[] bArr5 = bArr4[0];
            byte b10 = bArr[i13];
            bArr2[i13] = b10;
            bArr5[i13] = b10;
            byte[] bArr6 = bArr4[1];
            byte b11 = bArr[i10 + i13];
            bArr3[i13] = b11;
            bArr6[i13] = b11;
            i13++;
        }
        byte[] bArr7 = new byte[i10];
        for (int i14 = 1; i14 < 5; i14++) {
            for (int i15 = 1; i15 <= 8; i15++) {
                ivfTYNl(bArr7, ((i14 - 1) * 8) + i15);
                osx7Pl0E(bArr7, bArr2, bArr3);
            }
            int i16 = i14 * 2;
            System.arraycopy(bArr2, 0, this.zDWsfFRp[i16], 0, this.eLbhX59K);
            System.arraycopy(bArr3, 0, this.zDWsfFRp[i16 + 1], 0, this.eLbhX59K);
        }
    }

    public final void zPJpxWz(byte[] bArr) {
        byte bOyaOvpOs = oyaOvpOs(bArr);
        System.arraycopy(bArr, 0, bArr, 1, 15);
        bArr[0] = bOyaOvpOs;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
    }
}
