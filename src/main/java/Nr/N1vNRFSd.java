package Nr;

import Or.TPlO3;
import org.bouncycastle.crypto.AXWzg4r;
import org.bouncycastle.crypto.AfGFIA;
import org.bouncycastle.crypto.JQAVH;
import org.bouncycastle.crypto.JmXmcSi;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd extends JmXmcSi {
    public MY3jR yxejkub;

    public N1vNRFSd(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        this(n1vNRFSd, new LNd998w());
    }

    @Override // org.bouncycastle.crypto.JmXmcSi, org.bouncycastle.crypto.W7Cnq5
    public int dUI84(byte b10, byte[] bArr, int i10) {
        int i11 = this.rjljd6i;
        byte[] bArr2 = this.oZ7qYn;
        int i12 = 0;
        if (i11 == bArr2.length) {
            int iELbhX59K = this.qLLw0g.eLbhX59K(bArr2, 0, bArr, i10);
            this.rjljd6i = 0;
            i12 = iELbhX59K;
        }
        byte[] bArr3 = this.oZ7qYn;
        int i13 = this.rjljd6i;
        this.rjljd6i = i13 + 1;
        bArr3[i13] = b10;
        return i12;
    }

    @Override // org.bouncycastle.crypto.JmXmcSi, org.bouncycastle.crypto.W7Cnq5
    public int eLbhX59K(int i10) {
        int i11 = i10 + this.rjljd6i;
        byte[] bArr = this.oZ7qYn;
        int length = i11 % bArr.length;
        if (length != 0) {
            i11 -= length;
        } else if (!this.zPJpxWz) {
            return i11;
        }
        return i11 + bArr.length;
    }

    @Override // org.bouncycastle.crypto.JmXmcSi, org.bouncycastle.crypto.W7Cnq5
    public int eszJ2B0a(byte[] bArr, int i10) {
        int iELbhX59K;
        int iEszJ2B0a = this.qLLw0g.eszJ2B0a();
        if (this.zPJpxWz) {
            if (this.rjljd6i != iEszJ2B0a) {
                iELbhX59K = 0;
            } else {
                if ((iEszJ2B0a * 2) + i10 > bArr.length) {
                    rjljd6i();
                    throw new AfGFIA("output buffer too short");
                }
                iELbhX59K = this.qLLw0g.eLbhX59K(this.oZ7qYn, 0, bArr, i10);
                this.rjljd6i = 0;
            }
            this.yxejkub.eszJ2B0a(this.oZ7qYn, this.rjljd6i);
            int iELbhX59K2 = iELbhX59K + this.qLLw0g.eLbhX59K(this.oZ7qYn, 0, bArr, i10 + iELbhX59K);
            rjljd6i();
            return iELbhX59K2;
        }
        if (this.rjljd6i != iEszJ2B0a) {
            rjljd6i();
            throw new AXWzg4r("last block incomplete in decryption");
        }
        org.bouncycastle.crypto.N1vNRFSd n1vNRFSd = this.qLLw0g;
        byte[] bArr2 = this.oZ7qYn;
        int iELbhX59K3 = n1vNRFSd.eLbhX59K(bArr2, 0, bArr2, 0);
        this.rjljd6i = 0;
        try {
            int iAXYSYCVY = iELbhX59K3 - this.yxejkub.aXYSYCVY(this.oZ7qYn);
            System.arraycopy(this.oZ7qYn, 0, bArr, i10, iAXYSYCVY);
            return iAXYSYCVY;
        } finally {
            rjljd6i();
        }
    }

    @Override // org.bouncycastle.crypto.JmXmcSi, org.bouncycastle.crypto.W7Cnq5
    public int ivfTYNl(int i10) {
        int i11 = i10 + this.rjljd6i;
        byte[] bArr = this.oZ7qYn;
        int length = i11 % bArr.length;
        return length == 0 ? Math.max(0, i11 - bArr.length) : i11 - length;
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
        int iELbhX59K = 0;
        if (i11 > i14) {
            System.arraycopy(bArr, i10, bArr3, i13, i14);
            int iELbhX59K2 = this.qLLw0g.eLbhX59K(this.oZ7qYn, 0, bArr2, i12);
            this.rjljd6i = 0;
            i11 -= i14;
            i10 += i14;
            iELbhX59K = iELbhX59K2;
            while (i11 > this.oZ7qYn.length) {
                iELbhX59K += this.qLLw0g.eLbhX59K(bArr, i10, bArr2, i12 + iELbhX59K);
                i11 -= iAXYSYCVY;
                i10 += iAXYSYCVY;
            }
        }
        System.arraycopy(bArr, i10, this.oZ7qYn, this.rjljd6i, i11);
        this.rjljd6i += i11;
        return iELbhX59K;
    }

    @Override // org.bouncycastle.crypto.JmXmcSi, org.bouncycastle.crypto.W7Cnq5
    public void osx7Pl0E(boolean z10, JQAVH jqavh) {
        org.bouncycastle.crypto.N1vNRFSd n1vNRFSd;
        this.zPJpxWz = z10;
        rjljd6i();
        if (jqavh instanceof TPlO3) {
            TPlO3 tPlO3 = (TPlO3) jqavh;
            this.yxejkub.eLbhX59K(tPlO3.aXYSYCVY());
            n1vNRFSd = this.qLLw0g;
            jqavh = tPlO3.eszJ2B0a();
        } else {
            this.yxejkub.eLbhX59K(null);
            n1vNRFSd = this.qLLw0g;
        }
        n1vNRFSd.init(z10, jqavh);
    }

    public N1vNRFSd(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd, MY3jR mY3jR) {
        this.qLLw0g = n1vNRFSd;
        this.yxejkub = mY3jR;
        this.oZ7qYn = new byte[n1vNRFSd.eszJ2B0a()];
        this.rjljd6i = 0;
    }
}
