package Gr;

import kotlin.UByte;
import kotlin.io.encoding.Base64;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public class ZKBAd implements org.bouncycastle.crypto.N1vNRFSd {
    public static byte[] eLbhX59K = {-39, 120, -7, -60, 25, -35, -75, -19, 40, -23, -3, 121, 74, -96, -40, -99, -58, 126, 55, -125, 43, 118, 83, -114, 98, 76, 100, -120, 68, -117, -5, -94, 23, -102, 89, -11, -121, -77, 79, 19, 97, 69, 109, -115, 9, -127, 125, 50, -67, -113, 64, -21, -122, -73, 123, 11, -16, -107, 33, 34, 92, 107, 78, -126, 84, -42, 101, -109, -50, 96, -78, 28, 115, 86, -64, 20, -89, -116, -15, -36, 18, 117, -54, 31, 59, -66, -28, -47, 66, Base64.padSymbol, -44, 48, -93, 60, -74, 38, 111, -65, 14, -38, 70, 105, 7, 87, 39, -14, 29, -101, -68, -108, 67, 3, -8, 17, -57, -10, -112, -17, 62, -25, 6, -61, -43, 47, -56, 102, 30, -41, 8, -24, -22, -34, ByteCompanionObject.MIN_VALUE, 82, -18, -9, -124, -86, 114, -84, 53, 77, 106, 42, -106, 26, -46, 113, 90, 21, 73, 116, 75, -97, -48, 94, 4, 24, -92, -20, -62, -32, 65, 110, 15, 81, -53, -52, 36, -111, -81, 80, -95, -12, 112, 57, -103, 124, 58, -123, 35, -72, -76, 122, -4, 2, 54, 91, 37, 85, -105, 49, 45, 93, -6, -104, -29, -118, -110, -82, 5, -33, 41, 16, 103, 108, -70, -55, -45, 0, -26, -49, -31, -98, -88, 44, 99, 22, 1, 63, 88, -30, -119, -87, 13, 56, 52, 27, -85, 51, -1, -80, -69, 72, 12, 95, -71, -79, -51, 46, -59, -13, -37, 71, -27, -91, -100, 119, 10, -90, 32, 104, -2, ByteCompanionObject.MAX_VALUE, -63, -83};
    public boolean aXYSYCVY;
    public int[] eszJ2B0a;

    private void ivfTYNl(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iOZ7qYn = ((bArr[i10 + 7] & UByte.MAX_VALUE) << 8) + (bArr[i10 + 6] & UByte.MAX_VALUE);
        int iOZ7qYn2 = ((bArr[i10 + 5] & UByte.MAX_VALUE) << 8) + (bArr[i10 + 4] & UByte.MAX_VALUE);
        int iOZ7qYn3 = ((bArr[i10 + 3] & UByte.MAX_VALUE) << 8) + (bArr[i10 + 2] & UByte.MAX_VALUE);
        int iOZ7qYn4 = ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) + (bArr[i10] & UByte.MAX_VALUE);
        for (int i12 = 60; i12 >= 44; i12 -= 4) {
            iOZ7qYn = oZ7qYn(iOZ7qYn, 11) - ((((~iOZ7qYn2) & iOZ7qYn4) + (iOZ7qYn3 & iOZ7qYn2)) + this.eszJ2B0a[i12 + 3]);
            iOZ7qYn2 = oZ7qYn(iOZ7qYn2, 13) - ((((~iOZ7qYn3) & iOZ7qYn) + (iOZ7qYn4 & iOZ7qYn3)) + this.eszJ2B0a[i12 + 2]);
            iOZ7qYn3 = oZ7qYn(iOZ7qYn3, 14) - ((((~iOZ7qYn4) & iOZ7qYn2) + (iOZ7qYn & iOZ7qYn4)) + this.eszJ2B0a[i12 + 1]);
            iOZ7qYn4 = oZ7qYn(iOZ7qYn4, 15) - ((((~iOZ7qYn) & iOZ7qYn3) + (iOZ7qYn2 & iOZ7qYn)) + this.eszJ2B0a[i12]);
        }
        int[] iArr = this.eszJ2B0a;
        int iOZ7qYn5 = iOZ7qYn - iArr[iOZ7qYn2 & 63];
        int iOZ7qYn6 = iOZ7qYn2 - iArr[iOZ7qYn3 & 63];
        int iOZ7qYn7 = iOZ7qYn3 - iArr[iOZ7qYn4 & 63];
        int iOZ7qYn8 = iOZ7qYn4 - iArr[iOZ7qYn5 & 63];
        for (int i13 = 40; i13 >= 20; i13 -= 4) {
            iOZ7qYn5 = oZ7qYn(iOZ7qYn5, 11) - ((((~iOZ7qYn6) & iOZ7qYn8) + (iOZ7qYn7 & iOZ7qYn6)) + this.eszJ2B0a[i13 + 3]);
            iOZ7qYn6 = oZ7qYn(iOZ7qYn6, 13) - ((((~iOZ7qYn7) & iOZ7qYn5) + (iOZ7qYn8 & iOZ7qYn7)) + this.eszJ2B0a[i13 + 2]);
            iOZ7qYn7 = oZ7qYn(iOZ7qYn7, 14) - ((((~iOZ7qYn8) & iOZ7qYn6) + (iOZ7qYn5 & iOZ7qYn8)) + this.eszJ2B0a[i13 + 1]);
            iOZ7qYn8 = oZ7qYn(iOZ7qYn8, 15) - ((((~iOZ7qYn5) & iOZ7qYn7) + (iOZ7qYn6 & iOZ7qYn5)) + this.eszJ2B0a[i13]);
        }
        int[] iArr2 = this.eszJ2B0a;
        int iOZ7qYn9 = iOZ7qYn5 - iArr2[iOZ7qYn6 & 63];
        int iOZ7qYn10 = iOZ7qYn6 - iArr2[iOZ7qYn7 & 63];
        int iOZ7qYn11 = iOZ7qYn7 - iArr2[iOZ7qYn8 & 63];
        int iOZ7qYn12 = iOZ7qYn8 - iArr2[iOZ7qYn9 & 63];
        for (int i14 = 16; i14 >= 0; i14 -= 4) {
            iOZ7qYn9 = oZ7qYn(iOZ7qYn9, 11) - ((((~iOZ7qYn10) & iOZ7qYn12) + (iOZ7qYn11 & iOZ7qYn10)) + this.eszJ2B0a[i14 + 3]);
            iOZ7qYn10 = oZ7qYn(iOZ7qYn10, 13) - ((((~iOZ7qYn11) & iOZ7qYn9) + (iOZ7qYn12 & iOZ7qYn11)) + this.eszJ2B0a[i14 + 2]);
            iOZ7qYn11 = oZ7qYn(iOZ7qYn11, 14) - ((((~iOZ7qYn12) & iOZ7qYn10) + (iOZ7qYn9 & iOZ7qYn12)) + this.eszJ2B0a[i14 + 1]);
            iOZ7qYn12 = oZ7qYn(iOZ7qYn12, 15) - ((((~iOZ7qYn9) & iOZ7qYn11) + (iOZ7qYn10 & iOZ7qYn9)) + this.eszJ2B0a[i14]);
        }
        bArr2[i11] = (byte) iOZ7qYn12;
        bArr2[i11 + 1] = (byte) (iOZ7qYn12 >> 8);
        bArr2[i11 + 2] = (byte) iOZ7qYn11;
        bArr2[i11 + 3] = (byte) (iOZ7qYn11 >> 8);
        bArr2[i11 + 4] = (byte) iOZ7qYn10;
        bArr2[i11 + 5] = (byte) (iOZ7qYn10 >> 8);
        bArr2[i11 + 6] = (byte) iOZ7qYn9;
        bArr2[i11 + 7] = (byte) (iOZ7qYn9 >> 8);
    }

    private void osx7Pl0E(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iOZ7qYn = ((bArr[i10 + 7] & UByte.MAX_VALUE) << 8) + (bArr[i10 + 6] & UByte.MAX_VALUE);
        int iOZ7qYn2 = ((bArr[i10 + 5] & UByte.MAX_VALUE) << 8) + (bArr[i10 + 4] & UByte.MAX_VALUE);
        int iOZ7qYn3 = ((bArr[i10 + 3] & UByte.MAX_VALUE) << 8) + (bArr[i10 + 2] & UByte.MAX_VALUE);
        int iOZ7qYn4 = ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) + (bArr[i10] & UByte.MAX_VALUE);
        for (int i12 = 0; i12 <= 16; i12 += 4) {
            iOZ7qYn4 = oZ7qYn(iOZ7qYn4 + ((~iOZ7qYn) & iOZ7qYn3) + (iOZ7qYn2 & iOZ7qYn) + this.eszJ2B0a[i12], 1);
            iOZ7qYn3 = oZ7qYn(iOZ7qYn3 + ((~iOZ7qYn4) & iOZ7qYn2) + (iOZ7qYn & iOZ7qYn4) + this.eszJ2B0a[i12 + 1], 2);
            iOZ7qYn2 = oZ7qYn(iOZ7qYn2 + ((~iOZ7qYn3) & iOZ7qYn) + (iOZ7qYn4 & iOZ7qYn3) + this.eszJ2B0a[i12 + 2], 3);
            iOZ7qYn = oZ7qYn(iOZ7qYn + ((~iOZ7qYn2) & iOZ7qYn4) + (iOZ7qYn3 & iOZ7qYn2) + this.eszJ2B0a[i12 + 3], 5);
        }
        int[] iArr = this.eszJ2B0a;
        int iOZ7qYn5 = iOZ7qYn4 + iArr[iOZ7qYn & 63];
        int iOZ7qYn6 = iOZ7qYn3 + iArr[iOZ7qYn5 & 63];
        int iOZ7qYn7 = iOZ7qYn2 + iArr[iOZ7qYn6 & 63];
        int iOZ7qYn8 = iOZ7qYn + iArr[iOZ7qYn7 & 63];
        for (int i13 = 20; i13 <= 40; i13 += 4) {
            iOZ7qYn5 = oZ7qYn(iOZ7qYn5 + ((~iOZ7qYn8) & iOZ7qYn6) + (iOZ7qYn7 & iOZ7qYn8) + this.eszJ2B0a[i13], 1);
            iOZ7qYn6 = oZ7qYn(iOZ7qYn6 + ((~iOZ7qYn5) & iOZ7qYn7) + (iOZ7qYn8 & iOZ7qYn5) + this.eszJ2B0a[i13 + 1], 2);
            iOZ7qYn7 = oZ7qYn(iOZ7qYn7 + ((~iOZ7qYn6) & iOZ7qYn8) + (iOZ7qYn5 & iOZ7qYn6) + this.eszJ2B0a[i13 + 2], 3);
            iOZ7qYn8 = oZ7qYn(iOZ7qYn8 + ((~iOZ7qYn7) & iOZ7qYn5) + (iOZ7qYn6 & iOZ7qYn7) + this.eszJ2B0a[i13 + 3], 5);
        }
        int[] iArr2 = this.eszJ2B0a;
        int iOZ7qYn9 = iOZ7qYn5 + iArr2[iOZ7qYn8 & 63];
        int iOZ7qYn10 = iOZ7qYn6 + iArr2[iOZ7qYn9 & 63];
        int iOZ7qYn11 = iOZ7qYn7 + iArr2[iOZ7qYn10 & 63];
        int iOZ7qYn12 = iOZ7qYn8 + iArr2[iOZ7qYn11 & 63];
        for (int i14 = 44; i14 < 64; i14 += 4) {
            iOZ7qYn9 = oZ7qYn(iOZ7qYn9 + ((~iOZ7qYn12) & iOZ7qYn10) + (iOZ7qYn11 & iOZ7qYn12) + this.eszJ2B0a[i14], 1);
            iOZ7qYn10 = oZ7qYn(iOZ7qYn10 + ((~iOZ7qYn9) & iOZ7qYn11) + (iOZ7qYn12 & iOZ7qYn9) + this.eszJ2B0a[i14 + 1], 2);
            iOZ7qYn11 = oZ7qYn(iOZ7qYn11 + ((~iOZ7qYn10) & iOZ7qYn12) + (iOZ7qYn9 & iOZ7qYn10) + this.eszJ2B0a[i14 + 2], 3);
            iOZ7qYn12 = oZ7qYn(iOZ7qYn12 + ((~iOZ7qYn11) & iOZ7qYn9) + (iOZ7qYn10 & iOZ7qYn11) + this.eszJ2B0a[i14 + 3], 5);
        }
        bArr2[i11] = (byte) iOZ7qYn9;
        bArr2[i11 + 1] = (byte) (iOZ7qYn9 >> 8);
        bArr2[i11 + 2] = (byte) iOZ7qYn10;
        bArr2[i11 + 3] = (byte) (iOZ7qYn10 >> 8);
        bArr2[i11 + 4] = (byte) iOZ7qYn11;
        bArr2[i11 + 5] = (byte) (iOZ7qYn11 >> 8);
        bArr2[i11 + 6] = (byte) iOZ7qYn12;
        bArr2[i11 + 7] = (byte) (iOZ7qYn12 >> 8);
    }

    public final int[] dUI84(byte[] bArr, int i10) {
        int[] iArr = new int[128];
        for (int i11 = 0; i11 != bArr.length; i11++) {
            iArr[i11] = bArr[i11] & 255;
        }
        int length = bArr.length;
        if (length < 128) {
            int i12 = iArr[length - 1];
            int i13 = 0;
            while (true) {
                int i14 = i13 + 1;
                i12 = eLbhX59K[(i12 + iArr[i13]) & 255] & UByte.MAX_VALUE;
                int i15 = length + 1;
                iArr[length] = i12;
                if (i15 >= 128) {
                    break;
                }
                length = i15;
                i13 = i14;
            }
        }
        int i16 = (i10 + 7) >> 3;
        int i17 = 128 - i16;
        int i18 = eLbhX59K[(255 >> ((-i10) & 7)) & iArr[i17]] & UByte.MAX_VALUE;
        iArr[i17] = i18;
        for (int i19 = 127 - i16; i19 >= 0; i19--) {
            i18 = eLbhX59K[i18 ^ iArr[i19 + i16]] & UByte.MAX_VALUE;
            iArr[i19] = i18;
        }
        int[] iArr2 = new int[64];
        for (int i20 = 0; i20 != 64; i20++) {
            int i21 = i20 * 2;
            iArr2[i20] = iArr[i21] + (iArr[i21 + 1] << 8);
        }
        return iArr2;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public final int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (this.eszJ2B0a == null) {
            throw new IllegalStateException("RC2 engine not initialised");
        }
        if (i10 + 8 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i11 + 8 > bArr2.length) {
            throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
        }
        if (this.aXYSYCVY) {
            osx7Pl0E(bArr, i10, bArr2, i11);
            return 8;
        }
        ivfTYNl(bArr, i10, bArr2, i11);
        return 8;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return 8;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return "RC2";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        byte[] bArrAXYSYCVY;
        this.aXYSYCVY = z10;
        if (jqavh instanceof Or.IJQvNt) {
            Or.IJQvNt iJQvNt = (Or.IJQvNt) jqavh;
            this.eszJ2B0a = dUI84(iJQvNt.aXYSYCVY(), iJQvNt.ivfTYNl());
            bArrAXYSYCVY = iJQvNt.aXYSYCVY();
        } else {
            if (!(jqavh instanceof Or.VX4rr)) {
                throw new IllegalArgumentException("invalid parameter passed to RC2 init - " + jqavh.getClass().getName());
            }
            bArrAXYSYCVY = ((Or.VX4rr) jqavh).aXYSYCVY();
            this.eszJ2B0a = dUI84(bArrAXYSYCVY, bArrAXYSYCVY.length * 8);
        }
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), bArrAXYSYCVY.length * 8, jqavh, TPlO3.eszJ2B0a(z10)));
    }

    public final int oZ7qYn(int i10, int i11) {
        int i12 = i10 & 65535;
        return (i12 >> (16 - i11)) | (i12 << i11);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
    }
}
