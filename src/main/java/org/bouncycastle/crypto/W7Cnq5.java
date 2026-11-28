package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 {
    public int aXYSYCVY;
    public boolean dUI84;
    public boolean eLbhX59K;
    public byte[] eszJ2B0a;
    public Qq2TyU2J ivfTYNl;
    public boolean osx7Pl0E;
    public N1vNRFSd zDWsfFRp;

    public W7Cnq5() {
    }

    public int aXYSYCVY() {
        return this.zDWsfFRp.eszJ2B0a();
    }

    public int dUI84(byte b10, byte[] bArr, int i10) {
        byte[] bArr2 = this.eszJ2B0a;
        int i11 = this.aXYSYCVY;
        int i12 = i11 + 1;
        this.aXYSYCVY = i12;
        bArr2[i11] = b10;
        if (i12 != bArr2.length) {
            return 0;
        }
        int iELbhX59K = this.zDWsfFRp.eLbhX59K(bArr2, 0, bArr, i10);
        this.aXYSYCVY = 0;
        return iELbhX59K;
    }

    public int eLbhX59K(int i10) {
        int iEszJ2B0a;
        if (this.dUI84 && this.eLbhX59K) {
            i10 += this.aXYSYCVY;
            iEszJ2B0a = this.zDWsfFRp.eszJ2B0a() + 2;
        } else {
            iEszJ2B0a = this.aXYSYCVY;
        }
        return i10 + iEszJ2B0a;
    }

    public int eszJ2B0a(byte[] bArr, int i10) {
        try {
            int i11 = this.aXYSYCVY;
            if (i10 + i11 > bArr.length) {
                throw new AfGFIA("output buffer too short for doFinal()");
            }
            int i12 = 0;
            if (i11 != 0) {
                if (!this.osx7Pl0E) {
                    throw new AXWzg4r("data not block size aligned");
                }
                N1vNRFSd n1vNRFSd = this.zDWsfFRp;
                byte[] bArr2 = this.eszJ2B0a;
                n1vNRFSd.eLbhX59K(bArr2, 0, bArr2, 0);
                int i13 = this.aXYSYCVY;
                this.aXYSYCVY = 0;
                System.arraycopy(this.eszJ2B0a, 0, bArr, i10, i13);
                i12 = i13;
            }
            rjljd6i();
            return i12;
        } catch (Throwable th2) {
            rjljd6i();
            throw th2;
        }
    }

    public int ivfTYNl(int i10) {
        int length;
        int i11 = i10 + this.aXYSYCVY;
        if (this.dUI84 && this.eLbhX59K) {
            length = (i11 % this.eszJ2B0a.length) - (this.zDWsfFRp.eszJ2B0a() + 2);
        } else {
            int length2 = this.eszJ2B0a.length;
            length = i11 % length2;
        }
        return i11 - length;
    }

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
        byte[] bArr3 = this.eszJ2B0a;
        int length = bArr3.length;
        int i15 = this.aXYSYCVY;
        int i16 = length - i15;
        if (i11 > i16) {
            System.arraycopy(bArr, i10, bArr3, i15, i16);
            iELbhX59K = this.zDWsfFRp.eLbhX59K(this.eszJ2B0a, 0, bArr2, i12);
            this.aXYSYCVY = 0;
            i14 = i11 - i16;
            i13 = i10 + i16;
            Qq2TyU2J qq2TyU2J = this.ivfTYNl;
            if (qq2TyU2J != null) {
                int iZDWsfFRp = i14 / qq2TyU2J.zDWsfFRp();
                if (iZDWsfFRp > 0) {
                    iELbhX59K += this.ivfTYNl.aXYSYCVY(bArr, i13, iZDWsfFRp, bArr2, i12 + iELbhX59K);
                    int iZDWsfFRp2 = iZDWsfFRp * this.ivfTYNl.zDWsfFRp();
                    i14 -= iZDWsfFRp2;
                    i13 += iZDWsfFRp2;
                }
            } else {
                while (i14 > this.eszJ2B0a.length) {
                    iELbhX59K += this.zDWsfFRp.eLbhX59K(bArr, i13, bArr2, i12 + iELbhX59K);
                    i14 -= iAXYSYCVY;
                    i13 += iAXYSYCVY;
                }
            }
        } else {
            i13 = i10;
            i14 = i11;
            iELbhX59K = 0;
        }
        System.arraycopy(bArr, i13, this.eszJ2B0a, this.aXYSYCVY, i14);
        int i17 = this.aXYSYCVY + i14;
        this.aXYSYCVY = i17;
        byte[] bArr4 = this.eszJ2B0a;
        if (i17 != bArr4.length) {
            return iELbhX59K;
        }
        int iELbhX59K2 = iELbhX59K + this.zDWsfFRp.eLbhX59K(bArr4, 0, bArr2, i12 + iELbhX59K);
        this.aXYSYCVY = 0;
        return iELbhX59K2;
    }

    public void osx7Pl0E(boolean z10, JQAVH jqavh) {
        this.eLbhX59K = z10;
        rjljd6i();
        this.zDWsfFRp.init(z10, jqavh);
    }

    public void rjljd6i() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.eszJ2B0a;
            if (i10 >= bArr.length) {
                this.aXYSYCVY = 0;
                this.zDWsfFRp.reset();
                return;
            } else {
                bArr[i10] = 0;
                i10++;
            }
        }
    }

    public N1vNRFSd zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public W7Cnq5(N1vNRFSd n1vNRFSd) {
        this.zDWsfFRp = n1vNRFSd;
        if (n1vNRFSd instanceof Qq2TyU2J) {
            Qq2TyU2J qq2TyU2J = (Qq2TyU2J) n1vNRFSd;
            this.ivfTYNl = qq2TyU2J;
            this.eszJ2B0a = new byte[qq2TyU2J.zDWsfFRp()];
        } else {
            this.ivfTYNl = null;
            this.eszJ2B0a = new byte[n1vNRFSd.eszJ2B0a()];
        }
        boolean z10 = false;
        this.aXYSYCVY = 0;
        String algorithmName = n1vNRFSd.getAlgorithmName();
        int iIndexOf = algorithmName.indexOf(47) + 1;
        boolean z11 = iIndexOf > 0 && algorithmName.startsWith("PGP", iIndexOf);
        this.dUI84 = z11;
        if (z11 || (n1vNRFSd instanceof BgOcqi)) {
            this.osx7Pl0E = true;
            return;
        }
        if (iIndexOf > 0 && algorithmName.startsWith("OpenPGP", iIndexOf)) {
            z10 = true;
        }
        this.osx7Pl0E = z10;
    }
}
