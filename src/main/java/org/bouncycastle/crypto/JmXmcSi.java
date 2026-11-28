package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes5.dex */
public class JmXmcSi extends W7Cnq5 {
    public byte[] oZ7qYn;
    public Qq2TyU2J q1ORKN;
    public N1vNRFSd qLLw0g;
    public int rjljd6i;
    public boolean uTIfLNK0;
    public boolean uYRSwDm;
    public boolean zPJpxWz;

    public JmXmcSi() {
    }

    @Override // org.bouncycastle.crypto.W7Cnq5
    public int aXYSYCVY() {
        return this.qLLw0g.eszJ2B0a();
    }

    @Override // org.bouncycastle.crypto.W7Cnq5
    public int dUI84(byte b10, byte[] bArr, int i10) {
        byte[] bArr2 = this.oZ7qYn;
        int i11 = this.rjljd6i;
        int i12 = i11 + 1;
        this.rjljd6i = i12;
        bArr2[i11] = b10;
        if (i12 != bArr2.length) {
            return 0;
        }
        int iELbhX59K = this.qLLw0g.eLbhX59K(bArr2, 0, bArr, i10);
        this.rjljd6i = 0;
        return iELbhX59K;
    }

    @Override // org.bouncycastle.crypto.W7Cnq5
    public int eLbhX59K(int i10) {
        int iEszJ2B0a;
        if (this.uYRSwDm && this.zPJpxWz) {
            i10 += this.rjljd6i;
            iEszJ2B0a = this.qLLw0g.eszJ2B0a() + 2;
        } else {
            iEszJ2B0a = this.rjljd6i;
        }
        return i10 + iEszJ2B0a;
    }

    @Override // org.bouncycastle.crypto.W7Cnq5
    public int eszJ2B0a(byte[] bArr, int i10) {
        try {
            int i11 = this.rjljd6i;
            if (i10 + i11 > bArr.length) {
                throw new AfGFIA("output buffer too short for doFinal()");
            }
            int i12 = 0;
            if (i11 != 0) {
                if (!this.uTIfLNK0) {
                    throw new AXWzg4r("data not block size aligned");
                }
                N1vNRFSd n1vNRFSd = this.qLLw0g;
                byte[] bArr2 = this.oZ7qYn;
                n1vNRFSd.eLbhX59K(bArr2, 0, bArr2, 0);
                int i13 = this.rjljd6i;
                this.rjljd6i = 0;
                System.arraycopy(this.oZ7qYn, 0, bArr, i10, i13);
                i12 = i13;
            }
            rjljd6i();
            return i12;
        } catch (Throwable th2) {
            rjljd6i();
            throw th2;
        }
    }

    @Override // org.bouncycastle.crypto.W7Cnq5
    public int ivfTYNl(int i10) {
        int length;
        int i11 = i10 + this.rjljd6i;
        if (this.uYRSwDm && this.zPJpxWz) {
            length = (i11 % this.oZ7qYn.length) - (this.qLLw0g.eszJ2B0a() + 2);
        } else {
            int length2 = this.oZ7qYn.length;
            length = i11 % length2;
        }
        return i11 - length;
    }

    @Override // org.bouncycastle.crypto.W7Cnq5
    public int oZ7qYn(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13;
        int i14;
        int iELbhX59K;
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
        int i15 = this.rjljd6i;
        int i16 = length - i15;
        if (i11 > i16) {
            System.arraycopy(bArr, i10, bArr3, i15, i16);
            iELbhX59K = this.qLLw0g.eLbhX59K(this.oZ7qYn, 0, bArr2, i12);
            this.rjljd6i = 0;
            i14 = i11 - i16;
            i13 = i10 + i16;
            Qq2TyU2J qq2TyU2J = this.q1ORKN;
            if (qq2TyU2J != null) {
                int iZDWsfFRp = i14 / qq2TyU2J.zDWsfFRp();
                if (iZDWsfFRp > 0) {
                    iELbhX59K += this.q1ORKN.aXYSYCVY(bArr, i13, iZDWsfFRp, bArr2, i12 + iELbhX59K);
                    int iZDWsfFRp2 = iZDWsfFRp * this.q1ORKN.zDWsfFRp();
                    i14 -= iZDWsfFRp2;
                    i13 += iZDWsfFRp2;
                }
            } else {
                while (i14 > this.oZ7qYn.length) {
                    iELbhX59K += this.qLLw0g.eLbhX59K(bArr, i13, bArr2, i12 + iELbhX59K);
                    i14 -= iAXYSYCVY;
                    i13 += iAXYSYCVY;
                }
            }
        } else {
            i13 = i10;
            i14 = i11;
            iELbhX59K = 0;
        }
        System.arraycopy(bArr, i13, this.oZ7qYn, this.rjljd6i, i14);
        int i17 = this.rjljd6i + i14;
        this.rjljd6i = i17;
        byte[] bArr4 = this.oZ7qYn;
        if (i17 != bArr4.length) {
            return iELbhX59K;
        }
        int iELbhX59K2 = iELbhX59K + this.qLLw0g.eLbhX59K(bArr4, 0, bArr2, i12 + iELbhX59K);
        this.rjljd6i = 0;
        return iELbhX59K2;
    }

    @Override // org.bouncycastle.crypto.W7Cnq5
    public void osx7Pl0E(boolean z10, JQAVH jqavh) {
        this.zPJpxWz = z10;
        rjljd6i();
        this.qLLw0g.init(z10, jqavh);
    }

    @Override // org.bouncycastle.crypto.W7Cnq5
    public void rjljd6i() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.oZ7qYn;
            if (i10 >= bArr.length) {
                this.rjljd6i = 0;
                this.qLLw0g.reset();
                return;
            } else {
                bArr[i10] = 0;
                i10++;
            }
        }
    }

    @Override // org.bouncycastle.crypto.W7Cnq5
    public N1vNRFSd zDWsfFRp() {
        return this.qLLw0g;
    }

    public JmXmcSi(N1vNRFSd n1vNRFSd) {
        this.qLLw0g = n1vNRFSd;
        if (n1vNRFSd instanceof Qq2TyU2J) {
            Qq2TyU2J qq2TyU2J = (Qq2TyU2J) n1vNRFSd;
            this.q1ORKN = qq2TyU2J;
            this.oZ7qYn = new byte[qq2TyU2J.zDWsfFRp()];
        } else {
            this.q1ORKN = null;
            this.oZ7qYn = new byte[n1vNRFSd.eszJ2B0a()];
        }
        boolean z10 = false;
        this.rjljd6i = 0;
        String algorithmName = n1vNRFSd.getAlgorithmName();
        int iIndexOf = algorithmName.indexOf(47) + 1;
        boolean z11 = iIndexOf > 0 && algorithmName.startsWith("PGP", iIndexOf);
        this.uYRSwDm = z11;
        if (z11 || (n1vNRFSd instanceof BgOcqi)) {
            this.uTIfLNK0 = true;
            return;
        }
        if (iIndexOf > 0 && algorithmName.startsWith("OpenPGP", iIndexOf)) {
            z10 = true;
        }
        this.uTIfLNK0 = z10;
    }
}
