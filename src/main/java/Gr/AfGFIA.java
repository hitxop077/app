package Gr;

import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public class AfGFIA implements org.bouncycastle.crypto.N1vNRFSd {
    public boolean eLbhX59K;
    public int eszJ2B0a = 12;
    public int[] aXYSYCVY = null;

    private int dUI84(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iIvfTYNl = ivfTYNl(bArr, i10) + this.aXYSYCVY[0];
        int iIvfTYNl2 = ivfTYNl(bArr, i10 + 4) + this.aXYSYCVY[1];
        for (int i12 = 1; i12 <= this.eszJ2B0a; i12++) {
            int i13 = i12 * 2;
            iIvfTYNl = oZ7qYn(iIvfTYNl ^ iIvfTYNl2, iIvfTYNl2) + this.aXYSYCVY[i13];
            iIvfTYNl2 = oZ7qYn(iIvfTYNl2 ^ iIvfTYNl, iIvfTYNl) + this.aXYSYCVY[i13 + 1];
        }
        qLLw0g(iIvfTYNl, bArr2, i11);
        qLLw0g(iIvfTYNl2, bArr2, i11 + 4);
        return 8;
    }

    private int ivfTYNl(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
    }

    private int oZ7qYn(int i10, int i11) {
        int i12 = i11 & 31;
        return (i10 >>> (32 - i12)) | (i10 << i12);
    }

    private int osx7Pl0E(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iIvfTYNl = ivfTYNl(bArr, i10);
        int iIvfTYNl2 = ivfTYNl(bArr, i10 + 4);
        for (int i12 = this.eszJ2B0a; i12 >= 1; i12--) {
            int i13 = i12 * 2;
            iIvfTYNl2 = rjljd6i(iIvfTYNl2 - this.aXYSYCVY[i13 + 1], iIvfTYNl) ^ iIvfTYNl;
            iIvfTYNl = rjljd6i(iIvfTYNl - this.aXYSYCVY[i13], iIvfTYNl2) ^ iIvfTYNl2;
        }
        qLLw0g(iIvfTYNl - this.aXYSYCVY[0], bArr2, i11);
        qLLw0g(iIvfTYNl2 - this.aXYSYCVY[1], bArr2, i11 + 4);
        return 8;
    }

    private void qLLw0g(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >> 8);
        bArr[i11 + 2] = (byte) (i10 >> 16);
        bArr[i11 + 3] = (byte) (i10 >> 24);
    }

    private int rjljd6i(int i10, int i11) {
        int i12 = i11 & 31;
        return (i10 << (32 - i12)) | (i10 >>> i12);
    }

    private void zPJpxWz(byte[] bArr) {
        int[] iArr;
        int length = (bArr.length + 3) / 4;
        int[] iArr2 = new int[length];
        for (int i10 = 0; i10 != bArr.length; i10++) {
            int i11 = i10 / 4;
            iArr2[i11] = iArr2[i11] + ((bArr[i10] & UByte.MAX_VALUE) << ((i10 % 4) * 8));
        }
        int[] iArr3 = new int[(this.eszJ2B0a + 1) * 2];
        this.aXYSYCVY = iArr3;
        iArr3[0] = -1209970333;
        int i12 = 1;
        while (true) {
            iArr = this.aXYSYCVY;
            if (i12 >= iArr.length) {
                break;
            }
            iArr[i12] = iArr[i12 - 1] - 1640531527;
            i12++;
        }
        int length2 = length > iArr.length ? length * 3 : iArr.length * 3;
        int length3 = 0;
        int iOZ7qYn = 0;
        int iOZ7qYn2 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < length2; i14++) {
            int[] iArr4 = this.aXYSYCVY;
            iOZ7qYn = oZ7qYn(iArr4[length3] + iOZ7qYn + iOZ7qYn2, 3);
            iArr4[length3] = iOZ7qYn;
            iOZ7qYn2 = oZ7qYn(iArr2[i13] + iOZ7qYn + iOZ7qYn2, iOZ7qYn2 + iOZ7qYn);
            iArr2[i13] = iOZ7qYn2;
            length3 = (length3 + 1) % this.aXYSYCVY.length;
            i13 = (i13 + 1) % length;
        }
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        return this.eLbhX59K ? dUI84(bArr, i10, bArr2, i11) : osx7Pl0E(bArr, i10, bArr2, i11);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return 8;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return "RC5-32";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        byte[] bArrAXYSYCVY;
        if (jqavh instanceof Or.D4KLUvX) {
            Or.D4KLUvX d4KLUvX = (Or.D4KLUvX) jqavh;
            this.eszJ2B0a = d4KLUvX.aXYSYCVY();
            bArrAXYSYCVY = d4KLUvX.eszJ2B0a();
            zPJpxWz(bArrAXYSYCVY);
        } else {
            if (!(jqavh instanceof Or.VX4rr)) {
                throw new IllegalArgumentException("invalid parameter passed to RC532 init - " + jqavh.getClass().getName());
            }
            bArrAXYSYCVY = ((Or.VX4rr) jqavh).aXYSYCVY();
            zPJpxWz(bArrAXYSYCVY);
        }
        this.eLbhX59K = z10;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), bArrAXYSYCVY.length * 8, jqavh, TPlO3.eszJ2B0a(z10)));
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
    }
}
