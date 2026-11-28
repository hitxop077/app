package Sr;

import Or.FtRxP0tp;
import kotlin.UByte;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.QLaNltKD;

/* JADX INFO: loaded from: classes5.dex */
public class VVpVRy implements QLaNltKD {
    public LksRT6 dUI84;
    public byte[] mTWLV;
    public org.bouncycastle.crypto.MY3jR oZ7qYn;
    public byte[] q1ORKN;
    public byte[] qLLw0g;
    public byte[] rJCQt16;
    public int rjljd6i;
    public int uTIfLNK0;
    public boolean uYRSwDm;
    public byte[] yxejkub;
    public int zPJpxWz;

    public VVpVRy(org.bouncycastle.crypto.MY3jR mY3jR, LksRT6 lksRT6, boolean z10) {
        int iIntValue;
        this.oZ7qYn = mY3jR;
        this.dUI84 = lksRT6;
        if (z10) {
            iIntValue = 188;
        } else {
            Integer numEszJ2B0a = SFMiYa.eszJ2B0a(lksRT6);
            if (numEszJ2B0a == null) {
                throw new IllegalArgumentException("no valid trailer for digest: " + lksRT6.getAlgorithmName());
            }
            iIntValue = numEszJ2B0a.intValue();
        }
        this.rjljd6i = iIntValue;
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public byte[] aXYSYCVY() {
        int length;
        int i10;
        int i11;
        int i12;
        int digestSize = this.dUI84.getDigestSize();
        if (this.rjljd6i == 188) {
            byte[] bArr = this.qLLw0g;
            length = (bArr.length - digestSize) - 1;
            this.dUI84.doFinal(bArr, length);
            byte[] bArr2 = this.qLLw0g;
            bArr2[bArr2.length - 1] = -68;
            i10 = 8;
        } else {
            byte[] bArr3 = this.qLLw0g;
            length = (bArr3.length - digestSize) - 2;
            this.dUI84.doFinal(bArr3, length);
            byte[] bArr4 = this.qLLw0g;
            int length2 = bArr4.length - 2;
            int i13 = this.rjljd6i;
            bArr4[length2] = (byte) (i13 >>> 8);
            bArr4[bArr4.length - 1] = (byte) i13;
            i10 = 16;
        }
        int i14 = this.uTIfLNK0;
        int i15 = ((((digestSize + i14) * 8) + i10) + 4) - this.zPJpxWz;
        if (i15 > 0) {
            int i16 = i14 - ((i15 + 7) / 8);
            i11 = length - i16;
            System.arraycopy(this.q1ORKN, 0, this.qLLw0g, i11, i16);
            this.yxejkub = new byte[i16];
            i12 = 96;
        } else {
            i11 = length - i14;
            System.arraycopy(this.q1ORKN, 0, this.qLLw0g, i11, i14);
            this.yxejkub = new byte[this.uTIfLNK0];
            i12 = 64;
        }
        int i17 = i11 - 1;
        if (i17 > 0) {
            for (int i18 = i17; i18 != 0; i18--) {
                this.qLLw0g[i18] = -69;
            }
            byte[] bArr5 = this.qLLw0g;
            bArr5[i17] = (byte) (bArr5[i17] ^ 1);
            bArr5[0] = 11;
            bArr5[0] = (byte) (11 | i12);
        } else {
            byte[] bArr6 = this.qLLw0g;
            bArr6[0] = 10;
            bArr6[0] = (byte) (10 | i12);
        }
        org.bouncycastle.crypto.MY3jR mY3jR = this.oZ7qYn;
        byte[] bArr7 = this.qLLw0g;
        byte[] bArrProcessBlock = mY3jR.processBlock(bArr7, 0, bArr7.length);
        this.uYRSwDm = (i12 & 32) == 0;
        byte[] bArr8 = this.q1ORKN;
        byte[] bArr9 = this.yxejkub;
        System.arraycopy(bArr8, 0, bArr9, 0, bArr9.length);
        this.uTIfLNK0 = 0;
        eLbhX59K(this.q1ORKN);
        eLbhX59K(this.qLLw0g);
        return bArrProcessBlock;
    }

    public final void eLbhX59K(byte[] bArr) {
        for (int i10 = 0; i10 != bArr.length; i10++) {
            bArr[i10] = 0;
        }
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public boolean eszJ2B0a(byte[] bArr) {
        byte[] bArrProcessBlock;
        int i10;
        byte[] bArr2 = this.mTWLV;
        if (bArr2 == null) {
            try {
                bArrProcessBlock = this.oZ7qYn.processBlock(bArr, 0, bArr.length);
            } catch (Exception unused) {
                return false;
            }
        } else {
            if (!wt.MY3jR.eLbhX59K(bArr2, bArr)) {
                throw new IllegalStateException("updateWithRecoveredMessage called on different signature");
            }
            bArrProcessBlock = this.rJCQt16;
            this.mTWLV = null;
            this.rJCQt16 = null;
        }
        if (((bArrProcessBlock[0] & 192) ^ 64) != 0) {
            return osx7Pl0E(bArrProcessBlock);
        }
        if (((bArrProcessBlock[bArrProcessBlock.length - 1] & 15) ^ 12) != 0) {
            return osx7Pl0E(bArrProcessBlock);
        }
        if (((bArrProcessBlock[bArrProcessBlock.length - 1] & UByte.MAX_VALUE) ^ 188) == 0) {
            i10 = 1;
        } else {
            i10 = 2;
            int i11 = ((bArrProcessBlock[bArrProcessBlock.length - 2] & UByte.MAX_VALUE) << 8) | (bArrProcessBlock[bArrProcessBlock.length - 1] & UByte.MAX_VALUE);
            Integer numEszJ2B0a = SFMiYa.eszJ2B0a(this.dUI84);
            if (numEszJ2B0a == null) {
                throw new IllegalArgumentException("unrecognised hash in signature");
            }
            int iIntValue = numEszJ2B0a.intValue();
            if (i11 != iIntValue && (iIntValue != 15052 || i11 != 16588)) {
                throw new IllegalStateException("signer initialised with wrong digest for trailer " + i11);
            }
        }
        int i12 = 0;
        while (i12 != bArrProcessBlock.length && ((bArrProcessBlock[i12] & 15) ^ 10) != 0) {
            i12++;
        }
        int i13 = i12 + 1;
        int digestSize = this.dUI84.getDigestSize();
        byte[] bArr3 = new byte[digestSize];
        int length = (bArrProcessBlock.length - i10) - digestSize;
        int i14 = length - i13;
        if (i14 <= 0) {
            return osx7Pl0E(bArrProcessBlock);
        }
        if ((bArrProcessBlock[0] & 32) == 0) {
            this.uYRSwDm = true;
            if (this.uTIfLNK0 > i14) {
                return osx7Pl0E(bArrProcessBlock);
            }
            this.dUI84.reset();
            this.dUI84.update(bArrProcessBlock, i13, i14);
            this.dUI84.doFinal(bArr3, 0);
            boolean z10 = true;
            for (int i15 = 0; i15 != digestSize; i15++) {
                int i16 = length + i15;
                byte b10 = (byte) (bArrProcessBlock[i16] ^ bArr3[i15]);
                bArrProcessBlock[i16] = b10;
                if (b10 != 0) {
                    z10 = false;
                }
            }
            if (!z10) {
                return osx7Pl0E(bArrProcessBlock);
            }
            byte[] bArr4 = new byte[i14];
            this.yxejkub = bArr4;
            System.arraycopy(bArrProcessBlock, i13, bArr4, 0, bArr4.length);
        } else {
            this.uYRSwDm = false;
            this.dUI84.doFinal(bArr3, 0);
            boolean z11 = true;
            for (int i17 = 0; i17 != digestSize; i17++) {
                int i18 = length + i17;
                byte b11 = (byte) (bArrProcessBlock[i18] ^ bArr3[i17]);
                bArrProcessBlock[i18] = b11;
                if (b11 != 0) {
                    z11 = false;
                }
            }
            if (!z11) {
                return osx7Pl0E(bArrProcessBlock);
            }
            byte[] bArr5 = new byte[i14];
            this.yxejkub = bArr5;
            System.arraycopy(bArrProcessBlock, i13, bArr5, 0, bArr5.length);
        }
        if (this.uTIfLNK0 != 0 && !zDWsfFRp(this.q1ORKN, this.yxejkub)) {
            return osx7Pl0E(bArrProcessBlock);
        }
        eLbhX59K(this.q1ORKN);
        eLbhX59K(bArrProcessBlock);
        this.uTIfLNK0 = 0;
        return true;
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        FtRxP0tp ftRxP0tp = (FtRxP0tp) jqavh;
        this.oZ7qYn.init(z10, ftRxP0tp);
        int iBitLength = ftRxP0tp.zDWsfFRp().bitLength();
        this.zPJpxWz = iBitLength;
        byte[] bArr = new byte[(iBitLength + 7) / 8];
        this.qLLw0g = bArr;
        int i10 = this.rjljd6i;
        int length = bArr.length;
        if (i10 == 188) {
            this.q1ORKN = new byte[(length - this.dUI84.getDigestSize()) - 2];
        } else {
            this.q1ORKN = new byte[(length - this.dUI84.getDigestSize()) - 3];
        }
        ivfTYNl();
    }

    public void ivfTYNl() {
        this.dUI84.reset();
        this.uTIfLNK0 = 0;
        eLbhX59K(this.q1ORKN);
        byte[] bArr = this.yxejkub;
        if (bArr != null) {
            eLbhX59K(bArr);
        }
        this.yxejkub = null;
        this.uYRSwDm = false;
        if (this.mTWLV != null) {
            this.mTWLV = null;
            eLbhX59K(this.rJCQt16);
            this.rJCQt16 = null;
        }
    }

    public final boolean osx7Pl0E(byte[] bArr) {
        this.uTIfLNK0 = 0;
        eLbhX59K(this.q1ORKN);
        eLbhX59K(bArr);
        return false;
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void update(byte b10) {
        this.dUI84.update(b10);
        int i10 = this.uTIfLNK0;
        byte[] bArr = this.q1ORKN;
        if (i10 < bArr.length) {
            bArr[i10] = b10;
        }
        this.uTIfLNK0 = i10 + 1;
    }

    public final boolean zDWsfFRp(byte[] bArr, byte[] bArr2) {
        boolean z10;
        int i10 = this.uTIfLNK0;
        byte[] bArr3 = this.q1ORKN;
        if (i10 > bArr3.length) {
            z10 = bArr3.length <= bArr2.length;
            for (int i11 = 0; i11 != this.q1ORKN.length; i11++) {
                if (bArr[i11] != bArr2[i11]) {
                    z10 = false;
                }
            }
            return z10;
        }
        z10 = i10 == bArr2.length;
        for (int i12 = 0; i12 != bArr2.length; i12++) {
            if (bArr[i12] != bArr2[i12]) {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void update(byte[] bArr, int i10, int i11) {
        while (i11 > 0 && this.uTIfLNK0 < this.q1ORKN.length) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
        this.dUI84.update(bArr, i10, i11);
        this.uTIfLNK0 += i11;
    }
}
