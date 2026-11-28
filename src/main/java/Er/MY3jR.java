package Er;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements org.bouncycastle.crypto.IMpOqqn {
    public int aXYSYCVY;
    public int dUI84;
    public byte[] eLbhX59K;
    public int eszJ2B0a;
    public byte[] ivfTYNl;
    public long jAM6dcNA;
    public long[] mTWLV;
    public final org.bouncycastle.crypto.SFMiYa n84TFkA9;
    public int oZ7qYn;
    public int osx7Pl0E;
    public long oyaOvpOs;
    public boolean q1ORKN;
    public int qLLw0g;
    public long rJCQt16;
    public long rjljd6i;
    public long rtsRj;
    public byte[] uTIfLNK0;
    public int uYRSwDm;
    public long[] yxejkub;
    public byte[] zDWsfFRp;
    public int zPJpxWz;
    public static final long[] bsO5Vo = {7640891576956012808L, -4942790177534073029L, 4354685564936845355L, -6534734903238641935L, 5840696475078001361L, -7276294671716946913L, 2270897969802886507L, 6620516959819538809L};
    public static final byte[][] sMxPLer = {new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}, new byte[]{14, 10, 4, 8, 9, 15, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3}, new byte[]{11, 8, 12, 0, 5, 2, 15, 13, 10, 14, 3, 6, 7, 1, 9, 4}, new byte[]{7, 9, 3, 1, 13, 12, 11, 14, 2, 6, 5, 10, 4, 0, 15, 8}, new byte[]{9, 0, 5, 7, 2, 4, 10, 15, 14, 1, 11, 12, 6, 8, 3, 13}, new byte[]{2, 12, 6, 10, 0, 11, 8, 3, 4, 13, 7, 5, 15, 14, 1, 9}, new byte[]{12, 5, 1, 15, 14, 13, 4, 10, 0, 7, 6, 3, 9, 2, 8, 11}, new byte[]{13, 11, 7, 14, 12, 1, 3, 9, 5, 0, 15, 4, 8, 6, 2, 10}, new byte[]{6, 15, 14, 9, 11, 3, 0, 8, 12, 2, 13, 7, 1, 4, 10, 5}, new byte[]{10, 2, 8, 4, 7, 6, 1, 5, 15, 11, 9, 14, 3, 12, 13, 0}, new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}, new byte[]{14, 10, 4, 8, 9, 15, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3}};
    public static int c1pvtY = 12;

    public MY3jR(int i10) {
        this(i10, org.bouncycastle.crypto.SFMiYa.ANY);
    }

    private void zDWsfFRp() {
        if (this.mTWLV == null) {
            long[] jArr = {jArr[0] ^ ((long) ((this.eszJ2B0a | (this.aXYSYCVY << 8)) | (((this.osx7Pl0E << 16) | (this.dUI84 << 24)) | (this.oZ7qYn << 32)))), jArr[1] ^ this.rjljd6i, jArr[2] ^ ((long) (this.zPJpxWz | (this.qLLw0g << 8))), jArr[3], j, jArr[5], 0, 0};
            this.mTWLV = jArr;
            long[] jArr2 = bsO5Vo;
            long j10 = jArr2[4];
            byte[] bArr = this.eLbhX59K;
            if (bArr != null) {
                jArr[4] = j10 ^ wt.SFMiYa.rJCQt16(bArr, 0);
                long[] jArr3 = this.mTWLV;
                jArr3[5] = jArr3[5] ^ wt.SFMiYa.rJCQt16(this.eLbhX59K, 8);
            }
            long[] jArr4 = this.mTWLV;
            long j11 = jArr2[6];
            jArr4[6] = j11;
            jArr4[7] = jArr2[7];
            byte[] bArr2 = this.zDWsfFRp;
            if (bArr2 != null) {
                jArr4[6] = wt.SFMiYa.rJCQt16(bArr2, 0) ^ j11;
                long[] jArr5 = this.mTWLV;
                jArr5[7] = jArr5[7] ^ wt.SFMiYa.rJCQt16(this.zDWsfFRp, 8);
            }
        }
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        if (i10 > bArr.length - this.eszJ2B0a) {
            throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
        }
        this.rtsRj = -1L;
        if (this.q1ORKN) {
            this.oyaOvpOs = -1L;
        }
        long j10 = this.rJCQt16;
        int i11 = this.uYRSwDm;
        long j11 = j10 + ((long) i11);
        this.rJCQt16 = j11;
        if (i11 > 0 && j11 == 0) {
            this.jAM6dcNA++;
        }
        eLbhX59K(this.uTIfLNK0, 0);
        wt.MY3jR.mK94T(this.uTIfLNK0, (byte) 0);
        wt.MY3jR.jdF33N(this.yxejkub, 0L);
        int i12 = this.eszJ2B0a;
        int i13 = i12 >>> 3;
        int i14 = i12 & 7;
        wt.SFMiYa.eImdmIyv(this.mTWLV, 0, i13, bArr, i10);
        if (i14 > 0) {
            byte[] bArr2 = new byte[8];
            wt.SFMiYa.c1pvtY(this.mTWLV[i13], bArr2, 0);
            System.arraycopy(bArr2, 0, bArr, (i10 + this.eszJ2B0a) - i14, i14);
        }
        wt.MY3jR.jdF33N(this.mTWLV, 0L);
        reset();
        return this.eszJ2B0a;
    }

    public final void eLbhX59K(byte[] bArr, int i10) {
        ivfTYNl();
        long[] jArr = new long[16];
        wt.SFMiYa.jAM6dcNA(bArr, i10, jArr);
        int i11 = 0;
        for (int i12 = 0; i12 < c1pvtY; i12++) {
            byte[][] bArr2 = sMxPLer;
            byte[] bArr3 = bArr2[i12];
            eszJ2B0a(jArr[bArr3[0]], jArr[bArr3[1]], 0, 4, 8, 12);
            byte[] bArr4 = bArr2[i12];
            eszJ2B0a(jArr[bArr4[2]], jArr[bArr4[3]], 1, 5, 9, 13);
            byte[] bArr5 = bArr2[i12];
            eszJ2B0a(jArr[bArr5[4]], jArr[bArr5[5]], 2, 6, 10, 14);
            byte[] bArr6 = bArr2[i12];
            eszJ2B0a(jArr[bArr6[6]], jArr[bArr6[7]], 3, 7, 11, 15);
            byte[] bArr7 = bArr2[i12];
            eszJ2B0a(jArr[bArr7[8]], jArr[bArr7[9]], 0, 5, 10, 15);
            byte[] bArr8 = bArr2[i12];
            eszJ2B0a(jArr[bArr8[10]], jArr[bArr8[11]], 1, 6, 11, 12);
            byte[] bArr9 = bArr2[i12];
            eszJ2B0a(jArr[bArr9[12]], jArr[bArr9[13]], 2, 7, 8, 13);
            byte[] bArr10 = bArr2[i12];
            eszJ2B0a(jArr[bArr10[14]], jArr[bArr10[15]], 3, 4, 9, 14);
        }
        while (true) {
            long[] jArr2 = this.mTWLV;
            if (i11 >= jArr2.length) {
                return;
            }
            long j10 = jArr2[i11];
            long[] jArr3 = this.yxejkub;
            jArr2[i11] = (j10 ^ jArr3[i11]) ^ jArr3[i11 + 8];
            i11++;
        }
    }

    public final void eszJ2B0a(long j10, long j11, int i10, int i11, int i12, int i13) {
        long[] jArr = this.yxejkub;
        long j12 = jArr[i10] + jArr[i11] + j10;
        jArr[i10] = j12;
        jArr[i13] = wt.JQAVH.eLbhX59K(jArr[i13] ^ j12, 32);
        long[] jArr2 = this.yxejkub;
        long j13 = jArr2[i12] + jArr2[i13];
        jArr2[i12] = j13;
        jArr2[i11] = wt.JQAVH.eLbhX59K(j13 ^ jArr2[i11], 24);
        long[] jArr3 = this.yxejkub;
        long j14 = jArr3[i10] + jArr3[i11] + j11;
        jArr3[i10] = j14;
        jArr3[i13] = wt.JQAVH.eLbhX59K(jArr3[i13] ^ j14, 16);
        long[] jArr4 = this.yxejkub;
        long j15 = jArr4[i12] + jArr4[i13];
        jArr4[i12] = j15;
        jArr4[i11] = wt.JQAVH.eLbhX59K(j15 ^ jArr4[i11], 63);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "BLAKE2b";
    }

    @Override // org.bouncycastle.crypto.IMpOqqn
    public int getByteLength() {
        return 128;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return this.eszJ2B0a;
    }

    public final void ivfTYNl() {
        long[] jArr = this.mTWLV;
        System.arraycopy(jArr, 0, this.yxejkub, 0, jArr.length);
        long[] jArr2 = bsO5Vo;
        System.arraycopy(jArr2, 0, this.yxejkub, this.mTWLV.length, 4);
        long[] jArr3 = this.yxejkub;
        jArr3[12] = this.rJCQt16 ^ jArr2[4];
        jArr3[13] = this.jAM6dcNA ^ jArr2[5];
        jArr3[14] = this.rtsRj ^ jArr2[6];
        jArr3[15] = this.oyaOvpOs ^ jArr2[7];
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void reset() {
        this.uYRSwDm = 0;
        this.rtsRj = 0L;
        this.oyaOvpOs = 0L;
        this.rJCQt16 = 0L;
        this.jAM6dcNA = 0L;
        this.q1ORKN = false;
        this.mTWLV = null;
        wt.MY3jR.mK94T(this.uTIfLNK0, (byte) 0);
        byte[] bArr = this.ivfTYNl;
        if (bArr != null) {
            System.arraycopy(bArr, 0, this.uTIfLNK0, 0, bArr.length);
            this.uYRSwDm = 128;
        }
        zDWsfFRp();
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte b10) {
        int i10 = this.uYRSwDm;
        if (128 - i10 != 0) {
            this.uTIfLNK0[i10] = b10;
            this.uYRSwDm = i10 + 1;
            return;
        }
        long j10 = this.rJCQt16 + 128;
        this.rJCQt16 = j10;
        if (j10 == 0) {
            this.jAM6dcNA++;
        }
        eLbhX59K(this.uTIfLNK0, 0);
        wt.MY3jR.mK94T(this.uTIfLNK0, (byte) 0);
        this.uTIfLNK0[0] = b10;
        this.uYRSwDm = 1;
    }

    public MY3jR(int i10, org.bouncycastle.crypto.SFMiYa sFMiYa) {
        this.eszJ2B0a = 64;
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
        this.yxejkub = new long[16];
        this.mTWLV = null;
        this.rJCQt16 = 0L;
        this.jAM6dcNA = 0L;
        this.rtsRj = 0L;
        this.oyaOvpOs = 0L;
        this.n84TFkA9 = sFMiYa;
        if (i10 < 8 || i10 > 512 || i10 % 8 != 0) {
            throw new IllegalArgumentException("BLAKE2b digest bit length must be a multiple of 8 and not greater than 512");
        }
        this.uTIfLNK0 = new byte[128];
        this.aXYSYCVY = 0;
        this.eszJ2B0a = i10 / 8;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(UjGBKKw.eszJ2B0a(this, i10, sFMiYa));
        zDWsfFRp();
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte[] bArr, int i10, int i11) {
        int i12;
        if (bArr == null || i11 == 0) {
            return;
        }
        int i13 = this.uYRSwDm;
        if (i13 != 0) {
            i12 = 128 - i13;
            if (i12 < i11) {
                System.arraycopy(bArr, i10, this.uTIfLNK0, i13, i12);
                long j10 = this.rJCQt16 + 128;
                this.rJCQt16 = j10;
                if (j10 == 0) {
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
        int i14 = i11 + i10;
        int i15 = i14 - 128;
        int i16 = i10 + i12;
        while (i16 < i15) {
            long j11 = this.rJCQt16 + 128;
            this.rJCQt16 = j11;
            if (j11 == 0) {
                this.jAM6dcNA++;
            }
            eLbhX59K(bArr, i16);
            i16 += 128;
        }
        i11 = i14 - i16;
        System.arraycopy(bArr, i16, this.uTIfLNK0, 0, i11);
        this.uYRSwDm += i11;
    }

    public MY3jR(MY3jR mY3jR) {
        this.eszJ2B0a = 64;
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
        this.yxejkub = new long[16];
        this.mTWLV = null;
        this.rJCQt16 = 0L;
        this.jAM6dcNA = 0L;
        this.rtsRj = 0L;
        this.oyaOvpOs = 0L;
        this.uYRSwDm = mY3jR.uYRSwDm;
        this.uTIfLNK0 = wt.MY3jR.oZ7qYn(mY3jR.uTIfLNK0);
        this.aXYSYCVY = mY3jR.aXYSYCVY;
        this.ivfTYNl = wt.MY3jR.oZ7qYn(mY3jR.ivfTYNl);
        this.eszJ2B0a = mY3jR.eszJ2B0a;
        this.mTWLV = wt.MY3jR.q1ORKN(mY3jR.mTWLV);
        this.zDWsfFRp = wt.MY3jR.oZ7qYn(mY3jR.zDWsfFRp);
        this.eLbhX59K = wt.MY3jR.oZ7qYn(mY3jR.eLbhX59K);
        this.rJCQt16 = mY3jR.rJCQt16;
        this.jAM6dcNA = mY3jR.jAM6dcNA;
        this.rtsRj = mY3jR.rtsRj;
        this.n84TFkA9 = mY3jR.n84TFkA9;
    }
}
