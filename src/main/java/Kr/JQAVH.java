package Kr;

import org.bouncycastle.crypto.AfGFIA;
import org.bouncycastle.crypto.CWlPQz9u;

/* JADX INFO: loaded from: classes5.dex */
public class JQAVH extends org.bouncycastle.crypto.JmXmcSi {
    public int yxejkub;

    public JQAVH(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        if (n1vNRFSd instanceof CWlPQz9u) {
            throw new IllegalArgumentException("CTSBlockCipher can only accept ECB, or CBC ciphers");
        }
        this.qLLw0g = n1vNRFSd;
        int iEszJ2B0a = n1vNRFSd.eszJ2B0a();
        this.yxejkub = iEszJ2B0a;
        this.oZ7qYn = new byte[iEszJ2B0a * 2];
        this.rjljd6i = 0;
    }

    @Override // org.bouncycastle.crypto.JmXmcSi, org.bouncycastle.crypto.W7Cnq5
    public int dUI84(byte b10, byte[] bArr, int i10) {
        int i11 = this.rjljd6i;
        byte[] bArr2 = this.oZ7qYn;
        int i12 = 0;
        if (i11 == bArr2.length) {
            int iELbhX59K = this.qLLw0g.eLbhX59K(bArr2, 0, bArr, i10);
            byte[] bArr3 = this.oZ7qYn;
            int i13 = this.yxejkub;
            System.arraycopy(bArr3, i13, bArr3, 0, i13);
            this.rjljd6i = this.yxejkub;
            i12 = iELbhX59K;
        }
        byte[] bArr4 = this.oZ7qYn;
        int i14 = this.rjljd6i;
        this.rjljd6i = i14 + 1;
        bArr4[i14] = b10;
        return i12;
    }

    @Override // org.bouncycastle.crypto.JmXmcSi, org.bouncycastle.crypto.W7Cnq5
    public int eLbhX59K(int i10) {
        return i10 + this.rjljd6i;
    }

    @Override // org.bouncycastle.crypto.JmXmcSi, org.bouncycastle.crypto.W7Cnq5
    public int eszJ2B0a(byte[] bArr, int i10) {
        if (this.rjljd6i + i10 > bArr.length) {
            throw new AfGFIA("output buffer to small in doFinal");
        }
        int iEszJ2B0a = this.qLLw0g.eszJ2B0a();
        int i11 = this.rjljd6i;
        int i12 = i11 - iEszJ2B0a;
        byte[] bArr2 = new byte[iEszJ2B0a];
        if (this.zPJpxWz) {
            if (i11 < iEszJ2B0a) {
                throw new org.bouncycastle.crypto.AXWzg4r("need at least one block of input for CTS");
            }
            this.qLLw0g.eLbhX59K(this.oZ7qYn, 0, bArr2, 0);
            int i13 = this.rjljd6i;
            if (i13 > iEszJ2B0a) {
                while (true) {
                    byte[] bArr3 = this.oZ7qYn;
                    if (i13 == bArr3.length) {
                        break;
                    }
                    bArr3[i13] = bArr2[i13 - iEszJ2B0a];
                    i13++;
                }
                for (int i14 = iEszJ2B0a; i14 != this.rjljd6i; i14++) {
                    byte[] bArr4 = this.oZ7qYn;
                    bArr4[i14] = (byte) (bArr4[i14] ^ bArr2[i14 - iEszJ2B0a]);
                }
                org.bouncycastle.crypto.N1vNRFSd n1vNRFSd = this.qLLw0g;
                if (n1vNRFSd instanceof LNd998w) {
                    ((LNd998w) n1vNRFSd).getUnderlyingCipher().eLbhX59K(this.oZ7qYn, iEszJ2B0a, bArr, i10);
                } else {
                    n1vNRFSd.eLbhX59K(this.oZ7qYn, iEszJ2B0a, bArr, i10);
                }
                System.arraycopy(bArr2, 0, bArr, i10 + iEszJ2B0a, i12);
            } else {
                System.arraycopy(bArr2, 0, bArr, i10, iEszJ2B0a);
            }
        } else {
            if (i11 < iEszJ2B0a) {
                throw new org.bouncycastle.crypto.AXWzg4r("need at least one block of input for CTS");
            }
            byte[] bArr5 = new byte[iEszJ2B0a];
            if (i11 > iEszJ2B0a) {
                org.bouncycastle.crypto.N1vNRFSd n1vNRFSd2 = this.qLLw0g;
                if (n1vNRFSd2 instanceof LNd998w) {
                    ((LNd998w) n1vNRFSd2).getUnderlyingCipher().eLbhX59K(this.oZ7qYn, 0, bArr2, 0);
                } else {
                    n1vNRFSd2.eLbhX59K(this.oZ7qYn, 0, bArr2, 0);
                }
                for (int i15 = iEszJ2B0a; i15 != this.rjljd6i; i15++) {
                    int i16 = i15 - iEszJ2B0a;
                    bArr5[i16] = (byte) (bArr2[i16] ^ this.oZ7qYn[i15]);
                }
                System.arraycopy(this.oZ7qYn, iEszJ2B0a, bArr2, 0, i12);
                this.qLLw0g.eLbhX59K(bArr2, 0, bArr, i10);
                System.arraycopy(bArr5, 0, bArr, i10 + iEszJ2B0a, i12);
            } else {
                this.qLLw0g.eLbhX59K(this.oZ7qYn, 0, bArr2, 0);
                System.arraycopy(bArr2, 0, bArr, i10, iEszJ2B0a);
            }
        }
        int i17 = this.rjljd6i;
        rjljd6i();
        return i17;
    }

    @Override // org.bouncycastle.crypto.JmXmcSi, org.bouncycastle.crypto.W7Cnq5
    public int ivfTYNl(int i10) {
        int i11 = i10 + this.rjljd6i;
        byte[] bArr = this.oZ7qYn;
        int length = i11 % bArr.length;
        return length == 0 ? i11 - bArr.length : i11 - length;
    }

    @Override // org.bouncycastle.crypto.JmXmcSi, org.bouncycastle.crypto.W7Cnq5
    public int oZ7qYn(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        int iAXYSYCVY = aXYSYCVY();
        int iIvfTYNl = ivfTYNl(i11);
        if (iIvfTYNl > 0 && iIvfTYNl + i12 > bArr2.length) {
            throw new AfGFIA("output buffer too short");
        }
        byte[] bArr3 = this.oZ7qYn;
        int length = bArr3.length;
        int i13 = this.rjljd6i;
        int i14 = length - i13;
        int i15 = 0;
        if (i11 > i14) {
            System.arraycopy(bArr, i10, bArr3, i13, i14);
            int iELbhX59K = this.qLLw0g.eLbhX59K(this.oZ7qYn, 0, bArr2, i12);
            byte[] bArr4 = this.oZ7qYn;
            System.arraycopy(bArr4, iAXYSYCVY, bArr4, 0, iAXYSYCVY);
            this.rjljd6i = iAXYSYCVY;
            i11 -= i14;
            i10 += i14;
            while (i11 > iAXYSYCVY) {
                System.arraycopy(bArr, i10, this.oZ7qYn, this.rjljd6i, iAXYSYCVY);
                iELbhX59K += this.qLLw0g.eLbhX59K(this.oZ7qYn, 0, bArr2, i12 + iELbhX59K);
                byte[] bArr5 = this.oZ7qYn;
                System.arraycopy(bArr5, iAXYSYCVY, bArr5, 0, iAXYSYCVY);
                i11 -= iAXYSYCVY;
                i10 += iAXYSYCVY;
            }
            i15 = iELbhX59K;
        }
        System.arraycopy(bArr, i10, this.oZ7qYn, this.rjljd6i, i11);
        this.rjljd6i += i11;
        return i15;
    }
}
