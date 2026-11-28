package Gr;

/* JADX INFO: loaded from: classes5.dex */
public class ECK8f implements org.bouncycastle.crypto.BgOcqi, org.bouncycastle.crypto.YcaGN {
    public int aXYSYCVY;
    public int dUI84;
    public int[] eLbhX59K;
    public int eszJ2B0a;
    public byte[] ivfTYNl;
    public int oZ7qYn;
    public boolean osx7Pl0E;
    public int rjljd6i;
    public int[] zDWsfFRp;
    public static final int[] zPJpxWz = wt.SFMiYa.mTWLV(wt.AXWzg4r.dUI84("expand 16-byte kexpand 32-byte k"), 0, 8);
    public static final byte[] qLLw0g = wt.AXWzg4r.dUI84("expand 32-byte k");
    public static final byte[] q1ORKN = wt.AXWzg4r.dUI84("expand 16-byte k");

    public ECK8f() {
        this(20);
    }

    public static void yxejkub(int i10, int[] iArr, int[] iArr2) {
        if (iArr.length != 16) {
            throw new IllegalArgumentException();
        }
        if (iArr2.length != 16) {
            throw new IllegalArgumentException();
        }
        if (i10 % 2 != 0) {
            throw new IllegalArgumentException("Number of rounds must be even");
        }
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        char c10 = 3;
        int i14 = iArr[3];
        char c11 = 4;
        int i15 = iArr[4];
        char c12 = 5;
        int i16 = iArr[5];
        char c13 = 6;
        int i17 = iArr[6];
        int i18 = 7;
        int i19 = iArr[7];
        int i20 = iArr[8];
        int i21 = 9;
        int i22 = iArr[9];
        int i23 = iArr[10];
        int i24 = iArr[11];
        int i25 = iArr[12];
        int i26 = 13;
        int i27 = iArr[13];
        int i28 = iArr[14];
        int iELbhX59K = iArr[15];
        int iELbhX59K2 = i28;
        int iELbhX59K3 = i27;
        int iELbhX59K4 = i25;
        int iELbhX59K5 = i24;
        int iELbhX59K6 = i23;
        int i29 = i22;
        int i30 = i20;
        int i31 = i19;
        int i32 = i17;
        int iELbhX59K7 = i16;
        int i33 = i15;
        int i34 = i14;
        int i35 = i13;
        int i36 = i12;
        int iELbhX59K8 = i11;
        int i37 = i10;
        while (true) {
            char c14 = c10;
            if (i37 <= 0) {
                char c15 = c11;
                char c16 = c12;
                char c17 = c13;
                iArr2[0] = iELbhX59K8 + iArr[0];
                iArr2[1] = i36 + iArr[1];
                iArr2[2] = i35 + iArr[2];
                iArr2[c14] = i34 + iArr[c14];
                iArr2[c15] = i33 + iArr[c15];
                iArr2[c16] = iELbhX59K7 + iArr[c16];
                iArr2[c17] = i32 + iArr[c17];
                iArr2[7] = i31 + iArr[7];
                iArr2[8] = i30 + iArr[8];
                iArr2[9] = i29 + iArr[9];
                iArr2[10] = iELbhX59K6 + iArr[10];
                iArr2[11] = iELbhX59K5 + iArr[11];
                iArr2[12] = iELbhX59K4 + iArr[12];
                iArr2[13] = iELbhX59K3 + iArr[13];
                iArr2[14] = iELbhX59K2 + iArr[14];
                iArr2[15] = iELbhX59K + iArr[15];
                return;
            }
            int iELbhX59K9 = wt.HicDZW.eLbhX59K(iELbhX59K8 + iELbhX59K4, i18) ^ i33;
            int iELbhX59K10 = i30 ^ wt.HicDZW.eLbhX59K(iELbhX59K9 + iELbhX59K8, i21);
            char c18 = c11;
            int iELbhX59K11 = iELbhX59K4 ^ wt.HicDZW.eLbhX59K(iELbhX59K10 + iELbhX59K9, i26);
            char c19 = c12;
            char c20 = c13;
            int iELbhX59K12 = iELbhX59K8 ^ wt.HicDZW.eLbhX59K(iELbhX59K11 + iELbhX59K10, 18);
            int iELbhX59K13 = i29 ^ wt.HicDZW.eLbhX59K(iELbhX59K7 + i36, i18);
            int iELbhX59K14 = iELbhX59K3 ^ wt.HicDZW.eLbhX59K(iELbhX59K13 + iELbhX59K7, i21);
            int iELbhX59K15 = wt.HicDZW.eLbhX59K(iELbhX59K14 + iELbhX59K13, i26) ^ i36;
            int iELbhX59K16 = wt.HicDZW.eLbhX59K(iELbhX59K15 + iELbhX59K14, 18) ^ iELbhX59K7;
            int iELbhX59K17 = iELbhX59K2 ^ wt.HicDZW.eLbhX59K(iELbhX59K6 + i32, 7);
            int iELbhX59K18 = i35 ^ wt.HicDZW.eLbhX59K(iELbhX59K17 + iELbhX59K6, 9);
            int iELbhX59K19 = i32 ^ wt.HicDZW.eLbhX59K(iELbhX59K18 + iELbhX59K17, 13);
            int iELbhX59K20 = iELbhX59K6 ^ wt.HicDZW.eLbhX59K(iELbhX59K19 + iELbhX59K18, 18);
            int iELbhX59K21 = i34 ^ wt.HicDZW.eLbhX59K(iELbhX59K + iELbhX59K5, 7);
            int iELbhX59K22 = i31 ^ wt.HicDZW.eLbhX59K(iELbhX59K21 + iELbhX59K, 9);
            int iELbhX59K23 = iELbhX59K5 ^ wt.HicDZW.eLbhX59K(iELbhX59K22 + iELbhX59K21, 13);
            int iELbhX59K24 = iELbhX59K ^ wt.HicDZW.eLbhX59K(iELbhX59K23 + iELbhX59K22, 18);
            int iELbhX59K25 = iELbhX59K15 ^ wt.HicDZW.eLbhX59K(iELbhX59K12 + iELbhX59K21, 7);
            int iELbhX59K26 = wt.HicDZW.eLbhX59K(iELbhX59K25 + iELbhX59K12, 9) ^ iELbhX59K18;
            int iELbhX59K27 = iELbhX59K21 ^ wt.HicDZW.eLbhX59K(iELbhX59K26 + iELbhX59K25, 13);
            iELbhX59K8 = iELbhX59K12 ^ wt.HicDZW.eLbhX59K(iELbhX59K27 + iELbhX59K26, 18);
            int iELbhX59K28 = wt.HicDZW.eLbhX59K(iELbhX59K16 + iELbhX59K9, 7) ^ iELbhX59K19;
            int iELbhX59K29 = wt.HicDZW.eLbhX59K(iELbhX59K28 + iELbhX59K16, 9) ^ iELbhX59K22;
            int iELbhX59K30 = iELbhX59K9 ^ wt.HicDZW.eLbhX59K(iELbhX59K29 + iELbhX59K28, 13);
            iELbhX59K7 = iELbhX59K16 ^ wt.HicDZW.eLbhX59K(iELbhX59K30 + iELbhX59K29, 18);
            iELbhX59K5 = iELbhX59K23 ^ wt.HicDZW.eLbhX59K(iELbhX59K20 + iELbhX59K13, 7);
            int iELbhX59K31 = wt.HicDZW.eLbhX59K(iELbhX59K5 + iELbhX59K20, 9) ^ iELbhX59K10;
            int iELbhX59K32 = wt.HicDZW.eLbhX59K(iELbhX59K31 + iELbhX59K5, 13) ^ iELbhX59K13;
            iELbhX59K6 = iELbhX59K20 ^ wt.HicDZW.eLbhX59K(iELbhX59K32 + iELbhX59K31, 18);
            iELbhX59K4 = iELbhX59K11 ^ wt.HicDZW.eLbhX59K(iELbhX59K24 + iELbhX59K17, 7);
            iELbhX59K3 = iELbhX59K14 ^ wt.HicDZW.eLbhX59K(iELbhX59K4 + iELbhX59K24, 9);
            iELbhX59K2 = iELbhX59K17 ^ wt.HicDZW.eLbhX59K(iELbhX59K3 + iELbhX59K4, 13);
            iELbhX59K = iELbhX59K24 ^ wt.HicDZW.eLbhX59K(iELbhX59K2 + iELbhX59K3, 18);
            i37 -= 2;
            i30 = iELbhX59K31;
            i36 = iELbhX59K25;
            i32 = iELbhX59K28;
            i33 = iELbhX59K30;
            i31 = iELbhX59K29;
            i29 = iELbhX59K32;
            c10 = c14;
            c11 = c18;
            c12 = c19;
            c13 = c20;
            i18 = 7;
            i35 = iELbhX59K26;
            i34 = iELbhX59K27;
            i21 = 9;
            i26 = 13;
        }
    }

    public void aXYSYCVY(long j10) {
        int i10 = (int) (j10 >>> 32);
        int i11 = (int) j10;
        if (i10 > 0) {
            int[] iArr = this.eLbhX59K;
            iArr[9] = iArr[9] + i10;
        }
        int[] iArr2 = this.eLbhX59K;
        int i12 = iArr2[8];
        int i13 = i11 + i12;
        iArr2[8] = i13;
        if (i12 == 0 || i13 >= i12) {
            return;
        }
        iArr2[9] = iArr2[9] + 1;
    }

    public final boolean dUI84() {
        int i10 = this.dUI84 + 1;
        this.dUI84 = i10;
        if (i10 == 0) {
            int i11 = this.oZ7qYn + 1;
            this.oZ7qYn = i11;
            if (i11 == 0) {
                int i12 = this.rjljd6i + 1;
                this.rjljd6i = i12;
                if ((i12 & 32) != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public void eLbhX59K(byte[] bArr) {
        yxejkub(this.eszJ2B0a, this.eLbhX59K, this.zDWsfFRp);
        wt.SFMiYa.q1ORKN(this.zDWsfFRp, bArr, 0);
    }

    public void eszJ2B0a() {
        int[] iArr = this.eLbhX59K;
        int i10 = iArr[8] + 1;
        iArr[8] = i10;
        if (i10 == 0) {
            iArr[9] = iArr[9] + 1;
        }
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public String getAlgorithmName() {
        if (this.eszJ2B0a == 20) {
            return "Salsa20";
        }
        return "Salsa20/" + this.eszJ2B0a;
    }

    @Override // org.bouncycastle.crypto.YcaGN
    public long getPosition() {
        return (zDWsfFRp() * 64) + ((long) this.aXYSYCVY);
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (!(jqavh instanceof Or.Db8eU7XV)) {
            throw new IllegalArgumentException(getAlgorithmName() + " Init parameters must include an IV");
        }
        Or.Db8eU7XV db8eU7XV = (Or.Db8eU7XV) jqavh;
        byte[] bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
        if (bArrEszJ2B0a == null || bArrEszJ2B0a.length != osx7Pl0E()) {
            throw new IllegalArgumentException(getAlgorithmName() + " requires exactly " + osx7Pl0E() + " bytes of IV");
        }
        org.bouncycastle.crypto.JQAVH jqavhAXYSYCVY = db8eU7XV.aXYSYCVY();
        if (jqavhAXYSYCVY == null) {
            if (!this.osx7Pl0E) {
                throw new IllegalStateException(getAlgorithmName() + " KeyParameter can not be null for first initialisation");
            }
            mTWLV(null, bArrEszJ2B0a);
        } else {
            if (!(jqavhAXYSYCVY instanceof Or.VX4rr)) {
                throw new IllegalArgumentException(getAlgorithmName() + " Init parameters must contain a KeyParameter (or null for re-init)");
            }
            byte[] bArrAXYSYCVY = ((Or.VX4rr) jqavhAXYSYCVY).aXYSYCVY();
            mTWLV(bArrAXYSYCVY, bArrEszJ2B0a);
            org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), bArrAXYSYCVY.length * 8, jqavh, TPlO3.eszJ2B0a(z10)));
        }
        reset();
        this.osx7Pl0E = true;
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public byte ivfTYNl(byte b10) {
        if (dUI84()) {
            throw new org.bouncycastle.crypto.EY5bX("2^70 byte limit per IV; Change IV");
        }
        byte[] bArr = this.ivfTYNl;
        int i10 = this.aXYSYCVY;
        byte b11 = (byte) (b10 ^ bArr[i10]);
        int i11 = (i10 + 1) & 63;
        this.aXYSYCVY = i11;
        if (i11 == 0) {
            eszJ2B0a();
            eLbhX59K(this.ivfTYNl);
        }
        return b11;
    }

    public void mTWLV(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            if (bArr.length != 16 && bArr.length != 32) {
                throw new IllegalArgumentException(getAlgorithmName() + " requires 128 bit or 256 bit key");
            }
            int length = (bArr.length - 16) / 4;
            int[] iArr = this.eLbhX59K;
            int[] iArr2 = zPJpxWz;
            iArr[0] = iArr2[length];
            iArr[5] = iArr2[length + 1];
            iArr[10] = iArr2[length + 2];
            iArr[15] = iArr2[length + 3];
            wt.SFMiYa.yxejkub(bArr, 0, iArr, 1, 4);
            wt.SFMiYa.yxejkub(bArr, bArr.length - 16, this.eLbhX59K, 11, 4);
        }
        wt.SFMiYa.yxejkub(bArr2, 0, this.eLbhX59K, 6, 2);
    }

    public final boolean oZ7qYn(int i10) {
        int i11 = this.dUI84 + i10;
        this.dUI84 = i11;
        if (i11 < i10 && i11 >= 0) {
            int i12 = this.oZ7qYn + 1;
            this.oZ7qYn = i12;
            if (i12 == 0) {
                int i13 = this.rjljd6i + 1;
                this.rjljd6i = i13;
                if ((i13 & 32) != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public int osx7Pl0E() {
        return 8;
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (!this.osx7Pl0E) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        }
        if (i10 + i11 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i12 + i11 > bArr2.length) {
            throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
        }
        if (oZ7qYn(i11)) {
            throw new org.bouncycastle.crypto.EY5bX("2^70 byte limit per IV would be exceeded; Change IV");
        }
        for (int i13 = 0; i13 < i11; i13++) {
            byte[] bArr3 = this.ivfTYNl;
            int i14 = this.aXYSYCVY;
            bArr2[i13 + i12] = (byte) (bArr3[i14] ^ bArr[i13 + i10]);
            int i15 = (i14 + 1) & 63;
            this.aXYSYCVY = i15;
            if (i15 == 0) {
                eszJ2B0a();
                eLbhX59K(this.ivfTYNl);
            }
        }
        return i11;
    }

    public final void q1ORKN() {
        this.dUI84 = 0;
        this.oZ7qYn = 0;
        this.rjljd6i = 0;
    }

    public void qLLw0g() {
        int[] iArr = this.eLbhX59K;
        iArr[9] = 0;
        iArr[8] = 0;
    }

    @Override // org.bouncycastle.crypto.BgOcqi
    public void reset() {
        this.aXYSYCVY = 0;
        q1ORKN();
        qLLw0g();
        eLbhX59K(this.ivfTYNl);
    }

    @Override // org.bouncycastle.crypto.YcaGN
    public long rjljd6i(long j10) {
        reset();
        return skip(j10);
    }

    @Override // org.bouncycastle.crypto.YcaGN
    public long skip(long j10) {
        long j11;
        if (j10 >= 0) {
            if (j10 >= 64) {
                long j12 = j10 / 64;
                aXYSYCVY(j12);
                j11 = j10 - (j12 * 64);
            } else {
                j11 = j10;
            }
            int i10 = this.aXYSYCVY;
            int i11 = (((int) j11) + i10) & 63;
            this.aXYSYCVY = i11;
            if (i11 < i10) {
                eszJ2B0a();
            }
        } else {
            long j13 = -j10;
            if (j13 >= 64) {
                long j14 = j13 / 64;
                uYRSwDm(j14);
                j13 -= j14 * 64;
            }
            for (long j15 = 0; j15 < j13; j15++) {
                if (this.aXYSYCVY == 0) {
                    uTIfLNK0();
                }
                this.aXYSYCVY = (this.aXYSYCVY - 1) & 63;
            }
        }
        eLbhX59K(this.ivfTYNl);
        return j10;
    }

    public void uTIfLNK0() {
        int[] iArr = this.eLbhX59K;
        int i10 = iArr[8];
        if (i10 == 0 && iArr[9] == 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        int i11 = i10 - 1;
        iArr[8] = i11;
        if (i11 == -1) {
            iArr[9] = iArr[9] - 1;
        }
    }

    public void uYRSwDm(long j10) {
        int i10 = (int) (j10 >>> 32);
        int i11 = (int) j10;
        if (i10 != 0) {
            int[] iArr = this.eLbhX59K;
            int i12 = iArr[9];
            if ((((long) i12) & 4294967295L) < (((long) i10) & 4294967295L)) {
                throw new IllegalStateException("attempt to reduce counter past zero.");
            }
            iArr[9] = i12 - i10;
        }
        int[] iArr2 = this.eLbhX59K;
        int i13 = iArr2[8];
        if ((((long) i13) & 4294967295L) >= (4294967295L & ((long) i11))) {
            iArr2[8] = i13 - i11;
            return;
        }
        int i14 = iArr2[9];
        if (i14 == 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        iArr2[9] = i14 - 1;
        iArr2[8] = i13 - i11;
    }

    public long zDWsfFRp() {
        int[] iArr = this.eLbhX59K;
        return (((long) iArr[9]) << 32) | (((long) iArr[8]) & 4294967295L);
    }

    public void zPJpxWz(int i10, int[] iArr, int i11) {
        int i12 = (i10 - 16) / 4;
        int[] iArr2 = zPJpxWz;
        iArr[i11] = iArr2[i12];
        iArr[i11 + 1] = iArr2[i12 + 1];
        iArr[i11 + 2] = iArr2[i12 + 2];
        iArr[i11 + 3] = iArr2[i12 + 3];
    }

    public ECK8f(int i10) {
        this.aXYSYCVY = 0;
        this.eLbhX59K = new int[16];
        this.zDWsfFRp = new int[16];
        this.ivfTYNl = new byte[64];
        this.osx7Pl0E = false;
        if (i10 <= 0 || (i10 & 1) != 0) {
            throw new IllegalArgumentException("'rounds' must be a positive, even number");
        }
        this.eszJ2B0a = i10;
    }
}
