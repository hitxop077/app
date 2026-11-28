package Gr;

import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public class I1KGSb0S implements org.bouncycastle.crypto.N1vNRFSd {
    public boolean aXYSYCVY;
    public int[] eszJ2B0a = null;

    private int dUI84(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iIvfTYNl = ivfTYNl(bArr, i10);
        int iIvfTYNl2 = ivfTYNl(bArr, i10 + 4);
        int iIvfTYNl3 = ivfTYNl(bArr, i10 + 8);
        int iIvfTYNl4 = ivfTYNl(bArr, i10 + 12);
        int[] iArr = this.eszJ2B0a;
        int i12 = iIvfTYNl2 + iArr[0];
        int i13 = iIvfTYNl4 + iArr[1];
        int i14 = 1;
        while (i14 <= 20) {
            int iOZ7qYn = oZ7qYn(((i12 * 2) + 1) * i12, 5);
            int iOZ7qYn2 = oZ7qYn(((i13 * 2) + 1) * i13, 5);
            int i15 = i14 * 2;
            int iOZ7qYn3 = oZ7qYn(iIvfTYNl ^ iOZ7qYn, iOZ7qYn2) + this.eszJ2B0a[i15];
            int iOZ7qYn4 = oZ7qYn(iIvfTYNl3 ^ iOZ7qYn2, iOZ7qYn) + this.eszJ2B0a[i15 + 1];
            i14++;
            iIvfTYNl3 = i13;
            i13 = iOZ7qYn3;
            iIvfTYNl = i12;
            i12 = iOZ7qYn4;
        }
        int[] iArr2 = this.eszJ2B0a;
        int i16 = iIvfTYNl + iArr2[42];
        int i17 = iIvfTYNl3 + iArr2[43];
        qLLw0g(i16, bArr2, i11);
        qLLw0g(i12, bArr2, i11 + 4);
        qLLw0g(i17, bArr2, i11 + 8);
        qLLw0g(i13, bArr2, i11 + 12);
        return 16;
    }

    private int ivfTYNl(byte[] bArr, int i10) {
        int i11 = 0;
        for (int i12 = 3; i12 >= 0; i12--) {
            i11 = (i11 << 8) + (bArr[i12 + i10] & UByte.MAX_VALUE);
        }
        return i11;
    }

    private int oZ7qYn(int i10, int i11) {
        return (i10 >>> (-i11)) | (i10 << i11);
    }

    private int osx7Pl0E(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iIvfTYNl = ivfTYNl(bArr, i10);
        int iIvfTYNl2 = ivfTYNl(bArr, i10 + 4);
        int iIvfTYNl3 = ivfTYNl(bArr, i10 + 8);
        int iIvfTYNl4 = ivfTYNl(bArr, i10 + 12);
        int[] iArr = this.eszJ2B0a;
        int i12 = iIvfTYNl3 - iArr[43];
        int iRjljd6i = iIvfTYNl - iArr[42];
        int i13 = 20;
        while (i13 >= 1) {
            int iOZ7qYn = oZ7qYn(((iRjljd6i * 2) + 1) * iRjljd6i, 5);
            int iOZ7qYn2 = oZ7qYn(((i12 * 2) + 1) * i12, 5);
            int i14 = i13 * 2;
            int iRjljd6i2 = rjljd6i(iIvfTYNl2 - this.eszJ2B0a[i14 + 1], iOZ7qYn) ^ iOZ7qYn2;
            i13--;
            int i15 = iRjljd6i;
            iRjljd6i = rjljd6i(iIvfTYNl4 - this.eszJ2B0a[i14], iOZ7qYn2) ^ iOZ7qYn;
            iIvfTYNl4 = i12;
            i12 = iRjljd6i2;
            iIvfTYNl2 = i15;
        }
        int[] iArr2 = this.eszJ2B0a;
        int i16 = iIvfTYNl4 - iArr2[1];
        int i17 = iIvfTYNl2 - iArr2[0];
        qLLw0g(iRjljd6i, bArr2, i11);
        qLLw0g(i17, bArr2, i11 + 4);
        qLLw0g(i12, bArr2, i11 + 8);
        qLLw0g(i16, bArr2, i11 + 12);
        return 16;
    }

    private void qLLw0g(int i10, byte[] bArr, int i11) {
        for (int i12 = 0; i12 < 4; i12++) {
            bArr[i12 + i11] = (byte) i10;
            i10 >>>= 8;
        }
    }

    private int rjljd6i(int i10, int i11) {
        return (i10 << (-i11)) | (i10 >>> i11);
    }

    private void zPJpxWz(byte[] bArr) {
        int[] iArr;
        int length = bArr.length;
        int length2 = (bArr.length + 3) / 4;
        int[] iArr2 = new int[length2];
        for (int length3 = bArr.length - 1; length3 >= 0; length3--) {
            int i10 = length3 / 4;
            iArr2[i10] = (iArr2[i10] << 8) + (bArr[length3] & UByte.MAX_VALUE);
        }
        int[] iArr3 = new int[44];
        this.eszJ2B0a = iArr3;
        iArr3[0] = -1209970333;
        int i11 = 1;
        while (true) {
            iArr = this.eszJ2B0a;
            if (i11 >= iArr.length) {
                break;
            }
            iArr[i11] = iArr[i11 - 1] - 1640531527;
            i11++;
        }
        int length4 = length2 > iArr.length ? length2 * 3 : iArr.length * 3;
        int length5 = 0;
        int iOZ7qYn = 0;
        int iOZ7qYn2 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < length4; i13++) {
            int[] iArr4 = this.eszJ2B0a;
            iOZ7qYn = oZ7qYn(iArr4[length5] + iOZ7qYn + iOZ7qYn2, 3);
            iArr4[length5] = iOZ7qYn;
            iOZ7qYn2 = oZ7qYn(iArr2[i12] + iOZ7qYn + iOZ7qYn2, iOZ7qYn2 + iOZ7qYn);
            iArr2[i12] = iOZ7qYn2;
            length5 = (length5 + 1) % this.eszJ2B0a.length;
            i12 = (i12 + 1) % length2;
        }
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iEszJ2B0a = eszJ2B0a();
        if (this.eszJ2B0a == null) {
            throw new IllegalStateException("RC6 engine not initialised");
        }
        if (i10 + iEszJ2B0a > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (iEszJ2B0a + i11 <= bArr2.length) {
            return this.aXYSYCVY ? dUI84(bArr, i10, bArr2, i11) : osx7Pl0E(bArr, i10, bArr2, i11);
        }
        throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return "RC6";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (!(jqavh instanceof Or.VX4rr)) {
            throw new IllegalArgumentException("invalid parameter passed to RC6 init - " + jqavh.getClass().getName());
        }
        this.aXYSYCVY = z10;
        byte[] bArrAXYSYCVY = ((Or.VX4rr) jqavh).aXYSYCVY();
        zPJpxWz(bArrAXYSYCVY);
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), bArrAXYSYCVY.length * 8, jqavh, TPlO3.eszJ2B0a(z10)));
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
    }
}
