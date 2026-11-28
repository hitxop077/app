package Er;

/* JADX INFO: loaded from: classes5.dex */
public class LksRT6 extends JQAVH {
    public int dUI84;
    public int ivfTYNl;
    public int oZ7qYn;
    public int osx7Pl0E;
    public int qLLw0g;
    public int rjljd6i;
    public int[] zPJpxWz;

    public LksRT6() {
        this(org.bouncycastle.crypto.SFMiYa.ANY);
    }

    @Override // wt.Lx1jI
    public wt.Lx1jI copy() {
        return new LksRT6(this);
    }

    @Override // Er.JQAVH
    public void dUI84(byte[] bArr, int i10) {
        this.zPJpxWz[this.qLLw0g] = wt.SFMiYa.eszJ2B0a(bArr, i10);
        int i11 = this.qLLw0g + 1;
        this.qLLw0g = i11;
        if (i11 == 16) {
            ivfTYNl();
        }
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        zDWsfFRp();
        wt.SFMiYa.dUI84(this.ivfTYNl, bArr, i10);
        wt.SFMiYa.dUI84(this.osx7Pl0E, bArr, i10 + 4);
        wt.SFMiYa.dUI84(this.dUI84, bArr, i10 + 8);
        wt.SFMiYa.dUI84(this.oZ7qYn, bArr, i10 + 12);
        wt.SFMiYa.dUI84(this.rjljd6i, bArr, i10 + 16);
        reset();
        return 20;
    }

    @Override // wt.Lx1jI
    public void eszJ2B0a(wt.Lx1jI lx1jI) {
        LksRT6 lksRT6 = (LksRT6) lx1jI;
        super.eLbhX59K(lksRT6);
        oZ7qYn(lksRT6);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "SHA-1";
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return 20;
    }

    @Override // Er.JQAVH
    public void ivfTYNl() {
        for (int i10 = 16; i10 < 80; i10++) {
            int[] iArr = this.zPJpxWz;
            int i11 = ((iArr[i10 - 3] ^ iArr[i10 - 8]) ^ iArr[i10 - 14]) ^ iArr[i10 - 16];
            iArr[i10] = (i11 >>> 31) | (i11 << 1);
        }
        int iQ1ORKN = this.ivfTYNl;
        int iQ1ORKN2 = this.osx7Pl0E;
        int i12 = this.dUI84;
        int i13 = this.oZ7qYn;
        int i14 = this.rjljd6i;
        int i15 = 0;
        for (int i16 = 0; i16 < 4; i16++) {
            int iZPJpxWz = i14 + ((iQ1ORKN << 5) | (iQ1ORKN >>> 27)) + zPJpxWz(iQ1ORKN2, i12, i13) + this.zPJpxWz[i15] + 1518500249;
            int i17 = (iQ1ORKN2 >>> 2) | (iQ1ORKN2 << 30);
            int iZPJpxWz2 = i13 + ((iZPJpxWz << 5) | (iZPJpxWz >>> 27)) + zPJpxWz(iQ1ORKN, i17, i12) + this.zPJpxWz[i15 + 1] + 1518500249;
            int i18 = (iQ1ORKN >>> 2) | (iQ1ORKN << 30);
            int iZPJpxWz3 = i12 + ((iZPJpxWz2 << 5) | (iZPJpxWz2 >>> 27)) + zPJpxWz(iZPJpxWz, i18, i17) + this.zPJpxWz[i15 + 2] + 1518500249;
            i14 = (iZPJpxWz >>> 2) | (iZPJpxWz << 30);
            int i19 = i15 + 4;
            iQ1ORKN2 = i17 + ((iZPJpxWz3 << 5) | (iZPJpxWz3 >>> 27)) + zPJpxWz(iZPJpxWz2, i14, i18) + this.zPJpxWz[i15 + 3] + 1518500249;
            i13 = (iZPJpxWz2 >>> 2) | (iZPJpxWz2 << 30);
            i15 += 5;
            iQ1ORKN = i18 + ((iQ1ORKN2 << 5) | (iQ1ORKN2 >>> 27)) + zPJpxWz(iZPJpxWz3, i13, i14) + this.zPJpxWz[i19] + 1518500249;
            i12 = (iZPJpxWz3 >>> 2) | (iZPJpxWz3 << 30);
        }
        for (int i20 = 0; i20 < 4; i20++) {
            int iQ1ORKN3 = i14 + ((iQ1ORKN << 5) | (iQ1ORKN >>> 27)) + q1ORKN(iQ1ORKN2, i12, i13) + this.zPJpxWz[i15] + 1859775393;
            int i21 = (iQ1ORKN2 >>> 2) | (iQ1ORKN2 << 30);
            int iQ1ORKN4 = i13 + ((iQ1ORKN3 << 5) | (iQ1ORKN3 >>> 27)) + q1ORKN(iQ1ORKN, i21, i12) + this.zPJpxWz[i15 + 1] + 1859775393;
            int i22 = (iQ1ORKN >>> 2) | (iQ1ORKN << 30);
            int iQ1ORKN5 = i12 + ((iQ1ORKN4 << 5) | (iQ1ORKN4 >>> 27)) + q1ORKN(iQ1ORKN3, i22, i21) + this.zPJpxWz[i15 + 2] + 1859775393;
            i14 = (iQ1ORKN3 >>> 2) | (iQ1ORKN3 << 30);
            int i23 = i15 + 4;
            iQ1ORKN2 = i21 + ((iQ1ORKN5 << 5) | (iQ1ORKN5 >>> 27)) + q1ORKN(iQ1ORKN4, i14, i22) + this.zPJpxWz[i15 + 3] + 1859775393;
            i13 = (iQ1ORKN4 >>> 2) | (iQ1ORKN4 << 30);
            i15 += 5;
            iQ1ORKN = i22 + ((iQ1ORKN2 << 5) | (iQ1ORKN2 >>> 27)) + q1ORKN(iQ1ORKN5, i13, i14) + this.zPJpxWz[i23] + 1859775393;
            i12 = (iQ1ORKN5 >>> 2) | (iQ1ORKN5 << 30);
        }
        for (int i24 = 0; i24 < 4; i24++) {
            int iQLLw0g = i14 + (((((iQ1ORKN << 5) | (iQ1ORKN >>> 27)) + qLLw0g(iQ1ORKN2, i12, i13)) + this.zPJpxWz[i15]) - 1894007588);
            int i25 = (iQ1ORKN2 >>> 2) | (iQ1ORKN2 << 30);
            int iQLLw0g2 = i13 + (((((iQLLw0g << 5) | (iQLLw0g >>> 27)) + qLLw0g(iQ1ORKN, i25, i12)) + this.zPJpxWz[i15 + 1]) - 1894007588);
            int i26 = (iQ1ORKN >>> 2) | (iQ1ORKN << 30);
            int iQLLw0g3 = i12 + (((((iQLLw0g2 << 5) | (iQLLw0g2 >>> 27)) + qLLw0g(iQLLw0g, i26, i25)) + this.zPJpxWz[i15 + 2]) - 1894007588);
            i14 = (iQLLw0g >>> 2) | (iQLLw0g << 30);
            int i27 = i15 + 4;
            iQ1ORKN2 = i25 + (((((iQLLw0g3 << 5) | (iQLLw0g3 >>> 27)) + qLLw0g(iQLLw0g2, i14, i26)) + this.zPJpxWz[i15 + 3]) - 1894007588);
            i13 = (iQLLw0g2 >>> 2) | (iQLLw0g2 << 30);
            i15 += 5;
            iQ1ORKN = i26 + (((((iQ1ORKN2 << 5) | (iQ1ORKN2 >>> 27)) + qLLw0g(iQLLw0g3, i13, i14)) + this.zPJpxWz[i27]) - 1894007588);
            i12 = (iQLLw0g3 >>> 2) | (iQLLw0g3 << 30);
        }
        for (int i28 = 0; i28 <= 3; i28++) {
            int iQ1ORKN6 = i14 + (((((iQ1ORKN << 5) | (iQ1ORKN >>> 27)) + q1ORKN(iQ1ORKN2, i12, i13)) + this.zPJpxWz[i15]) - 899497514);
            int i29 = (iQ1ORKN2 >>> 2) | (iQ1ORKN2 << 30);
            int iQ1ORKN7 = i13 + (((((iQ1ORKN6 << 5) | (iQ1ORKN6 >>> 27)) + q1ORKN(iQ1ORKN, i29, i12)) + this.zPJpxWz[i15 + 1]) - 899497514);
            int i30 = (iQ1ORKN >>> 2) | (iQ1ORKN << 30);
            int iQ1ORKN8 = i12 + (((((iQ1ORKN7 << 5) | (iQ1ORKN7 >>> 27)) + q1ORKN(iQ1ORKN6, i30, i29)) + this.zPJpxWz[i15 + 2]) - 899497514);
            i14 = (iQ1ORKN6 >>> 2) | (iQ1ORKN6 << 30);
            int i31 = i15 + 4;
            iQ1ORKN2 = i29 + (((((iQ1ORKN8 << 5) | (iQ1ORKN8 >>> 27)) + q1ORKN(iQ1ORKN7, i14, i30)) + this.zPJpxWz[i15 + 3]) - 899497514);
            i13 = (iQ1ORKN7 >>> 2) | (iQ1ORKN7 << 30);
            i15 += 5;
            iQ1ORKN = i30 + (((((iQ1ORKN2 << 5) | (iQ1ORKN2 >>> 27)) + q1ORKN(iQ1ORKN8, i13, i14)) + this.zPJpxWz[i31]) - 899497514);
            i12 = (iQ1ORKN8 >>> 2) | (iQ1ORKN8 << 30);
        }
        this.ivfTYNl += iQ1ORKN;
        this.osx7Pl0E += iQ1ORKN2;
        this.dUI84 += i12;
        this.oZ7qYn += i13;
        this.rjljd6i += i14;
        this.qLLw0g = 0;
        for (int i32 = 0; i32 < 16; i32++) {
            this.zPJpxWz[i32] = 0;
        }
    }

    public final void oZ7qYn(LksRT6 lksRT6) {
        this.ivfTYNl = lksRT6.ivfTYNl;
        this.osx7Pl0E = lksRT6.osx7Pl0E;
        this.dUI84 = lksRT6.dUI84;
        this.oZ7qYn = lksRT6.oZ7qYn;
        this.rjljd6i = lksRT6.rjljd6i;
        int[] iArr = lksRT6.zPJpxWz;
        System.arraycopy(iArr, 0, this.zPJpxWz, 0, iArr.length);
        this.qLLw0g = lksRT6.qLLw0g;
    }

    @Override // Er.JQAVH
    public void osx7Pl0E(long j10) {
        if (this.qLLw0g > 14) {
            ivfTYNl();
        }
        int[] iArr = this.zPJpxWz;
        iArr[14] = (int) (j10 >>> 32);
        iArr[15] = (int) j10;
    }

    public final int q1ORKN(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    public final int qLLw0g(int i10, int i11, int i12) {
        return (i10 & (i11 | i12)) | (i11 & i12);
    }

    @Override // Er.JQAVH, org.bouncycastle.crypto.LksRT6
    public void reset() {
        super.reset();
        this.ivfTYNl = 1732584193;
        this.osx7Pl0E = -271733879;
        this.dUI84 = -1732584194;
        this.oZ7qYn = 271733878;
        this.rjljd6i = -1009589776;
        this.qLLw0g = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.zPJpxWz;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    public org.bouncycastle.crypto.VVpVRy rjljd6i() {
        return UjGBKKw.eszJ2B0a(this, 128, this.eszJ2B0a);
    }

    public final int zPJpxWz(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    public LksRT6(LksRT6 lksRT6) {
        super(lksRT6);
        this.zPJpxWz = new int[80];
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(rjljd6i());
        oZ7qYn(lksRT6);
    }

    public LksRT6(org.bouncycastle.crypto.SFMiYa sFMiYa) {
        super(sFMiYa);
        this.zPJpxWz = new int[80];
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(rjljd6i());
        reset();
    }
}
