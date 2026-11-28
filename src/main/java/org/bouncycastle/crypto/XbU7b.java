package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b {
    public int aXYSYCVY;
    public final MY3jR eLbhX59K;
    public byte[] eszJ2B0a;

    public XbU7b(MY3jR mY3jR) {
        this.eLbhX59K = mY3jR;
    }

    public void aXYSYCVY(boolean z10, JQAVH jqavh) {
        zDWsfFRp();
        this.eLbhX59K.init(z10, jqavh);
        this.eszJ2B0a = new byte[this.eLbhX59K.getInputBlockSize() + (z10 ? 1 : 0)];
        this.aXYSYCVY = 0;
    }

    public void eLbhX59K(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return;
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        int i12 = this.aXYSYCVY;
        int i13 = i12 + i11;
        byte[] bArr2 = this.eszJ2B0a;
        if (i13 > bArr2.length) {
            throw new AXWzg4r("attempt to process message too long for cipher");
        }
        System.arraycopy(bArr, i10, bArr2, i12, i11);
        this.aXYSYCVY += i11;
    }

    public byte[] eszJ2B0a() {
        byte[] bArrProcessBlock = this.eLbhX59K.processBlock(this.eszJ2B0a, 0, this.aXYSYCVY);
        zDWsfFRp();
        return bArrProcessBlock;
    }

    public void zDWsfFRp() {
        if (this.eszJ2B0a != null) {
            int i10 = 0;
            while (true) {
                byte[] bArr = this.eszJ2B0a;
                if (i10 >= bArr.length) {
                    break;
                }
                bArr[i10] = 0;
                i10++;
            }
        }
        this.aXYSYCVY = 0;
    }
}
