package Gr;

import java.io.ByteArrayInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class ItX6BnZf {
    public org.bouncycastle.crypto.XR9Xco aXYSYCVY;
    public org.bouncycastle.crypto.JQAVH dUI84;
    public org.bouncycastle.crypto.ZKBAd eLbhX59K;
    public org.bouncycastle.crypto.LNd998w eszJ2B0a;
    public byte[] ivfTYNl;
    public org.bouncycastle.crypto.JQAVH oZ7qYn;
    public boolean osx7Pl0E;
    public org.bouncycastle.crypto.GMtmhHQ q1ORKN;
    public org.bouncycastle.crypto.generators.Lx1jI qLLw0g;
    public Or.ZTkvew3 rjljd6i;
    public byte[] uTIfLNK0;
    public org.bouncycastle.crypto.W7Cnq5 zDWsfFRp;
    public byte[] zPJpxWz;

    public ItX6BnZf(org.bouncycastle.crypto.LNd998w lNd998w, org.bouncycastle.crypto.XR9Xco xR9Xco, org.bouncycastle.crypto.ZKBAd zKBAd) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = xR9Xco;
        this.eLbhX59K = zKBAd;
        this.ivfTYNl = new byte[zKBAd.getMacSize()];
        this.zDWsfFRp = null;
    }

    public final byte[] aXYSYCVY(byte[] bArr, int i10, int i11) {
        org.bouncycastle.crypto.W7Cnq5 w7Cnq5;
        org.bouncycastle.crypto.JQAVH vX4rr;
        byte[] bArr2;
        byte[] bArr3;
        if (this.zDWsfFRp == null) {
            byte[] bArr4 = new byte[i11];
            int iELbhX59K = this.rjljd6i.eLbhX59K() / 8;
            bArr2 = new byte[iELbhX59K];
            int i12 = i11 + iELbhX59K;
            byte[] bArr5 = new byte[i12];
            this.aXYSYCVY.generateBytes(bArr5, 0, i12);
            if (this.zPJpxWz.length != 0) {
                System.arraycopy(bArr5, 0, bArr2, 0, iELbhX59K);
                System.arraycopy(bArr5, iELbhX59K, bArr4, 0, i11);
            } else {
                System.arraycopy(bArr5, 0, bArr4, 0, i11);
                System.arraycopy(bArr5, i11, bArr2, 0, iELbhX59K);
            }
            bArr3 = new byte[i11];
            for (int i13 = 0; i13 != i11; i13++) {
                bArr3[i13] = (byte) (bArr[i10 + i13] ^ bArr4[i13]);
            }
        } else {
            int iZDWsfFRp = ((Or.ZQB7k) this.rjljd6i).zDWsfFRp() / 8;
            byte[] bArr6 = new byte[iZDWsfFRp];
            int iELbhX59K2 = this.rjljd6i.eLbhX59K() / 8;
            byte[] bArr7 = new byte[iELbhX59K2];
            int i14 = iZDWsfFRp + iELbhX59K2;
            byte[] bArr8 = new byte[i14];
            this.aXYSYCVY.generateBytes(bArr8, 0, i14);
            System.arraycopy(bArr8, 0, bArr6, 0, iZDWsfFRp);
            System.arraycopy(bArr8, iZDWsfFRp, bArr7, 0, iELbhX59K2);
            if (this.uTIfLNK0 != null) {
                w7Cnq5 = this.zDWsfFRp;
                vX4rr = new Or.Db8eU7XV(new Or.VX4rr(bArr6), this.uTIfLNK0);
            } else {
                w7Cnq5 = this.zDWsfFRp;
                vX4rr = new Or.VX4rr(bArr6);
            }
            w7Cnq5.osx7Pl0E(true, vX4rr);
            byte[] bArr9 = new byte[this.zDWsfFRp.eLbhX59K(i11)];
            int iOZ7qYn = this.zDWsfFRp.oZ7qYn(bArr, i10, i11, bArr9, 0);
            i11 = iOZ7qYn + this.zDWsfFRp.eszJ2B0a(bArr9, iOZ7qYn);
            bArr2 = bArr7;
            bArr3 = bArr9;
        }
        byte[] bArrAXYSYCVY = this.rjljd6i.aXYSYCVY();
        byte[] bArrIvfTYNl = this.zPJpxWz.length != 0 ? ivfTYNl(bArrAXYSYCVY) : null;
        int macSize = this.eLbhX59K.getMacSize();
        byte[] bArr10 = new byte[macSize];
        this.eLbhX59K.init(new Or.VX4rr(bArr2));
        this.eLbhX59K.update(bArr3, 0, bArr3.length);
        if (bArrAXYSYCVY != null) {
            this.eLbhX59K.update(bArrAXYSYCVY, 0, bArrAXYSYCVY.length);
        }
        if (this.zPJpxWz.length != 0) {
            this.eLbhX59K.update(bArrIvfTYNl, 0, bArrIvfTYNl.length);
        }
        this.eLbhX59K.doFinal(bArr10, 0);
        byte[] bArr11 = this.zPJpxWz;
        byte[] bArr12 = new byte[bArr11.length + i11 + macSize];
        System.arraycopy(bArr11, 0, bArr12, 0, bArr11.length);
        System.arraycopy(bArr3, 0, bArr12, this.zPJpxWz.length, i11);
        System.arraycopy(bArr10, 0, bArr12, this.zPJpxWz.length + i11, macSize);
        return bArr12;
    }

    public void dUI84(Or.AAnYcst aAnYcst, org.bouncycastle.crypto.JQAVH jqavh, org.bouncycastle.crypto.GMtmhHQ gMtmhHQ) {
        this.osx7Pl0E = false;
        this.dUI84 = aAnYcst;
        this.q1ORKN = gMtmhHQ;
        eLbhX59K(jqavh);
    }

    public final void eLbhX59K(org.bouncycastle.crypto.JQAVH jqavh) {
        if (jqavh instanceof Or.Db8eU7XV) {
            Or.Db8eU7XV db8eU7XV = (Or.Db8eU7XV) jqavh;
            this.uTIfLNK0 = db8eU7XV.eszJ2B0a();
            jqavh = db8eU7XV.aXYSYCVY();
        } else {
            this.uTIfLNK0 = null;
        }
        this.rjljd6i = (Or.ZTkvew3) jqavh;
    }

    public final byte[] eszJ2B0a(byte[] bArr, int i10, int i11) throws org.bouncycastle.crypto.PGzD6265 {
        byte[] bArr2;
        byte[] bArr3;
        int iOZ7qYn;
        byte[] bArr4;
        if (i11 < this.zPJpxWz.length + this.eLbhX59K.getMacSize()) {
            throw new org.bouncycastle.crypto.PGzD6265("Length of input must be greater than the MAC and V combined");
        }
        if (this.zDWsfFRp == null) {
            int length = (i11 - this.zPJpxWz.length) - this.eLbhX59K.getMacSize();
            byte[] bArr5 = new byte[length];
            int iELbhX59K = this.rjljd6i.eLbhX59K() / 8;
            bArr2 = new byte[iELbhX59K];
            int i12 = length + iELbhX59K;
            byte[] bArr6 = new byte[i12];
            this.aXYSYCVY.generateBytes(bArr6, 0, i12);
            if (this.zPJpxWz.length != 0) {
                System.arraycopy(bArr6, 0, bArr2, 0, iELbhX59K);
                System.arraycopy(bArr6, iELbhX59K, bArr5, 0, length);
            } else {
                System.arraycopy(bArr6, 0, bArr5, 0, length);
                System.arraycopy(bArr6, length, bArr2, 0, iELbhX59K);
            }
            bArr4 = new byte[length];
            for (int i13 = 0; i13 != length; i13++) {
                bArr4[i13] = (byte) (bArr[(this.zPJpxWz.length + i10) + i13] ^ bArr5[i13]);
            }
            bArr3 = bArr;
            iOZ7qYn = 0;
        } else {
            int iZDWsfFRp = ((Or.ZQB7k) this.rjljd6i).zDWsfFRp() / 8;
            byte[] bArr7 = new byte[iZDWsfFRp];
            int iELbhX59K2 = this.rjljd6i.eLbhX59K() / 8;
            bArr2 = new byte[iELbhX59K2];
            int i14 = iZDWsfFRp + iELbhX59K2;
            byte[] bArr8 = new byte[i14];
            this.aXYSYCVY.generateBytes(bArr8, 0, i14);
            System.arraycopy(bArr8, 0, bArr7, 0, iZDWsfFRp);
            System.arraycopy(bArr8, iZDWsfFRp, bArr2, 0, iELbhX59K2);
            org.bouncycastle.crypto.JQAVH vX4rr = new Or.VX4rr(bArr7);
            byte[] bArr9 = this.uTIfLNK0;
            if (bArr9 != null) {
                vX4rr = new Or.Db8eU7XV(vX4rr, bArr9);
            }
            this.zDWsfFRp.osx7Pl0E(false, vX4rr);
            byte[] bArr10 = new byte[this.zDWsfFRp.eLbhX59K((i11 - this.zPJpxWz.length) - this.eLbhX59K.getMacSize())];
            org.bouncycastle.crypto.W7Cnq5 w7Cnq5 = this.zDWsfFRp;
            byte[] bArr11 = this.zPJpxWz;
            bArr3 = bArr;
            iOZ7qYn = w7Cnq5.oZ7qYn(bArr3, i10 + bArr11.length, (i11 - bArr11.length) - this.eLbhX59K.getMacSize(), bArr10, 0);
            bArr4 = bArr10;
        }
        byte[] bArrAXYSYCVY = this.rjljd6i.aXYSYCVY();
        byte[] bArrIvfTYNl = this.zPJpxWz.length != 0 ? ivfTYNl(bArrAXYSYCVY) : null;
        int i15 = i10 + i11;
        byte[] bArrC1pvtY = wt.MY3jR.c1pvtY(bArr3, i15 - this.eLbhX59K.getMacSize(), i15);
        int length2 = bArrC1pvtY.length;
        byte[] bArr12 = new byte[length2];
        this.eLbhX59K.init(new Or.VX4rr(bArr2));
        org.bouncycastle.crypto.ZKBAd zKBAd = this.eLbhX59K;
        byte[] bArr13 = this.zPJpxWz;
        zKBAd.update(bArr3, i10 + bArr13.length, (i11 - bArr13.length) - length2);
        if (bArrAXYSYCVY != null) {
            this.eLbhX59K.update(bArrAXYSYCVY, 0, bArrAXYSYCVY.length);
        }
        if (this.zPJpxWz.length != 0) {
            this.eLbhX59K.update(bArrIvfTYNl, 0, bArrIvfTYNl.length);
        }
        this.eLbhX59K.doFinal(bArr12, 0);
        if (!wt.MY3jR.n84TFkA9(bArrC1pvtY, bArr12)) {
            throw new org.bouncycastle.crypto.PGzD6265("invalid MAC");
        }
        org.bouncycastle.crypto.W7Cnq5 w7Cnq6 = this.zDWsfFRp;
        return w7Cnq6 == null ? bArr4 : wt.MY3jR.c1pvtY(bArr4, 0, iOZ7qYn + w7Cnq6.eszJ2B0a(bArr4, iOZ7qYn));
    }

    public byte[] ivfTYNl(byte[] bArr) {
        byte[] bArr2 = new byte[8];
        if (bArr != null) {
            wt.SFMiYa.oyaOvpOs(((long) bArr.length) * 8, bArr2, 0);
        }
        return bArr2;
    }

    public void oZ7qYn(Or.AAnYcst aAnYcst, org.bouncycastle.crypto.JQAVH jqavh, org.bouncycastle.crypto.generators.Lx1jI lx1jI) {
        this.osx7Pl0E = true;
        this.oZ7qYn = aAnYcst;
        this.qLLw0g = lx1jI;
        eLbhX59K(jqavh);
    }

    public org.bouncycastle.crypto.ZKBAd osx7Pl0E() {
        return this.eLbhX59K;
    }

    public void rjljd6i(boolean z10, org.bouncycastle.crypto.JQAVH jqavh, org.bouncycastle.crypto.JQAVH jqavh2, org.bouncycastle.crypto.JQAVH jqavh3) {
        this.osx7Pl0E = z10;
        this.dUI84 = jqavh;
        this.oZ7qYn = jqavh2;
        this.zPJpxWz = new byte[0];
        eLbhX59K(jqavh3);
    }

    public org.bouncycastle.crypto.W7Cnq5 zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public byte[] zPJpxWz(byte[] bArr, int i10, int i11) throws org.bouncycastle.crypto.PGzD6265 {
        if (this.osx7Pl0E) {
            org.bouncycastle.crypto.generators.Lx1jI lx1jI = this.qLLw0g;
            if (lx1jI != null) {
                org.bouncycastle.crypto.RkdvoZ rkdvoZEszJ2B0a = lx1jI.eszJ2B0a();
                this.dUI84 = rkdvoZEszJ2B0a.aXYSYCVY().eszJ2B0a();
                this.zPJpxWz = rkdvoZEszJ2B0a.eszJ2B0a();
            }
        } else if (this.q1ORKN != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr, i10, i11);
            try {
                this.oZ7qYn = this.q1ORKN.eszJ2B0a(byteArrayInputStream);
                this.zPJpxWz = wt.MY3jR.c1pvtY(bArr, i10, (i11 - byteArrayInputStream.available()) + i10);
            } catch (IOException e10) {
                throw new org.bouncycastle.crypto.PGzD6265("unable to recover ephemeral public key: " + e10.getMessage(), e10);
            } catch (IllegalArgumentException e11) {
                throw new org.bouncycastle.crypto.PGzD6265("unable to recover ephemeral public key: " + e11.getMessage(), e11);
            }
        }
        this.eszJ2B0a.init(this.dUI84);
        byte[] bArrAXYSYCVY = wt.AAnYcst.aXYSYCVY(this.eszJ2B0a.aXYSYCVY(), this.eszJ2B0a.eszJ2B0a(this.oZ7qYn));
        byte[] bArr2 = this.zPJpxWz;
        if (bArr2.length != 0) {
            byte[] bArrMTWLV = wt.MY3jR.mTWLV(bArr2, bArrAXYSYCVY);
            wt.MY3jR.mK94T(bArrAXYSYCVY, (byte) 0);
            bArrAXYSYCVY = bArrMTWLV;
        }
        try {
            this.aXYSYCVY.init(new Or.AL02fFI(bArrAXYSYCVY, this.rjljd6i.eszJ2B0a()));
            return this.osx7Pl0E ? aXYSYCVY(bArr, i10, i11) : eszJ2B0a(bArr, i10, i11);
        } finally {
            wt.MY3jR.mK94T(bArrAXYSYCVY, (byte) 0);
        }
    }

    public ItX6BnZf(org.bouncycastle.crypto.LNd998w lNd998w, org.bouncycastle.crypto.XR9Xco xR9Xco, org.bouncycastle.crypto.ZKBAd zKBAd, org.bouncycastle.crypto.W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = xR9Xco;
        this.eLbhX59K = zKBAd;
        this.ivfTYNl = new byte[zKBAd.getMacSize()];
        this.zDWsfFRp = w7Cnq5;
    }
}
