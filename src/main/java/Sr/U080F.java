package Sr;

import Or.FtRxP0tp;
import Or.TPlO3;
import java.security.SecureRandom;
import kotlin.UByte;
import org.bouncycastle.crypto.Kuh1mAB7;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.QLaNltKD;

/* JADX INFO: loaded from: classes5.dex */
public class U080F implements QLaNltKD {
    public LksRT6 dUI84;
    public byte[] jAM6dcNA;
    public int mTWLV;
    public LksRT6 oZ7qYn;
    public byte oyaOvpOs;
    public int q1ORKN;
    public SecureRandom qLLw0g;
    public byte[] rJCQt16;
    public LksRT6 rjljd6i;
    public byte[] rtsRj;
    public int uTIfLNK0;
    public boolean uYRSwDm;
    public int yxejkub;
    public org.bouncycastle.crypto.MY3jR zPJpxWz;

    public U080F(org.bouncycastle.crypto.MY3jR mY3jR, LksRT6 lksRT6, LksRT6 lksRT7, int i10, byte b10) {
        this(mY3jR, lksRT6, lksRT6, lksRT7, i10, b10);
    }

    private void zDWsfFRp(byte[] bArr) {
        for (int i10 = 0; i10 != bArr.length; i10++) {
            bArr[i10] = 0;
        }
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public byte[] aXYSYCVY() {
        int digestSize = this.dUI84.getDigestSize();
        int i10 = this.q1ORKN;
        if (digestSize != i10) {
            throw new IllegalStateException();
        }
        LksRT6 lksRT6 = this.dUI84;
        byte[] bArr = this.jAM6dcNA;
        lksRT6.doFinal(bArr, (bArr.length - i10) - this.yxejkub);
        if (this.yxejkub != 0) {
            if (!this.uYRSwDm) {
                this.qLLw0g.nextBytes(this.rJCQt16);
            }
            byte[] bArr2 = this.rJCQt16;
            byte[] bArr3 = this.jAM6dcNA;
            int length = bArr3.length;
            int i11 = this.yxejkub;
            System.arraycopy(bArr2, 0, bArr3, length - i11, i11);
        }
        int i12 = this.q1ORKN;
        byte[] bArr4 = new byte[i12];
        LksRT6 lksRT7 = this.oZ7qYn;
        byte[] bArr5 = this.jAM6dcNA;
        lksRT7.update(bArr5, 0, bArr5.length);
        this.oZ7qYn.doFinal(bArr4, 0);
        byte[] bArr6 = this.rtsRj;
        int length2 = bArr6.length;
        int i13 = this.yxejkub;
        int i14 = this.q1ORKN;
        bArr6[(((length2 - i13) - 1) - i14) - 1] = 1;
        System.arraycopy(this.rJCQt16, 0, bArr6, ((bArr6.length - i13) - i14) - 1, i13);
        byte[] bArrIvfTYNl = ivfTYNl(bArr4, 0, i12, (this.rtsRj.length - this.q1ORKN) - 1);
        for (int i15 = 0; i15 != bArrIvfTYNl.length; i15++) {
            byte[] bArr7 = this.rtsRj;
            bArr7[i15] = (byte) (bArr7[i15] ^ bArrIvfTYNl[i15]);
        }
        byte[] bArr8 = this.rtsRj;
        int length3 = bArr8.length;
        int i16 = this.q1ORKN;
        System.arraycopy(bArr4, 0, bArr8, (length3 - i16) - 1, i16);
        byte[] bArr9 = this.rtsRj;
        bArr9[0] = (byte) ((255 >>> ((bArr9.length * 8) - this.mTWLV)) & bArr9[0]);
        bArr9[bArr9.length - 1] = this.oyaOvpOs;
        byte[] bArrProcessBlock = this.zPJpxWz.processBlock(bArr9, 0, bArr9.length);
        zDWsfFRp(this.rtsRj);
        return bArrProcessBlock;
    }

    public void dUI84() {
        this.dUI84.reset();
    }

    public final void eLbhX59K(int i10, byte[] bArr) {
        bArr[0] = (byte) (i10 >>> 24);
        bArr[1] = (byte) (i10 >>> 16);
        bArr[2] = (byte) (i10 >>> 8);
        bArr[3] = (byte) i10;
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public boolean eszJ2B0a(byte[] bArr) {
        int digestSize = this.dUI84.getDigestSize();
        int i10 = this.q1ORKN;
        if (digestSize != i10) {
            throw new IllegalStateException();
        }
        LksRT6 lksRT6 = this.dUI84;
        byte[] bArr2 = this.jAM6dcNA;
        lksRT6.doFinal(bArr2, (bArr2.length - i10) - this.yxejkub);
        try {
            byte[] bArrProcessBlock = this.zPJpxWz.processBlock(bArr, 0, bArr.length);
            byte[] bArr3 = this.rtsRj;
            wt.MY3jR.eTQUrp(bArr3, 0, bArr3.length - bArrProcessBlock.length, (byte) 0);
            byte[] bArr4 = this.rtsRj;
            System.arraycopy(bArrProcessBlock, 0, bArr4, bArr4.length - bArrProcessBlock.length, bArrProcessBlock.length);
            byte[] bArr5 = this.rtsRj;
            int length = 255 >>> ((bArr5.length * 8) - this.mTWLV);
            byte b10 = bArr5[0];
            if ((b10 & UByte.MAX_VALUE) != (b10 & length) || bArr5[bArr5.length - 1] != this.oyaOvpOs) {
                zDWsfFRp(bArr5);
                return false;
            }
            int length2 = bArr5.length;
            int i11 = this.q1ORKN;
            byte[] bArrIvfTYNl = ivfTYNl(bArr5, (length2 - i11) - 1, i11, (bArr5.length - i11) - 1);
            for (int i12 = 0; i12 != bArrIvfTYNl.length; i12++) {
                byte[] bArr6 = this.rtsRj;
                bArr6[i12] = (byte) (bArr6[i12] ^ bArrIvfTYNl[i12]);
            }
            byte[] bArr7 = this.rtsRj;
            bArr7[0] = (byte) (length & bArr7[0]);
            int i13 = 0;
            while (true) {
                byte[] bArr8 = this.rtsRj;
                int length3 = bArr8.length;
                int i14 = this.q1ORKN;
                int i15 = this.yxejkub;
                if (i13 != ((length3 - i14) - i15) - 2) {
                    if (bArr8[i13] != 0) {
                        zDWsfFRp(bArr8);
                        return false;
                    }
                    i13++;
                } else {
                    if (bArr8[((bArr8.length - i14) - i15) - 2] != 1) {
                        zDWsfFRp(bArr8);
                        return false;
                    }
                    if (this.uYRSwDm) {
                        byte[] bArr9 = this.rJCQt16;
                        byte[] bArr10 = this.jAM6dcNA;
                        System.arraycopy(bArr9, 0, bArr10, bArr10.length - i15, i15);
                    } else {
                        int length4 = ((bArr8.length - i15) - i14) - 1;
                        byte[] bArr11 = this.jAM6dcNA;
                        System.arraycopy(bArr8, length4, bArr11, bArr11.length - i15, i15);
                    }
                    LksRT6 lksRT7 = this.oZ7qYn;
                    byte[] bArr12 = this.jAM6dcNA;
                    lksRT7.update(bArr12, 0, bArr12.length);
                    LksRT6 lksRT8 = this.oZ7qYn;
                    byte[] bArr13 = this.jAM6dcNA;
                    lksRT8.doFinal(bArr13, bArr13.length - this.q1ORKN);
                    int length5 = this.rtsRj.length;
                    int i16 = this.q1ORKN;
                    int i17 = (length5 - i16) - 1;
                    int length6 = this.jAM6dcNA.length - i16;
                    while (true) {
                        byte[] bArr14 = this.jAM6dcNA;
                        if (length6 == bArr14.length) {
                            zDWsfFRp(bArr14);
                            zDWsfFRp(this.rtsRj);
                            return true;
                        }
                        if ((this.rtsRj[i17] ^ bArr14[length6]) != 0) {
                            zDWsfFRp(bArr14);
                            zDWsfFRp(this.rtsRj);
                            return false;
                        }
                        i17++;
                        length6++;
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (jqavh instanceof TPlO3) {
            TPlO3 tPlO3 = (TPlO3) jqavh;
            org.bouncycastle.crypto.JQAVH jqavhEszJ2B0a = tPlO3.eszJ2B0a();
            this.qLLw0g = tPlO3.aXYSYCVY();
            jqavh = jqavhEszJ2B0a;
        } else if (z10) {
            this.qLLw0g = org.bouncycastle.crypto.Gyx10a.zDWsfFRp();
        }
        this.zPJpxWz.init(z10, jqavh);
        int iBitLength = ((FtRxP0tp) jqavh).zDWsfFRp().bitLength();
        int i10 = iBitLength - 1;
        this.mTWLV = i10;
        if (i10 < (this.q1ORKN * 8) + (this.yxejkub * 8) + 9) {
            throw new IllegalArgumentException("key too small for specified hash and salt lengths");
        }
        this.rtsRj = new byte[(iBitLength + 6) / 8];
        dUI84();
    }

    public final byte[] ivfTYNl(byte[] bArr, int i10, int i11, int i12) {
        LksRT6 lksRT6 = this.rjljd6i;
        if (!(lksRT6 instanceof Kuh1mAB7)) {
            return osx7Pl0E(bArr, i10, i11, i12);
        }
        byte[] bArr2 = new byte[i12];
        lksRT6.update(bArr, i10, i11);
        ((Kuh1mAB7) this.rjljd6i).aXYSYCVY(bArr2, 0, i12);
        return bArr2;
    }

    public final byte[] osx7Pl0E(byte[] bArr, int i10, int i11, int i12) {
        int i13;
        byte[] bArr2 = new byte[i12];
        byte[] bArr3 = new byte[this.uTIfLNK0];
        byte[] bArr4 = new byte[4];
        this.rjljd6i.reset();
        int i14 = 0;
        while (true) {
            i13 = this.uTIfLNK0;
            if (i14 >= i12 / i13) {
                break;
            }
            eLbhX59K(i14, bArr4);
            this.rjljd6i.update(bArr, i10, i11);
            this.rjljd6i.update(bArr4, 0, 4);
            this.rjljd6i.doFinal(bArr3, 0);
            int i15 = this.uTIfLNK0;
            System.arraycopy(bArr3, 0, bArr2, i14 * i15, i15);
            i14++;
        }
        if (i13 * i14 < i12) {
            eLbhX59K(i14, bArr4);
            this.rjljd6i.update(bArr, i10, i11);
            this.rjljd6i.update(bArr4, 0, 4);
            this.rjljd6i.doFinal(bArr3, 0);
            int i16 = this.uTIfLNK0;
            System.arraycopy(bArr3, 0, bArr2, i14 * i16, i12 - (i14 * i16));
        }
        return bArr2;
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void update(byte b10) {
        this.dUI84.update(b10);
    }

    public U080F(org.bouncycastle.crypto.MY3jR mY3jR, LksRT6 lksRT6, LksRT6 lksRT7, LksRT6 lksRT8, int i10, byte b10) {
        this.zPJpxWz = mY3jR;
        this.dUI84 = lksRT6;
        this.oZ7qYn = lksRT7;
        this.rjljd6i = lksRT8;
        this.q1ORKN = lksRT7.getDigestSize();
        this.uTIfLNK0 = lksRT8.getDigestSize();
        this.uYRSwDm = false;
        this.yxejkub = i10;
        this.rJCQt16 = new byte[i10];
        this.jAM6dcNA = new byte[i10 + 8 + this.q1ORKN];
        this.oyaOvpOs = b10;
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void update(byte[] bArr, int i10, int i11) {
        this.dUI84.update(bArr, i10, i11);
    }
}
