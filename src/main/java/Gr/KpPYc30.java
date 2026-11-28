package Gr;

import kotlin.UByte;
import kotlin.UShort;
import kotlin.io.encoding.Base64;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public class KpPYc30 implements org.bouncycastle.crypto.BgOcqi, wt.Lx1jI {
    public static final byte[] oZ7qYn = {62, 114, 91, 71, -54, -32, 0, 51, 4, -47, 84, -104, 9, -71, 109, -53, 123, 27, -7, 50, -81, -99, 106, -91, -72, 45, -4, 29, 8, 83, 3, -112, 77, 78, -124, -103, -28, -50, -39, -111, -35, -74, -123, 72, -117, 41, 110, -84, -51, -63, -8, 30, 115, 67, 105, -58, -75, -67, -3, 57, 99, 32, -44, 56, 118, 125, -78, -89, -49, -19, 87, -59, -13, 44, -69, 20, 33, 6, 85, -101, -29, -17, 94, 49, 79, ByteCompanionObject.MAX_VALUE, 90, -92, 13, -126, 81, 73, 95, -70, 88, 28, 74, 22, -43, 23, -88, -110, 36, 31, -116, -1, -40, -82, 46, 1, -45, -83, 59, 75, -38, 70, -21, -55, -34, -102, -113, -121, -41, 58, ByteCompanionObject.MIN_VALUE, 111, 47, -56, -79, -76, 55, -9, 10, 34, 19, 40, 124, -52, 60, -119, -57, -61, -106, 86, 7, -65, 126, -16, 11, 43, -105, 82, 53, 65, 121, 97, -90, 76, 16, -2, -68, 38, -107, -120, -118, -80, -93, -5, -64, 24, -108, -14, -31, -27, -23, 93, -48, -36, 17, 102, 100, 92, -20, 89, 66, 117, 18, -11, 116, -100, -86, 35, 14, -122, -85, -66, 42, 2, -25, 103, -26, 68, -94, 108, -62, -109, -97, -15, -10, -6, 54, -46, 80, 104, -98, 98, 113, 21, Base64.padSymbol, -42, 64, -60, -30, 15, -114, -125, 119, 107, 37, 5, 63, 12, 48, -22, 112, -73, -95, -24, -87, 101, -115, 39, 26, -37, -127, -77, -96, -12, 69, 122, 25, -33, -18, 120, 52, 96};
    public static final byte[] rjljd6i = {85, -62, 99, 113, 59, -56, 71, -122, -97, 60, -38, 91, 41, -86, -3, 119, -116, -59, -108, 12, -90, 26, 19, 0, -29, -88, 22, 114, 64, -7, -8, 66, 68, 38, 104, -106, -127, -39, 69, 62, 16, 118, -58, -89, -117, 57, 67, -31, 58, -75, 86, 42, -64, 109, -77, 5, 34, 102, -65, -36, 11, -6, 98, 72, -35, 32, 17, 6, 54, -55, -63, -49, -10, 39, 82, -69, 105, -11, -44, -121, ByteCompanionObject.MAX_VALUE, -124, 76, -46, -100, 87, -92, -68, 79, -102, -33, -2, -42, -115, 122, -21, 43, 83, -40, 92, -95, 20, 23, -5, 35, -43, 125, 48, 103, 115, 8, 9, -18, -73, 112, 63, 97, -78, 25, -114, 78, -27, 75, -109, -113, 93, -37, -87, -83, -15, -82, 46, -53, 13, -4, -12, 45, 70, 110, 29, -105, -24, -47, -23, 77, 55, -91, 117, 94, -125, -98, -85, -126, -99, -71, 28, -32, -51, 73, -119, 1, -74, -67, 88, 36, -94, 95, 56, 120, -103, 21, -112, 80, -72, -107, -28, -48, -111, -57, -50, -19, 15, -76, 111, -96, -52, -16, 2, 74, 121, -61, -34, -93, -17, -22, 81, -26, 107, 24, -20, 27, 44, ByteCompanionObject.MIN_VALUE, -9, 116, -25, -1, 33, 90, 106, 84, 30, 65, 49, -110, 53, -60, 51, 7, 10, -70, 126, 14, 52, -120, -79, -104, 124, -13, Base64.padSymbol, 96, 108, 123, -54, -45, 31, 50, 101, 4, 40, 100, -66, -123, -101, 47, 89, -118, -41, -80, 37, -84, -81, 18, 3, -30, -14};
    public static final short[] zPJpxWz = {17623, 9916, 25195, 4958, 22409, 13794, 28981, 2479, 19832, 12051, 27588, 6897, 24102, 15437, 30874, 18348};
    public final int[] aXYSYCVY;
    public KpPYc30 dUI84;
    public final int[] eLbhX59K;
    public final int[] eszJ2B0a;
    public final byte[] ivfTYNl;
    public int osx7Pl0E;
    public int zDWsfFRp;

    public KpPYc30() {
        this.eszJ2B0a = new int[16];
        this.aXYSYCVY = new int[2];
        this.eLbhX59K = new int[4];
        this.ivfTYNl = new byte[4];
    }

    public static int dUI84(int i10) {
        return uTIfLNK0(i10, 30) ^ (((uTIfLNK0(i10, 8) ^ i10) ^ uTIfLNK0(i10, 14)) ^ uTIfLNK0(i10, 22));
    }

    public static int osx7Pl0E(int i10) {
        return uTIfLNK0(i10, 24) ^ (((uTIfLNK0(i10, 2) ^ i10) ^ uTIfLNK0(i10, 10)) ^ uTIfLNK0(i10, 18));
    }

    public static int q1ORKN(int i10, int i11) {
        return ((i10 >>> (31 - i11)) | (i10 << i11)) & IntCompanionObject.MAX_VALUE;
    }

    public static int qLLw0g(byte b10, byte b11, byte b12, byte b13) {
        return ((b10 & UByte.MAX_VALUE) << 24) | ((b11 & UByte.MAX_VALUE) << 16) | ((b12 & UByte.MAX_VALUE) << 8) | (b13 & UByte.MAX_VALUE);
    }

    public static int uTIfLNK0(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    public static void uYRSwDm(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) (i10 >> 24);
        bArr[i11 + 1] = (byte) (i10 >> 16);
        bArr[i11 + 2] = (byte) (i10 >> 8);
        bArr[i11 + 3] = (byte) i10;
    }

    public static int zPJpxWz(byte b10, short s10, byte b11) {
        return ((b10 & UByte.MAX_VALUE) << 23) | ((s10 & UShort.MAX_VALUE) << 8) | (b11 & UByte.MAX_VALUE);
    }

    public final int aXYSYCVY(int i10, int i11) {
        int i12 = i10 + i11;
        return (Integer.MAX_VALUE & i12) + (i12 >>> 31);
    }

    public wt.Lx1jI copy() {
        return new KpPYc30(this);
    }

    public final void eLbhX59K() {
        int[] iArr = this.eLbhX59K;
        int[] iArr2 = this.eszJ2B0a;
        iArr[0] = ((iArr2[15] & 2147450880) << 1) | (iArr2[14] & 65535);
        iArr[1] = ((iArr2[11] & 65535) << 16) | (iArr2[9] >>> 15);
        iArr[2] = ((iArr2[7] & 65535) << 16) | (iArr2[5] >>> 15);
        iArr[3] = (iArr2[0] >>> 15) | ((iArr2[2] & 65535) << 16);
    }

    @Override // wt.Lx1jI
    public void eszJ2B0a(wt.Lx1jI lx1jI) {
        KpPYc30 kpPYc30 = (KpPYc30) lx1jI;
        int[] iArr = kpPYc30.eszJ2B0a;
        int[] iArr2 = this.eszJ2B0a;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
        int[] iArr3 = kpPYc30.aXYSYCVY;
        int[] iArr4 = this.aXYSYCVY;
        System.arraycopy(iArr3, 0, iArr4, 0, iArr4.length);
        int[] iArr5 = kpPYc30.eLbhX59K;
        int[] iArr6 = this.eLbhX59K;
        System.arraycopy(iArr5, 0, iArr6, 0, iArr6.length);
        byte[] bArr = kpPYc30.ivfTYNl;
        byte[] bArr2 = this.ivfTYNl;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.zDWsfFRp = kpPYc30.zDWsfFRp;
        this.osx7Pl0E = kpPYc30.osx7Pl0E;
        this.dUI84 = kpPYc30;
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public String getAlgorithmName() {
        return "Zuc-128";
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        org.bouncycastle.crypto.JQAVH jqavhAXYSYCVY;
        byte[] bArrEszJ2B0a;
        if (jqavh instanceof Or.Db8eU7XV) {
            Or.Db8eU7XV db8eU7XV = (Or.Db8eU7XV) jqavh;
            bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
            jqavhAXYSYCVY = db8eU7XV.aXYSYCVY();
        } else {
            jqavhAXYSYCVY = jqavh;
            bArrEszJ2B0a = null;
        }
        byte[] bArrAXYSYCVY = jqavhAXYSYCVY instanceof Or.VX4rr ? ((Or.VX4rr) jqavhAXYSYCVY).aXYSYCVY() : null;
        this.zDWsfFRp = 0;
        this.osx7Pl0E = 0;
        jAM6dcNA(bArrAXYSYCVY, bArrEszJ2B0a);
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), bArrAXYSYCVY.length * 8, jqavh, z10 ? org.bouncycastle.crypto.SFMiYa.ENCRYPTION : org.bouncycastle.crypto.SFMiYa.DECRYPTION));
        this.dUI84 = (KpPYc30) copy();
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public byte ivfTYNl(byte b10) {
        if (this.zDWsfFRp == 0) {
            mTWLV();
        }
        byte[] bArr = this.ivfTYNl;
        int i10 = this.zDWsfFRp;
        byte b11 = (byte) (b10 ^ bArr[i10]);
        this.zDWsfFRp = (i10 + 1) % 4;
        return b11;
    }

    public final void jAM6dcNA(byte[] bArr, byte[] bArr2) {
        rtsRj(this.eszJ2B0a, bArr, bArr2);
        int[] iArr = this.aXYSYCVY;
        iArr[0] = 0;
        iArr[1] = 0;
        int i10 = 32;
        while (true) {
            eLbhX59K();
            if (i10 <= 0) {
                zDWsfFRp();
                rjljd6i();
                return;
            } else {
                oZ7qYn(zDWsfFRp() >>> 1);
                i10--;
            }
        }
    }

    public final void mTWLV() {
        uYRSwDm(rJCQt16(), this.ivfTYNl, 0);
    }

    public final void oZ7qYn(int i10) {
        int i11 = this.eszJ2B0a[0];
        int iAXYSYCVY = aXYSYCVY(aXYSYCVY(aXYSYCVY(aXYSYCVY(aXYSYCVY(aXYSYCVY(i11, q1ORKN(i11, 8)), q1ORKN(this.eszJ2B0a[4], 20)), q1ORKN(this.eszJ2B0a[10], 21)), q1ORKN(this.eszJ2B0a[13], 17)), q1ORKN(this.eszJ2B0a[15], 15)), i10);
        int[] iArr = this.eszJ2B0a;
        iArr[0] = iArr[1];
        iArr[1] = iArr[2];
        iArr[2] = iArr[3];
        iArr[3] = iArr[4];
        iArr[4] = iArr[5];
        iArr[5] = iArr[6];
        iArr[6] = iArr[7];
        iArr[7] = iArr[8];
        iArr[8] = iArr[9];
        iArr[9] = iArr[10];
        iArr[10] = iArr[11];
        iArr[11] = iArr[12];
        iArr[12] = iArr[13];
        iArr[13] = iArr[14];
        iArr[14] = iArr[15];
        iArr[15] = iAXYSYCVY;
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (this.dUI84 == null) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        }
        if (i10 + i11 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i12 + i11 > bArr2.length) {
            throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
        }
        for (int i13 = 0; i13 < i11; i13++) {
            bArr2[i13 + i12] = ivfTYNl(bArr[i13 + i10]);
        }
        return i11;
    }

    public int rJCQt16() {
        int i10 = this.osx7Pl0E;
        this.osx7Pl0E = i10 + 1;
        if (i10 >= yxejkub()) {
            throw new IllegalStateException("Too much data processed by singleKey/IV");
        }
        eLbhX59K();
        int iZDWsfFRp = zDWsfFRp() ^ this.eLbhX59K[3];
        rjljd6i();
        return iZDWsfFRp;
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public void reset() {
        KpPYc30 kpPYc30 = this.dUI84;
        if (kpPYc30 != null) {
            eszJ2B0a(kpPYc30);
        }
    }

    public final void rjljd6i() {
        int i10 = this.eszJ2B0a[0];
        int iAXYSYCVY = aXYSYCVY(aXYSYCVY(aXYSYCVY(aXYSYCVY(aXYSYCVY(i10, q1ORKN(i10, 8)), q1ORKN(this.eszJ2B0a[4], 20)), q1ORKN(this.eszJ2B0a[10], 21)), q1ORKN(this.eszJ2B0a[13], 17)), q1ORKN(this.eszJ2B0a[15], 15));
        int[] iArr = this.eszJ2B0a;
        iArr[0] = iArr[1];
        iArr[1] = iArr[2];
        iArr[2] = iArr[3];
        iArr[3] = iArr[4];
        iArr[4] = iArr[5];
        iArr[5] = iArr[6];
        iArr[6] = iArr[7];
        iArr[7] = iArr[8];
        iArr[8] = iArr[9];
        iArr[9] = iArr[10];
        iArr[10] = iArr[11];
        iArr[11] = iArr[12];
        iArr[12] = iArr[13];
        iArr[13] = iArr[14];
        iArr[14] = iArr[15];
        iArr[15] = iAXYSYCVY;
    }

    public void rtsRj(int[] iArr, byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length != 16) {
            throw new IllegalArgumentException("A key of 16 bytes is needed");
        }
        if (bArr2 == null || bArr2.length != 16) {
            throw new IllegalArgumentException("An IV of 16 bytes is needed");
        }
        int[] iArr2 = this.eszJ2B0a;
        byte b10 = bArr[0];
        short[] sArr = zPJpxWz;
        iArr2[0] = zPJpxWz(b10, sArr[0], bArr2[0]);
        this.eszJ2B0a[1] = zPJpxWz(bArr[1], sArr[1], bArr2[1]);
        this.eszJ2B0a[2] = zPJpxWz(bArr[2], sArr[2], bArr2[2]);
        this.eszJ2B0a[3] = zPJpxWz(bArr[3], sArr[3], bArr2[3]);
        this.eszJ2B0a[4] = zPJpxWz(bArr[4], sArr[4], bArr2[4]);
        this.eszJ2B0a[5] = zPJpxWz(bArr[5], sArr[5], bArr2[5]);
        this.eszJ2B0a[6] = zPJpxWz(bArr[6], sArr[6], bArr2[6]);
        this.eszJ2B0a[7] = zPJpxWz(bArr[7], sArr[7], bArr2[7]);
        this.eszJ2B0a[8] = zPJpxWz(bArr[8], sArr[8], bArr2[8]);
        this.eszJ2B0a[9] = zPJpxWz(bArr[9], sArr[9], bArr2[9]);
        this.eszJ2B0a[10] = zPJpxWz(bArr[10], sArr[10], bArr2[10]);
        this.eszJ2B0a[11] = zPJpxWz(bArr[11], sArr[11], bArr2[11]);
        this.eszJ2B0a[12] = zPJpxWz(bArr[12], sArr[12], bArr2[12]);
        this.eszJ2B0a[13] = zPJpxWz(bArr[13], sArr[13], bArr2[13]);
        this.eszJ2B0a[14] = zPJpxWz(bArr[14], sArr[14], bArr2[14]);
        this.eszJ2B0a[15] = zPJpxWz(bArr[15], sArr[15], bArr2[15]);
    }

    public int yxejkub() {
        return 2047;
    }

    public int zDWsfFRp() {
        int[] iArr = this.eLbhX59K;
        int i10 = iArr[0];
        int[] iArr2 = this.aXYSYCVY;
        int i11 = iArr2[0];
        int i12 = iArr2[1];
        int i13 = (i10 ^ i11) + i12;
        int i14 = i11 + iArr[1];
        int i15 = iArr[2] ^ i12;
        int iOsx7Pl0E = osx7Pl0E((i14 << 16) | (i15 >>> 16));
        int iDUI84 = dUI84((i15 << 16) | (i14 >>> 16));
        int[] iArr3 = this.aXYSYCVY;
        byte[] bArr = oZ7qYn;
        byte b10 = bArr[iOsx7Pl0E >>> 24];
        byte[] bArr2 = rjljd6i;
        iArr3[0] = qLLw0g(b10, bArr2[(iOsx7Pl0E >>> 16) & 255], bArr[(iOsx7Pl0E >>> 8) & 255], bArr2[iOsx7Pl0E & 255]);
        this.aXYSYCVY[1] = qLLw0g(bArr[iDUI84 >>> 24], bArr2[(iDUI84 >>> 16) & 255], bArr[(iDUI84 >>> 8) & 255], bArr2[iDUI84 & 255]);
        return i13;
    }

    public KpPYc30(KpPYc30 kpPYc30) {
        this.eszJ2B0a = new int[16];
        this.aXYSYCVY = new int[2];
        this.eLbhX59K = new int[4];
        this.ivfTYNl = new byte[4];
        eszJ2B0a(kpPYc30);
    }
}
