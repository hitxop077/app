package Gr;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ZQB7k implements org.bouncycastle.crypto.N1vNRFSd {
    public int[] aXYSYCVY;
    public boolean eszJ2B0a;

    public ZQB7k() {
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), 256));
    }

    private org.bouncycastle.crypto.SFMiYa oZ7qYn() {
        if (this.aXYSYCVY == null) {
            return org.bouncycastle.crypto.SFMiYa.ANY;
        }
        return this.eszJ2B0a ? org.bouncycastle.crypto.SFMiYa.ENCRYPTION : org.bouncycastle.crypto.SFMiYa.DECRYPTION;
    }

    public static int oyaOvpOs(int i10, int i11) {
        return (i10 << (-i11)) | (i10 >>> i11);
    }

    public static int rtsRj(int i10, int i11) {
        return (i10 >>> (-i11)) | (i10 << i11);
    }

    public final void bsO5Vo(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = (~i10) ^ i11;
        int i15 = (i10 | i14) ^ i12;
        int i16 = i13 ^ i15;
        iArr[2] = i16;
        int i17 = i11 ^ (i13 | i14);
        int i18 = i16 ^ i14;
        int i19 = (i15 & i17) ^ i18;
        iArr[3] = i19;
        int i20 = i17 ^ i15;
        iArr[1] = i19 ^ i20;
        iArr[0] = i15 ^ (i20 & i18);
    }

    public final void c1pvtY(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = i10 ^ i11;
        int i15 = i10 & i12;
        int i16 = i10 | i13;
        int i17 = i12 ^ i13;
        int i18 = i15 | (i14 & i16);
        int i19 = i17 ^ i18;
        iArr[2] = i19;
        int i20 = (i16 ^ i11) ^ i18;
        int i21 = i14 ^ (i17 & i20);
        iArr[0] = i21;
        int i22 = i21 & i19;
        iArr[1] = i20 ^ i22;
        iArr[3] = (i11 | i13) ^ (i17 ^ i22);
    }

    public abstract void dUI84(byte[] bArr, int i10, byte[] bArr2, int i11);

    public final void eImdmIyv(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = i10 ^ i13;
        int i15 = i12 ^ (i13 & i14);
        int i16 = i11 | i15;
        iArr[3] = i14 ^ i16;
        int i17 = ~i11;
        int i18 = (i14 | i17) ^ i15;
        iArr[0] = i18;
        int i19 = i17 ^ i14;
        int i20 = (i16 & i19) ^ (i18 & i10);
        iArr[2] = i20;
        iArr[1] = (i10 ^ i15) ^ (i19 & i20);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public final int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (this.aXYSYCVY == null) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        }
        if (i10 + 16 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i11 + 16 > bArr2.length) {
            throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
        }
        if (this.eszJ2B0a) {
            dUI84(bArr, i10, bArr2, i11);
            return 16;
        }
        osx7Pl0E(bArr, i10, bArr2, i11);
        return 16;
    }

    public final void eTQUrp(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = ~i10;
        int i15 = i10 ^ i13;
        int i16 = i11 ^ i15;
        int i17 = i12 ^ (i14 | i15);
        int i18 = i11 ^ i17;
        iArr[1] = i18;
        int i19 = (i15 | i18) ^ i13;
        int i20 = (i17 & i19) ^ i16;
        iArr[2] = i20;
        int i21 = i19 ^ i17;
        iArr[0] = i20 ^ i21;
        iArr[3] = (i21 & i16) ^ (~i17);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return "Serpent";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (jqavh instanceof Or.VX4rr) {
            this.eszJ2B0a = z10;
            byte[] bArrAXYSYCVY = ((Or.VX4rr) jqavh).aXYSYCVY();
            this.aXYSYCVY = jAM6dcNA(bArrAXYSYCVY);
            org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), bArrAXYSYCVY.length * 8, jqavh, oZ7qYn()));
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to " + getAlgorithmName() + " init - " + jqavh.getClass().getName());
    }

    public final void ivfTYNl(int[] iArr) {
        int iRtsRj = rtsRj(iArr[0], 13);
        int iRtsRj2 = rtsRj(iArr[2], 3);
        int i10 = (iArr[1] ^ iRtsRj) ^ iRtsRj2;
        int i11 = (iArr[3] ^ iRtsRj2) ^ (iRtsRj << 3);
        iArr[1] = rtsRj(i10, 1);
        int iRtsRj3 = rtsRj(i11, 7);
        iArr[3] = iRtsRj3;
        iArr[0] = rtsRj((iRtsRj ^ iArr[1]) ^ iRtsRj3, 5);
        iArr[2] = rtsRj((iArr[3] ^ iRtsRj2) ^ (iArr[1] << 7), 22);
    }

    public abstract int[] jAM6dcNA(byte[] bArr);

    public final void mK94T(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = ~i10;
        int i15 = i10 ^ i11;
        int i16 = i10 ^ i13;
        int i17 = (i12 ^ i14) ^ (i15 | i16);
        iArr[0] = i17;
        int i18 = i13 & i17;
        int i19 = (i15 ^ i17) ^ i18;
        iArr[1] = i19;
        int i20 = i16 ^ (i17 | i14);
        iArr[2] = (i15 | i18) ^ i20;
        iArr[3] = (i20 & i19) ^ (i11 ^ i18);
    }

    public final void mTWLV(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = (i10 & i11) | i12;
        int i15 = (i10 | i11) & i13;
        int i16 = i14 ^ i15;
        iArr[3] = i16;
        int i17 = i11 ^ i15;
        int i18 = ((i16 ^ (~i13)) | i17) ^ i10;
        iArr[1] = i18;
        int i19 = (i17 ^ i12) ^ (i13 | i18);
        iArr[0] = i19;
        iArr[2] = ((i10 & i16) ^ i19) ^ (i14 ^ i18);
    }

    public final void n84TFkA9(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = i10 ^ i13;
        int i15 = i12 ^ i14;
        int i16 = i11 ^ i15;
        int i17 = (i13 & i10) ^ i16;
        iArr[3] = i17;
        int i18 = i10 ^ (i11 & i14);
        iArr[2] = (i12 | i18) ^ i16;
        int i19 = (i15 ^ i18) & i17;
        iArr[1] = (~i15) ^ i19;
        iArr[0] = (~i18) ^ i19;
    }

    public final void nyeBEo(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = i11 ^ i12;
        int i15 = (i12 & i14) ^ i13;
        int i16 = i10 ^ i15;
        int i17 = i11 ^ ((i13 | i14) & i16);
        iArr[1] = i17;
        int i18 = (i10 & i16) ^ i14;
        iArr[3] = i18;
        int i19 = (i17 | i15) ^ i16;
        int i20 = i15 ^ (i18 & i19);
        iArr[2] = i20;
        iArr[0] = (i18 & i20) ^ (~i19);
    }

    public abstract void osx7Pl0E(byte[] bArr, int i10, byte[] bArr2, int i11);

    public final void q1ORKN(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = i10 | i11;
        int i15 = i11 ^ i12;
        int i16 = i10 ^ (i11 & i15);
        int i17 = i12 ^ i16;
        int i18 = i13 | i16;
        int i19 = i15 ^ i18;
        iArr[0] = i19;
        int i20 = (i18 | i15) ^ i13;
        iArr[2] = i17 ^ i20;
        int i21 = i14 ^ i20;
        int i22 = i16 ^ (i19 & i21);
        iArr[3] = i22;
        iArr[1] = i22 ^ (i21 ^ i19);
    }

    public final void qLLw0g(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = i11 ^ i13;
        int i15 = ~i14;
        int i16 = i10 ^ i12;
        int i17 = i12 ^ i14;
        int i18 = (i11 & i17) ^ i16;
        iArr[0] = i18;
        int i19 = (((i10 | i15) ^ i13) | i16) ^ i14;
        iArr[3] = i19;
        int i20 = ~i17;
        int i21 = i19 | i18;
        iArr[1] = i20 ^ i21;
        iArr[2] = (i21 ^ i16) ^ (i13 & i20);
    }

    public final void rJCQt16(int[] iArr) {
        int iOyaOvpOs = (oyaOvpOs(iArr[2], 22) ^ iArr[3]) ^ (iArr[1] << 7);
        int iOyaOvpOs2 = oyaOvpOs(iArr[0], 5) ^ iArr[1];
        int i10 = iArr[3];
        int i11 = iOyaOvpOs2 ^ i10;
        int iOyaOvpOs3 = oyaOvpOs(i10, 7);
        int iOyaOvpOs4 = oyaOvpOs(iArr[1], 1);
        iArr[3] = (iOyaOvpOs3 ^ iOyaOvpOs) ^ (i11 << 3);
        iArr[1] = (iOyaOvpOs4 ^ i11) ^ iOyaOvpOs;
        iArr[2] = oyaOvpOs(iOyaOvpOs, 3);
        iArr[0] = oyaOvpOs(i11, 13);
    }

    public final void rjljd6i(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = ~i10;
        int i15 = i11 ^ i10;
        int i16 = (i14 | i15) ^ i13;
        int i17 = i12 ^ i16;
        int i18 = i15 ^ i17;
        iArr[2] = i18;
        int i19 = (i15 & i13) ^ i14;
        int i20 = (i18 & i19) ^ i16;
        iArr[1] = i20;
        int i21 = (i10 & i16) ^ (i20 | i17);
        iArr[3] = i21;
        iArr[0] = i21 ^ (i19 ^ i17);
    }

    public final void sMxPLer(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = ~i10;
        int i15 = i11 ^ i13;
        int i16 = (i12 & i14) ^ i15;
        iArr[0] = i16;
        int i17 = i12 ^ i14;
        int i18 = i11 & (i12 ^ i16);
        int i19 = i17 ^ i18;
        iArr[3] = i19;
        int i20 = i10 ^ ((i18 | i13) & (i16 | i17));
        iArr[2] = i20;
        iArr[1] = (i20 ^ (i13 | i14)) ^ (i15 ^ i19);
    }

    public final void uTIfLNK0(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = i11 ^ ((i12 | i13) & i10);
        int i15 = i12 ^ (i10 & i14);
        int i16 = i13 ^ i15;
        iArr[1] = i16;
        int i17 = ~i10;
        int i18 = (i15 & i16) ^ i14;
        iArr[3] = i18;
        int i19 = i13 ^ (i16 | i17);
        iArr[0] = i18 ^ i19;
        iArr[2] = (i17 ^ i16) ^ (i14 & i19);
    }

    public final void uYRSwDm(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = ~i12;
        int i15 = (i11 & i14) ^ i13;
        int i16 = i10 & i15;
        int i17 = (i11 ^ i14) ^ i16;
        iArr[3] = i17;
        int i18 = i17 | i11;
        iArr[1] = i15 ^ (i10 & i18);
        int i19 = i13 | i10;
        iArr[0] = (i14 ^ i18) ^ i19;
        iArr[2] = ((i10 ^ i12) | i16) ^ (i11 & i19);
    }

    public final void yxejkub(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = ~i10;
        int i15 = i10 ^ i11;
        int i16 = i12 ^ i15;
        int i17 = (i12 | i14) ^ i13;
        iArr[1] = i16 ^ i17;
        int i18 = i15 ^ (i16 & i17);
        int i19 = i17 ^ (i11 | i18);
        iArr[3] = i19;
        int i20 = i11 | i19;
        iArr[0] = i18 ^ i20;
        iArr[2] = (i13 & i14) ^ (i20 ^ i16);
    }

    public final void zPJpxWz(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = i13 ^ i11;
        int i15 = i10 ^ (i11 & i14);
        int i16 = i14 ^ i15;
        int i17 = i12 ^ i16;
        iArr[3] = i17;
        int i18 = i11 ^ (i14 & i15);
        int i19 = i15 ^ (i17 | i18);
        iArr[1] = i19;
        int i20 = ~i19;
        int i21 = i18 ^ i17;
        iArr[0] = i20 ^ i21;
        iArr[2] = (i20 | i21) ^ i16;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
    }
}
