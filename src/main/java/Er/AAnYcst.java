package Er;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements org.bouncycastle.crypto.IMpOqqn {
    public static final int[] bsO5Vo = {1779033703, -1150833019, 1013904242, -1521486534, 1359893119, -1694144372, 528734635, 1541459225};
    public static final byte[][] sMxPLer = {new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}, new byte[]{14, 10, 4, 8, 9, 15, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3}, new byte[]{11, 8, 12, 0, 5, 2, 15, 13, 10, 14, 3, 6, 7, 1, 9, 4}, new byte[]{7, 9, 3, 1, 13, 12, 11, 14, 2, 6, 5, 10, 4, 0, 15, 8}, new byte[]{9, 0, 5, 7, 2, 4, 10, 15, 14, 1, 11, 12, 6, 8, 3, 13}, new byte[]{2, 12, 6, 10, 0, 11, 8, 3, 4, 13, 7, 5, 15, 14, 1, 9}, new byte[]{12, 5, 1, 15, 14, 13, 4, 10, 0, 7, 6, 3, 9, 2, 8, 11}, new byte[]{13, 11, 7, 14, 12, 1, 3, 9, 5, 0, 15, 4, 8, 6, 2, 10}, new byte[]{6, 15, 14, 9, 11, 3, 0, 8, 12, 2, 13, 7, 1, 4, 10, 5}, new byte[]{10, 2, 8, 4, 7, 6, 1, 5, 15, 11, 9, 14, 3, 12, 13, 0}};
    public int aXYSYCVY;
    public int dUI84;
    public byte[] eLbhX59K;
    public int eszJ2B0a;
    public byte[] ivfTYNl;
    public int jAM6dcNA;
    public int[] mTWLV;
    public final org.bouncycastle.crypto.SFMiYa n84TFkA9;
    public int oZ7qYn;
    public int osx7Pl0E;
    public int oyaOvpOs;
    public boolean q1ORKN;
    public int qLLw0g;
    public int rJCQt16;
    public long rjljd6i;
    public int rtsRj;
    public byte[] uTIfLNK0;
    public int uYRSwDm;
    public int[] yxejkub;
    public byte[] zDWsfFRp;
    public int zPJpxWz;

    public AAnYcst(int i10) {
        this(i10, org.bouncycastle.crypto.SFMiYa.ANY);
    }

    private void eLbhX59K(byte[] bArr, int i10) {
        ivfTYNl();
        int[] iArr = new int[16];
        wt.SFMiYa.uYRSwDm(bArr, i10, iArr);
        int i11 = 0;
        for (int i12 = 0; i12 < 10; i12++) {
            byte[][] bArr2 = sMxPLer;
            byte[] bArr3 = bArr2[i12];
            eszJ2B0a(iArr[bArr3[0]], iArr[bArr3[1]], 0, 4, 8, 12);
            byte[] bArr4 = bArr2[i12];
            eszJ2B0a(iArr[bArr4[2]], iArr[bArr4[3]], 1, 5, 9, 13);
            byte[] bArr5 = bArr2[i12];
            eszJ2B0a(iArr[bArr5[4]], iArr[bArr5[5]], 2, 6, 10, 14);
            byte[] bArr6 = bArr2[i12];
            eszJ2B0a(iArr[bArr6[6]], iArr[bArr6[7]], 3, 7, 11, 15);
            byte[] bArr7 = bArr2[i12];
            eszJ2B0a(iArr[bArr7[8]], iArr[bArr7[9]], 0, 5, 10, 15);
            byte[] bArr8 = bArr2[i12];
            eszJ2B0a(iArr[bArr8[10]], iArr[bArr8[11]], 1, 6, 11, 12);
            byte[] bArr9 = bArr2[i12];
            eszJ2B0a(iArr[bArr9[12]], iArr[bArr9[13]], 2, 7, 8, 13);
            byte[] bArr10 = bArr2[i12];
            eszJ2B0a(iArr[bArr10[14]], iArr[bArr10[15]], 3, 4, 9, 14);
        }
        while (true) {
            int[] iArr2 = this.mTWLV;
            if (i11 >= iArr2.length) {
                return;
            }
            int i13 = iArr2[i11];
            int[] iArr3 = this.yxejkub;
            iArr2[i11] = (i13 ^ iArr3[i11]) ^ iArr3[i11 + 8];
            i11++;
        }
    }

    private void ivfTYNl() {
        int[] iArr = this.mTWLV;
        System.arraycopy(iArr, 0, this.yxejkub, 0, iArr.length);
        int[] iArr2 = bsO5Vo;
        System.arraycopy(iArr2, 0, this.yxejkub, this.mTWLV.length, 4);
        int[] iArr3 = this.yxejkub;
        iArr3[12] = this.rJCQt16 ^ iArr2[4];
        iArr3[13] = this.jAM6dcNA ^ iArr2[5];
        iArr3[14] = this.rtsRj ^ iArr2[6];
        iArr3[15] = iArr2[7] ^ this.oyaOvpOs;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        if (i10 > bArr.length - this.eszJ2B0a) {
            throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
        }
        this.rtsRj = -1;
        if (this.q1ORKN) {
            this.oyaOvpOs = -1;
        }
        int i11 = this.rJCQt16;
        int i12 = this.uYRSwDm;
        int i13 = i11 + i12;
        this.rJCQt16 = i13;
        if (i13 < 0 && i12 > (-i13)) {
            this.jAM6dcNA++;
        }
        eLbhX59K(this.uTIfLNK0, 0);
        wt.MY3jR.mK94T(this.uTIfLNK0, (byte) 0);
        wt.MY3jR.wtGiK9b(this.yxejkub, 0);
        int i14 = this.eszJ2B0a;
        int i15 = i14 >>> 2;
        int i16 = i14 & 3;
        wt.SFMiYa.qLLw0g(this.mTWLV, 0, i15, bArr, i10);
        if (i16 > 0) {
            byte[] bArr2 = new byte[4];
            wt.SFMiYa.zPJpxWz(this.mTWLV[i15], bArr2, 0);
            System.arraycopy(bArr2, 0, bArr, (i10 + this.eszJ2B0a) - i16, i16);
        }
        wt.MY3jR.wtGiK9b(this.mTWLV, 0);
        reset();
        return this.eszJ2B0a;
    }

    public final void eszJ2B0a(int i10, int i11, int i12, int i13, int i14, int i15) {
        int[] iArr = this.yxejkub;
        int i16 = iArr[i12] + iArr[i13] + i10;
        iArr[i12] = i16;
        iArr[i15] = wt.HicDZW.zDWsfFRp(iArr[i15] ^ i16, 16);
        int[] iArr2 = this.yxejkub;
        int i17 = iArr2[i14] + iArr2[i15];
        iArr2[i14] = i17;
        iArr2[i13] = wt.HicDZW.zDWsfFRp(i17 ^ iArr2[i13], 12);
        int[] iArr3 = this.yxejkub;
        int i18 = iArr3[i12] + iArr3[i13] + i11;
        iArr3[i12] = i18;
        iArr3[i15] = wt.HicDZW.zDWsfFRp(iArr3[i15] ^ i18, 8);
        int[] iArr4 = this.yxejkub;
        int i19 = iArr4[i14] + iArr4[i15];
        iArr4[i14] = i19;
        iArr4[i13] = wt.HicDZW.zDWsfFRp(i19 ^ iArr4[i13], 7);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "BLAKE2s";
    }

    @Override // org.bouncycastle.crypto.IMpOqqn
    public int getByteLength() {
        return 64;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return this.eszJ2B0a;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void reset() {
        this.uYRSwDm = 0;
        this.rtsRj = 0;
        this.oyaOvpOs = 0;
        this.rJCQt16 = 0;
        this.jAM6dcNA = 0;
        this.q1ORKN = false;
        this.mTWLV = null;
        wt.MY3jR.mK94T(this.uTIfLNK0, (byte) 0);
        byte[] bArr = this.ivfTYNl;
        if (bArr != null) {
            System.arraycopy(bArr, 0, this.uTIfLNK0, 0, bArr.length);
            this.uYRSwDm = 64;
        }
        zDWsfFRp(this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte b10) {
        int i10 = this.uYRSwDm;
        if (64 - i10 != 0) {
            this.uTIfLNK0[i10] = b10;
            this.uYRSwDm = i10 + 1;
            return;
        }
        int i11 = this.rJCQt16 + 64;
        this.rJCQt16 = i11;
        if (i11 == 0) {
            this.jAM6dcNA++;
        }
        eLbhX59K(this.uTIfLNK0, 0);
        wt.MY3jR.mK94T(this.uTIfLNK0, (byte) 0);
        this.uTIfLNK0[0] = b10;
        this.uYRSwDm = 1;
    }

    public final void zDWsfFRp(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.uTIfLNK0 = new byte[64];
        if (bArr3 != null && bArr3.length > 0) {
            int length = bArr3.length;
            this.aXYSYCVY = length;
            if (length > 32) {
                throw new IllegalArgumentException("Keys > 32 bytes are not supported");
            }
            byte[] bArr4 = new byte[length];
            this.ivfTYNl = bArr4;
            System.arraycopy(bArr3, 0, bArr4, 0, length);
            System.arraycopy(bArr3, 0, this.uTIfLNK0, 0, this.aXYSYCVY);
            this.uYRSwDm = 64;
        }
        if (this.mTWLV == null) {
            this.mTWLV = new int[]{iArr[0] ^ ((this.eszJ2B0a | (this.aXYSYCVY << 8)) | ((this.osx7Pl0E << 16) | (this.dUI84 << 24))), iArr[1] ^ this.oZ7qYn, ((int) j) ^ iArr[2], ((i | (this.zPJpxWz << 16)) | (this.qLLw0g << 24)) ^ i, iArr[4], iArr[5], 0, 0};
            int[] iArr = bsO5Vo;
            long j10 = this.rjljd6i;
            int i10 = (int) (j10 >> 32);
            int i11 = iArr[3];
            if (bArr != null) {
                if (bArr.length != 8) {
                    throw new IllegalArgumentException("Salt length must be exactly 8 bytes");
                }
                byte[] bArr5 = new byte[8];
                this.eLbhX59K = bArr5;
                System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
                int[] iArr2 = this.mTWLV;
                iArr2[4] = iArr2[4] ^ wt.SFMiYa.uTIfLNK0(bArr, 0);
                int[] iArr3 = this.mTWLV;
                iArr3[5] = wt.SFMiYa.uTIfLNK0(bArr, 4) ^ iArr3[5];
            }
            int[] iArr4 = this.mTWLV;
            iArr4[6] = iArr[6];
            iArr4[7] = iArr[7];
            if (bArr2 != null) {
                if (bArr2.length != 8) {
                    throw new IllegalArgumentException("Personalization length must be exactly 8 bytes");
                }
                byte[] bArr6 = new byte[8];
                this.zDWsfFRp = bArr6;
                System.arraycopy(bArr2, 0, bArr6, 0, bArr2.length);
                int[] iArr5 = this.mTWLV;
                iArr5[6] = iArr5[6] ^ wt.SFMiYa.uTIfLNK0(bArr2, 0);
                int[] iArr6 = this.mTWLV;
                iArr6[7] = wt.SFMiYa.uTIfLNK0(bArr2, 4) ^ iArr6[7];
            }
        }
    }

    public AAnYcst(int i10, org.bouncycastle.crypto.SFMiYa sFMiYa) {
        this.eszJ2B0a = 32;
        this.aXYSYCVY = 0;
        this.eLbhX59K = null;
        this.zDWsfFRp = null;
        this.ivfTYNl = null;
        this.osx7Pl0E = 1;
        this.dUI84 = 1;
        this.oZ7qYn = 0;
        this.rjljd6i = 0L;
        this.zPJpxWz = 0;
        this.qLLw0g = 0;
        this.q1ORKN = false;
        this.uTIfLNK0 = null;
        this.uYRSwDm = 0;
        this.yxejkub = new int[16];
        this.mTWLV = null;
        this.rJCQt16 = 0;
        this.jAM6dcNA = 0;
        this.rtsRj = 0;
        this.oyaOvpOs = 0;
        if (i10 < 8 || i10 > 256 || i10 % 8 != 0) {
            throw new IllegalArgumentException("BLAKE2s digest bit length must be a multiple of 8 and not greater than 256");
        }
        this.eszJ2B0a = i10 / 8;
        this.n84TFkA9 = sFMiYa;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(UjGBKKw.eszJ2B0a(this, i10, sFMiYa));
        zDWsfFRp(null, null, null);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte[] bArr, int i10, int i11) {
        int i12;
        if (bArr == null || i11 == 0) {
            return;
        }
        int i13 = this.uYRSwDm;
        if (i13 != 0) {
            i12 = 64 - i13;
            if (i12 < i11) {
                System.arraycopy(bArr, i10, this.uTIfLNK0, i13, i12);
                int i14 = this.rJCQt16 + 64;
                this.rJCQt16 = i14;
                if (i14 == 0) {
                    this.jAM6dcNA++;
                }
                eLbhX59K(this.uTIfLNK0, 0);
                this.uYRSwDm = 0;
                wt.MY3jR.mK94T(this.uTIfLNK0, (byte) 0);
            } else {
                System.arraycopy(bArr, i10, this.uTIfLNK0, i13, i11);
            }
            this.uYRSwDm += i11;
        }
        i12 = 0;
        int i15 = i11 + i10;
        int i16 = i15 - 64;
        int i17 = i10 + i12;
        while (i17 < i16) {
            int i18 = this.rJCQt16 + 64;
            this.rJCQt16 = i18;
            if (i18 == 0) {
                this.jAM6dcNA++;
            }
            eLbhX59K(bArr, i17);
            i17 += 64;
        }
        i11 = i15 - i17;
        System.arraycopy(bArr, i17, this.uTIfLNK0, 0, i11);
        this.uYRSwDm += i11;
    }

    public AAnYcst(AAnYcst aAnYcst) {
        this.eszJ2B0a = 32;
        this.aXYSYCVY = 0;
        this.eLbhX59K = null;
        this.zDWsfFRp = null;
        this.ivfTYNl = null;
        this.osx7Pl0E = 1;
        this.dUI84 = 1;
        this.oZ7qYn = 0;
        this.rjljd6i = 0L;
        this.zPJpxWz = 0;
        this.qLLw0g = 0;
        this.q1ORKN = false;
        this.uTIfLNK0 = null;
        this.uYRSwDm = 0;
        this.yxejkub = new int[16];
        this.mTWLV = null;
        this.rJCQt16 = 0;
        this.jAM6dcNA = 0;
        this.rtsRj = 0;
        this.oyaOvpOs = 0;
        this.uYRSwDm = aAnYcst.uYRSwDm;
        this.uTIfLNK0 = wt.MY3jR.oZ7qYn(aAnYcst.uTIfLNK0);
        this.aXYSYCVY = aAnYcst.aXYSYCVY;
        this.ivfTYNl = wt.MY3jR.oZ7qYn(aAnYcst.ivfTYNl);
        this.eszJ2B0a = aAnYcst.eszJ2B0a;
        this.yxejkub = wt.MY3jR.qLLw0g(aAnYcst.yxejkub);
        this.mTWLV = wt.MY3jR.qLLw0g(aAnYcst.mTWLV);
        this.rJCQt16 = aAnYcst.rJCQt16;
        this.jAM6dcNA = aAnYcst.jAM6dcNA;
        this.rtsRj = aAnYcst.rtsRj;
        this.eLbhX59K = wt.MY3jR.oZ7qYn(aAnYcst.eLbhX59K);
        this.zDWsfFRp = wt.MY3jR.oZ7qYn(aAnYcst.zDWsfFRp);
        this.osx7Pl0E = aAnYcst.osx7Pl0E;
        this.dUI84 = aAnYcst.dUI84;
        this.oZ7qYn = aAnYcst.oZ7qYn;
        this.rjljd6i = aAnYcst.rjljd6i;
        this.zPJpxWz = aAnYcst.zPJpxWz;
        this.qLLw0g = aAnYcst.qLLw0g;
        this.n84TFkA9 = aAnYcst.n84TFkA9;
    }
}
